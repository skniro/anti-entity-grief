package antientitygrief.mixin.entities;

import antientitygrief.AntiEntityGrief;
import antientitygrief.config.Capabilities;
import antientitygrief.config.Configs;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {
    @Inject(method = "createWitherRose", at = @At("HEAD"), cancellable = true, id = AntiEntityGrief.MOD_ID + ":witherFlowers" )
    private void cancelOnKilledBy(LivingEntity adversary, CallbackInfo ci) {
        if(!Configs.WITHER.canDo(Capabilities.PLACE_BLOCKS)) {
            ci.cancel();
        }
    }
}
