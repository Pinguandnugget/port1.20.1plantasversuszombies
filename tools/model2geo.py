#!/usr/bin/env python3
"""Reconstruct Blockbench/Mojang createBodyLayer() model code from javap -c bytecode
and emit a Bedrock (GeckoLib) .geo.json.  usage: model2geo.py Class.class out.geo.json"""
import re, sys, json, subprocess, math

def javap(path):
    return subprocess.run(["javap","-c","-p","-constants",path],capture_output=True,text=True).stdout

def arg_count(desc):
    inside = desc[desc.index('(')+1:desc.index(')')]
    n=0;i=0
    while i<len(inside):
        c=inside[i]
        if c=='[':
            i+=1; continue
        if c=='L':
            i=inside.index(';',i)
        n+=1;i+=1
    return n

class Part:
    def __init__(s,name,parent,pose):
        s.name=name;s.parent=parent;s.pose=pose;s.cubes=[];s.children=[]
class Builder:
    def __init__(s): s.cubes=[];s.tex=(0,0);s.mirror=False
class Mesh:
    def __init__(s): s.root=Part("root",None,(0,0,0,0,0,0))

def parse(text):
    m=re.search(r'createBodyLayer\(\);\n\s+Code:\n(.*?)\n\n',text,re.S)
    if not m: raise SystemExit("no createBodyLayer")
    lines=m.group(1).split('\n')
    st=[];var={};texsize=(64,64);mesh=None
    for ln in lines:
        mm=re.match(r'\s*\d+:\s+(\w+)\s*(.*)',ln)
        if not mm: continue
        op,rest=mm.group(1),mm.group(2)
        cm=rest.split('//')[-1].strip() if '//' in rest else ''
        if op=='aconst_null': st.append(None)
        elif op.startswith('iconst_'):
            v=op[7:]; st.append(-1 if v=='m1' else int(v))
        elif op.startswith('fconst_'): st.append(float(op[7:]))
        elif op in('bipush','sipush'): st.append(int(rest.split()[0]))
        elif op in('ldc','ldc_w'):
            t,_,v=cm.partition(' ')
            if t=='float': st.append(float(v.rstrip('f')))
            elif t=='int': st.append(int(v))
            elif t=='String': st.append(v)
            else: st.append(v)
        elif op=='new': st.append({'cls':cm.replace('class ','')})
        elif op=='dup': st.append(st[-1])
        elif op=='pop': st.pop()
        elif op=='astore' or op.startswith('astore_'):
            idx=int(rest.split()[0]) if op=='astore' else int(op[7:]); var[idx]=st.pop()
        elif op=='aload' or op.startswith('aload_'):
            idx=int(rest.split()[0]) if op=='aload' else int(op[6:]); st.append(var[idx])
        elif op=='getstatic':
            st.append({'static':cm})
        elif op in('invokespecial','invokevirtual','invokestatic','invokeinterface'):
            mt=re.match(r'(?:InterfaceMethod|Method) (\S+)\.(\"?<?\w+>?\"?):(\(.*?\))(\S+)',cm)
            cls,name,desc,ret=mt.groups(); name=name.strip('"')
            n=arg_count(desc); args=[st.pop() for _ in range(n)][::-1]
            if op!='invokestatic': obj=st.pop()
            short=cls.split('/')[-1]
            if name=='<init>':
                if short=='CubeDeformation': obj['v']=args[0] if args else 0.0; obj['v2']=args
                elif short=='MeshDefinition': mesh=Mesh(); obj['mesh']=mesh
                continue
            if short=='CubeListBuilder' and name=='create': st.append(Builder())
            elif short=='PartPose':
                if name=='offset': st.append(tuple(args)+(0,0,0))
                elif name=='rotation': st.append((0,0,0)+tuple(args))
                elif name=='offsetAndRotation': st.append(tuple(args))
                else: raise SystemExit('PartPose.'+name)
            elif name=='texOffs': obj.tex=(args[0],args[1]); st.append(obj)
            elif name=='mirror': obj.mirror=(args[0]!=0) if args else True; st.append(obj)
            elif name=='addBox':
                a=[x for x in args if not isinstance(x,(dict,str))]
                defo=[x for x in args if isinstance(x,dict)]
                infl=defo[0].get('v',0.0) if defo else 0.0
                strs=[x for x in args if isinstance(x,str)]
                obj.cubes.append(dict(tex=obj.tex,mirror=obj.mirror,box=a[:6],inflate=infl))
                st.append(obj)
            elif name=='getRoot': st.append(obj['mesh'].root)
            elif name=='addOrReplaceChild':
                p=Part(args[0],obj,args[2]); p.cubes=args[1].cubes; obj.children.append(p); st.append(p)
            elif short=='LayerDefinition' and name=='create':
                texsize=(args[1],args[2]); st.append('LAYER')
            else: raise SystemExit(f'unhandled {cls}.{name}')
        elif op=='areturn': break
        elif op.startswith('i') or op.startswith('f') or op=='nop': pass
        else: raise SystemExit('unhandled op '+op)
    return mesh,texsize

def to_geo(mesh,texsize,ident):
    bones=[]
    def walk(p,abs_pose,parent_name):
        ax=abs_pose[0]+p.pose[0]; ay=abs_pose[1]+p.pose[1]; az=abs_pose[2]+p.pose[2]
        if p.parent is not None:
            b={"name":p.name,"pivot":[round(-ax,4),round(24-ay,4),round(az,4)]}
            if parent_name and parent_name!='root': b["parent"]=parent_name
            rx,ry,rz=p.pose[3:6]
            if any(abs(r)>1e-6 for r in (rx,ry,rz)):
                b["rotation"]=[round(-math.degrees(rx),4),round(-math.degrees(ry),4),round(math.degrees(rz),4)]
            cubes=[]
            for c in p.cubes:
                x,y,z,w,h,d=c['box']
                cu={"origin":[round(-(ax+x+w),4),round(24-(ay+y+h),4),round(az+z,4)],
                    "size":[w,h,d],"uv":list(c['tex'])}
                if c['inflate']: cu["inflate"]=round(c['inflate'],4)
                if c['mirror']: cu["mirror"]=True
                cubes.append(cu)
            if cubes: b["cubes"]=cubes
            bones.append(b)
        for ch in p.children: walk(ch,(ax,ay,az),p.name)
    walk(mesh.root,(0,0,0),None)
    return {"format_version":"1.12.0","minecraft:geometry":[{
        "description":{"identifier":f"geometry.{ident}","texture_width":texsize[0],"texture_height":texsize[1],
                       "visible_bounds_width":4,"visible_bounds_height":4,"visible_bounds_offset":[0,1,0]},
        "bones":bones}]}

if __name__=='__main__':
    cls,out=sys.argv[1],sys.argv[2]
    mesh,ts=parse(javap(cls))
    ident=out.split('/')[-1].replace('.geo.json','')
    json.dump(to_geo(mesh,ts,ident),open(out,'w'),indent=1)
    print(ident,ts,sum(1 for _ in json.load(open(out))['minecraft:geometry'][0]['bones']),'bones')
