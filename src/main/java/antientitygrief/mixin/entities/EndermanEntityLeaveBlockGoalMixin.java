package antientitygrief.mixin.entities;

import antientitygrief.AntiEntityGrief;
import antientitygrief.config.Capabilities;
import antientitygrief.config.Configs;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "net/minecraft/world/entity/monster/EnderMan$EndermanLeaveBlockGoal")
public class EndermanEntityLeaveBlockGoalMixin {
	@Inject(method = "canUse", at = @At("HEAD"), cancellable = true, id = AntiEntityGrief.MOD_ID + ":endermanPlace" )
	private void onCanUse(CallbackInfoReturnable<Boolean> cir) {
		// Prevent endermen from placing blocks
		if (!Configs.ENDERMAN.canDo(Capabilities.PLACE_BLOCKS)) {
			cir.setReturnValue(false); // or true depending on your logic
			cir.cancel();
		}
	}
}
