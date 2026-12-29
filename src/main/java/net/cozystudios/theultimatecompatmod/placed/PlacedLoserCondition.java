package net.cozystudios.theultimatecompatmod.placed;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import net.minecraft.block.BlockState;
import net.minecraft.block.enums.DoubleBlockHalf;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.condition.LootConditionType;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.property.Properties;
import net.minecraft.util.JsonSerializer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public final class PlacedLoserCondition implements LootCondition {

    public static LootConditionType TYPE;

    @Override
    public LootConditionType getType() {
        return TYPE;
    }

    @Override
    public boolean test(LootContext context) {
        Vec3d origin = context.get(LootContextParameters.ORIGIN);
        if (origin == null) return false;
        ServerWorld world = context.getWorld();
        if (world == null) return false;
        BlockPos pos = BlockPos.ofFloored(origin);
        BlockState state = context.get(LootContextParameters.BLOCK_STATE);
        if (state != null && state.contains(Properties.DOUBLE_BLOCK_HALF)
                && state.get(Properties.DOUBLE_BLOCK_HALF) == DoubleBlockHalf.UPPER) {
            pos = pos.down();
        }
        return PlacedLoserTracker.isMarked(world, pos);
    }

    public static final class Serializer implements JsonSerializer<PlacedLoserCondition> {
        @Override
        public void toJson(JsonObject json, PlacedLoserCondition value, JsonSerializationContext ctx) {
        }

        @Override
        public PlacedLoserCondition fromJson(JsonObject json, JsonDeserializationContext ctx) {
            return new PlacedLoserCondition();
        }
    }
}
