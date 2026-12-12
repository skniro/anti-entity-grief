package antientitygrief.mixin.entities;

import antientitygrief.config.Capabilities;
import antientitygrief.config.Configs;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.hurtingprojectile.AbstractHurtingProjectile;
import net.minecraft.world.entity.projectile.hurtingprojectile.LargeFireball;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;


@Mixin(LargeFireball.class)
public class FireballEntityMixin extends AbstractHurtingProjectile {

    public FireballEntityMixin(EntityType<? extends AbstractHurtingProjectile> entityType, Level world) {
        super(entityType, world);
    }

    @WrapOperation(method = "onHit", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;explode(Lnet/minecraft/world/entity/Entity;DDDFZLnet/minecraft/world/level/Level$ExplosionInteraction;)V"))
    private void onOnCollision(Level world, Entity entity, double x, double y, double z, float power, boolean createFire,
                               Level.ExplosionInteraction source, Operation<Void> original) {
        // Prevent block destruction and/or fire creation
        Entity owner = this.getOwner();
        if (owner == null) {
            // No owner, so not tied to a specific entity
            return;
        }

        EntityType<?> ownerType = owner.getType();

        if (!Configs.getGriefingOption(ownerType, Capabilities.EXPLODE_BLOCKS)) {
            source = Level.ExplosionInteraction.NONE;
        }

        if(!Configs.getGriefingOption(ownerType, Capabilities.SET_FIRE)) {
            createFire = false;
        }

        original.call(world, entity, x, y, z, power, createFire, source);
    }
}
