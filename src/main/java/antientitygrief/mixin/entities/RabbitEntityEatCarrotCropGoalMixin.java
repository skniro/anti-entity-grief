package antientitygrief.mixin.entities;

import antientitygrief.config.Capabilities;
import antientitygrief.config.Configs;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.level.gamerules.GameRule;
import net.minecraft.world.level.gamerules.GameRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;


@Mixin(targets = "net/minecraft/world/entity/animal/rabbit/Rabbit$RaidGardenGoal")
public class RabbitEntityEatCarrotCropGoalMixin {
	@WrapOperation(method = "canUse", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/gamerules/GameRules;get(Lnet/minecraft/world/level/gamerules/GameRule;)Ljava/lang/Object;"))
	private Object onGetMobGriefing(GameRules gameRules, GameRule<Boolean> rule, Operation<Object> original) {
		// Prevents mobs from removing grass they eat. They still gain the benefits.
		return (Boolean) original.call(gameRules, rule) && Configs.RABBIT.canDo(Capabilities.EAT_BLOCKS);
	}
}
