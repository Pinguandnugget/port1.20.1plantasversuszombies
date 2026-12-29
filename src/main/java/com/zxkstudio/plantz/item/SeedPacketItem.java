package com.zxkstudio.plantz.item;

import com.zxkstudio.plantz.registry.ModItems;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraftforge.registries.ForgeRegistries;

/** Seed packet; the plant is stored in the item NBT as {Plant:"plantz:peashooter"}. Plants on the top face of a block. */
public class SeedPacketItem extends Item {
    public static final String TAG = "Plant";

    public SeedPacketItem(Properties properties) {
        super(properties);
    }

    public static ItemStack of(ResourceLocation plantId) {
        ItemStack stack = new ItemStack(ModItems.SEED_PACKET.get());
        stack.getOrCreateTag().putString(TAG, plantId.toString());
        return stack;
    }

    @Nullable
    public static EntityType<?> getPlant(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        if (tag == null || !tag.contains(TAG)) {
            return null;
        }
        ResourceLocation id = ResourceLocation.tryParse(tag.getString(TAG));
        if (id == null || !ForgeRegistries.ENTITY_TYPES.containsKey(id)) {
            return null;
        }
        return ForgeRegistries.ENTITY_TYPES.getValue(id);
    }

    @Override
    public Component getName(ItemStack stack) {
        EntityType<?> plant = getPlant(stack);
        if (plant == null) {
            return super.getName(stack);
        }
        return Component.translatable("item.plantz.seed_packet.entity", plant.getDescription());
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        ItemStack stack = context.getItemInHand();
        EntityType<?> plant = getPlant(stack);
        if (plant == null || context.getClickedFace() != Direction.UP) {
            return InteractionResult.PASS;
        }
        if (!(level instanceof ServerLevel serverLevel)) {
            return InteractionResult.SUCCESS;
        }
        BlockPos pos = context.getClickedPos().relative(Direction.UP);
        Entity spawned = plant.spawn(serverLevel, stack, context.getPlayer(), pos, MobSpawnType.SPAWN_EGG, true, false);
        if (spawned == null) {
            return InteractionResult.FAIL;
        }
        Player player = context.getPlayer();
        if (player == null || !player.getAbilities().instabuild) {
            stack.shrink(1);
        }
        level.gameEvent(player, GameEvent.ENTITY_PLACE, spawned.position());
        return InteractionResult.CONSUME;
    }
}
