package antientitygrief.mixin.entities;

import antientitygrief.AntiEntityGrief;
import antientitygrief.config.Capabilities;
import antientitygrief.config.Configs;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EnderDragon.class)
public class EnderDragonEntityMixin {
    @Inject(method = "checkWalls", at = @At("HEAD"), cancellable = true, id = AntiEntityGrief.MOD_ID + ":dragonDestroy" )
    private void cancelDestroyBlocks(ServerLevel world, AABB box, CallbackInfoReturnable<Boolean> cir) {
        // Prevent block destruction when the ender dragon flies through them
        if (!Configs.ENDER_DRAGON.canDo(Capabilities.DESTROY_BLOCKS)) {
            cir.setReturnValue(false);
            cir.cancel();
        }
    }
}
