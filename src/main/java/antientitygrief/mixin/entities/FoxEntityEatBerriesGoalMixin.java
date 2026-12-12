package antientitygrief.mixin.entities;

import antientitygrief.AntiEntityGrief;
import antientitygrief.config.Capabilities;
import antientitygrief.config.Configs;
import net.minecraft.world.entity.animal.fox.Fox;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Fox.FoxEatBerriesGoal.class)
public class FoxEntityEatBerriesGoalMixin {
	@Inject(method = "onReachedTarget", at = @At("HEAD"), cancellable = true, id = AntiEntityGrief.MOD_ID + ":foxEat" )
	private void onEatBerries(CallbackInfo ci) {
		if (!Configs.FOX.canDo(Capabilities.EAT_BLOCKS)) {
			ci.cancel();
		}
	}
}
