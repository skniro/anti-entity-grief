package antientitygrief.mixin.entities;

import antientitygrief.config.Capabilities;
import antientitygrief.config.Configs;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.hurtingprojectile.WitherSkull;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(WitherSkull.class)
public class WitherSkullEntityMixin {
    @WrapOperation(method = "onHit", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;explode(Lnet/minecraft/world/entity/Entity;DDDFZLnet/minecraft/world/level/Level$ExplosionInteraction;)V"))
    private void onOnCollision(Level world, net.minecraft.world.entity.Entity entity, double x, double y, double z, float power, boolean createFire,
                               Level.ExplosionInteraction source, Operation<Void> original) {
        // Prevent block destruction and/or fire from Ghast. Needs updating if FireballEntity is ever used elsewhere.
        if (!Configs.WITHER.canDo(Capabilities.EXPLODE_BLOCKS)) {
            source = Level.ExplosionInteraction.NONE;
        }

        if(!Configs.WITHER.canDo(Capabilities.SET_FIRE)) {
            // Default is already false, but this is in case it ever changes.
            createFire = false;
        }

        original.call(world, entity, x, y, z, power, createFire, source);
    }
}
