package antientitygrief.mixin.entities;

import antientitygrief.config.Capabilities;
import antientitygrief.config.Configs;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.Ravager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Ravager.class)
public class RavagerEntityMixin {
    @WrapOperation(method = "aiStep", at = @At(value = "INVOKE", target="Lnet/minecraft/server/level/ServerLevel;destroyBlock(Lnet/minecraft/core/BlockPos;ZLnet/minecraft/world/entity/Entity;)Z"))
    private boolean redirectBreakBlock(ServerLevel world, BlockPos blockPos, boolean b, Entity entity, Operation<Boolean> original) {
        // Prevent ravager from destroying blocks
        return (Configs.RAVAGER.canDo(Capabilities.DESTROY_BLOCKS) && original.call(world, blockPos, b, entity));
    }
}
