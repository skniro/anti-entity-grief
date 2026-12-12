package antientitygrief.commands.commands;

import antientitygrief.config.Configs;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public class ResetCommand {
	/**
	 * Register the entityGriefingReset command for resetting all entity capabilities.
	 */
	public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
		dispatcher.register(Commands.literal("entityGriefingReset").requires(CommandHelper.isOp())
				.executes(ResetCommand::reset));  // entityGriefingReset
	}

	private static int reset(CommandContext<CommandSourceStack> context) {
		// Reset all entity capabilities to their default values.
		Configs.resetCapabilities();
		CommandHelper.message(context, Component.literal("All entities have had their configs reset.").withStyle(style -> style.withColor(ChatFormatting.GRAY)));

		return 1;
	}
}
