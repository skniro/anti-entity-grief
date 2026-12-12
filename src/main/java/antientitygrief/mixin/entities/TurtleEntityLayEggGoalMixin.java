package antientitygrief.mixin.entities;

import antientitygrief.config.Capabilities;
import antientitygrief.config.Configs;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "net/minecraft/world/entity/animal/turtle/Turtle$TurtleLayEggGoal")
public class TurtleEntityLayEggGoalMixin {
    /**
     * Controls if turtles can place their eggs or not. Does not exit from the 'onUse' function,
     * because we want the turtle to still lose its pregnancy state and show the digging animation.
     */
    @Unique
	private boolean antientitygrief$canGrief;

    @Inject(method = "tick", at = @At(value = "HEAD"))
    private void onTickStart(CallbackInfo ci) {
        // Grab the config once, rather than multiple times
        antientitygrief$canGrief = Configs.TURTLE.canDo(Capabilities.PLACE_EGGS);
    }

    @WrapOperation(method = "tick", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/Level;setBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;I)Z"))
    private boolean redirectSetBlock(Level world, BlockPos pos, BlockState state, int flags, Operation<Boolean> original) {
        // Handle the block change
        if (antientitygrief$canGrief) {
            return original.call(world, pos, state, flags);
        }
        return false;
    }

    @WrapOperation(method = "tick", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/Level;gameEvent(Lnet/minecraft/core/Holder;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/gameevent/GameEvent$Context;)V"))
    private void redirectGameEvent(Level world, Holder<GameEvent> gameEvent, BlockPos blockPos,
                                   GameEvent.Context context, Operation<Void> original) {
        // Handle the game event triggered by the block change
        if (antientitygrief$canGrief) {
            original.call(world, gameEvent, blockPos, context);
        }
    }
}
