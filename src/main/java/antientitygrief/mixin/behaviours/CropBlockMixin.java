package antientitygrief.mixin.behaviours;

import antientitygrief.config.Capabilities;
import antientitygrief.config.Configs;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.CropBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(CropBlock.class)
public class CropBlockMixin {
    @WrapOperation(method = "entityInside", at = @At(value = "INVOKE",
            target="Lnet/minecraft/server/level/ServerLevel;destroyBlock(Lnet/minecraft/core/BlockPos;ZLnet/minecraft/world/entity/Entity;)Z"))
    private boolean redirectDestroyBlock(ServerLevel instance, BlockPos blockPos, boolean drop, Entity entity, Operation<Boolean> original) {
        // Prevent entities from trampling crops
        return Configs.getGriefingOption(entity.getType(), Capabilities.TRAMPLE_CROPS) && original.call(instance, blockPos, drop, entity);
    }
}
