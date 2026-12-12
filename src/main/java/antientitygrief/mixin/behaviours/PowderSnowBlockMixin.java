package antientitygrief.mixin.behaviours;

import antientitygrief.config.Capabilities;
import antientitygrief.config.Configs;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.PowderSnowBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(PowderSnowBlock.class)
public class PowderSnowBlockMixin {
    @WrapOperation(method = "lambda$entityInside$0", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/entity/Entity;mayInteract(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;)Z"))
    private static boolean redirectDestroyBlock(Entity entity, ServerLevel world, BlockPos pos, Operation<Boolean> original) {
        // Prevent burning entities from breaking powdered snow. Does not stop them from being doused.
        return (
            Configs.getGriefingOption(entity.getType(), Capabilities.MELT_SNOW) &&
            original.call(entity, world, pos)
        );
    }
}
