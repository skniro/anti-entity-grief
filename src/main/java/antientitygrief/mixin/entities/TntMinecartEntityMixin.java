package antientitygrief.mixin.entities;

import antientitygrief.config.Capabilities;
import antientitygrief.config.Configs;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.vehicle.minecart.MinecartTNT;
import net.minecraft.world.level.ExplosionDamageCalculator;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(MinecartTNT.class)
public class TntMinecartEntityMixin {
    @WrapOperation(method = "explode(Lnet/minecraft/world/damagesource/DamageSource;D)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerLevel;explode(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/damagesource/DamageSource;Lnet/minecraft/world/level/ExplosionDamageCalculator;DDDFZLnet/minecraft/world/level/Level$ExplosionInteraction;)V"))
    private void redirectExplode(ServerLevel world, Entity entity, DamageSource damageSource, ExplosionDamageCalculator behaviour,
                                 double x, double y, double z, float strength, boolean createFire,
                                 Level.ExplosionInteraction source, Operation<Void> original) {
        // Prevent block destruction from TNT minecart explosion
        if (!Configs.TNT_MINECART.canDo(Capabilities.EXPLODE_BLOCKS)) {
            source = Level.ExplosionInteraction.NONE;
        }

        if(!Configs.TNT_MINECART.canDo(Capabilities.SET_FIRE)) {
            // Default false, but included in case it every changes.
            createFire = false;
        }

        original.call(world, entity, damageSource, behaviour, x, y, z, strength, createFire, source);
    }
}
