package antientitygrief.mixin.entities;

import antientitygrief.config.Capabilities;
import antientitygrief.config.Configs;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.hurtingprojectile.AbstractHurtingProjectile;
import net.minecraft.world.entity.projectile.hurtingprojectile.SmallFireball;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gamerules.GameRule;
import net.minecraft.world.level.gamerules.GameRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(SmallFireball.class)
public class SmallFireballEntityMixin extends AbstractHurtingProjectile {

    public SmallFireballEntityMixin(EntityType<? extends AbstractHurtingProjectile> entityType, Level world) {
        super(entityType, world);
    }

    @WrapOperation(method = "onHitBlock", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/gamerules/GameRules;get(Lnet/minecraft/world/level/gamerules/GameRule;)Ljava/lang/Object;"))
    private Object redirectMobGriefing(GameRules gameRules, GameRule<Boolean> rule, Operation<Object> original) {
        // Stop mob from placing fires
        Object gameRuleResult = original.call(gameRules, rule);

        Entity entity = this.getOwner();
        if (entity == null) {
            return gameRuleResult;
        }
        return (Boolean) gameRuleResult && Configs.getGriefingOption(entity.getType(), Capabilities.SET_FIRE);
    }
}
