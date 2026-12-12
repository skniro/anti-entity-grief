package antientitygrief.commands.commands;

import antientitygrief.commands.SuggestionController;
import antientitygrief.commands.resources.CapabilityResource;
import antientitygrief.commands.resources.ValueResource;
import antientitygrief.config.Configs;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

import static antientitygrief.commands.commands.CommandHelper.setEntityCapability;

public class AllCommand {
	/**
	 * Register the entityGriefingAll command for setting a capability on all entities.
	 */
	public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
		dispatcher.register(Commands.literal("entityGriefingAll").requires(CommandHelper.isOp())
				.then(CapabilityResource.requestAll()
						.then(ValueResource.request()
								.executes(AllCommand::set))));  // entityGriefingAll <capability> <value>
	}

	private static int set(CommandContext<CommandSourceStack> context) {
		// Given a capability and value, set the capability value for all entities.
		String capability = CapabilityResource.extract(context);
		boolean value = ValueResource.extract(context);

		String capabilityText = capability.equals(SuggestionController.ALL_SYMBOL) ? "All capabilities" : capability;

		Configs.getConfigDict().keySet().forEach(id -> setEntityCapability(id, capability, value));
		CommandHelper.message(context, (
				Component.literal("").withStyle(style -> style.withColor(ChatFormatting.GRAY))
				.append(Component.literal("All entities").withStyle(style -> style.withColor(ChatFormatting.YELLOW)))
				.append(Component.literal(" now have "))
				.append(Component.literal(capabilityText).withStyle(style -> style.withColor(ChatFormatting.AQUA)))
				.append(Component.literal(" set to "))
				.append(Component.literal(value ? "true" : "false").withStyle(style -> style.withColor(value ? ChatFormatting.GREEN : ChatFormatting.RED)))
		));

		return 1;
	}
}
