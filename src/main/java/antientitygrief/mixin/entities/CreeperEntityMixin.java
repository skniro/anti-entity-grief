package antientitygrief.mixin.entities;

import antientitygrief.config.Capabilities;
import antientitygrief.config.Configs;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Creeper.class)
public class CreeperEntityMixin {
	@WrapOperation(method = "explodeCreeper",
			at = @At(value = "INVOKE",
				target = "Lnet/minecraft/server/level/ServerLevel;explode(Lnet/minecraft/world/entity/Entity;DDDFLnet/minecraft/world/level/Level$ExplosionInteraction;)V"))
	private void redirectCreateExplosion(ServerLevel world, Entity entity, double x, double y, double z, float strength,
										 Level.ExplosionInteraction interaction, Operation<Void> original) {
		// Prevent block destruction from creeper explosion
		if (!Configs.CREEPER.canDo(Capabilities.EXPLODE_BLOCKS)) {
			interaction = Level.ExplosionInteraction.NONE;
		}

		original.call(world, entity, x, y, z, strength, interaction);
	}
}
