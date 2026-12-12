package antientitygrief.commands.commands;

import antientitygrief.Utils;
import antientitygrief.commands.SuggestionController;
import antientitygrief.commands.resources.CapabilityResource;
import antientitygrief.commands.resources.EntityResource;
import antientitygrief.commands.resources.ValueResource;
import antientitygrief.config.Capabilities;
import antientitygrief.config.Configs;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;

import static antientitygrief.commands.commands.CommandHelper.setEntityCapability;

public class SpecificCommand {
	/**
	 * Register the entityGriefing command for setting and printing a capability on a specific entity.
	 */
	public static void register(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext commandRegistryAccess) {
		dispatcher.register(Commands.literal("entityGriefing").requires(CommandHelper.isOp())
				.then(EntityResource.request(commandRegistryAccess)
						.then(CapabilityResource.request()
								.then(ValueResource.request()
										.executes(SpecificCommand::set))  // entityGriefing <entity> <capability> <value>
								.executes(SpecificCommand::print))  // entityGriefing <entity> <capability>
						.executes(SpecificCommand::printAll)));  // entityGriefing <entity>
	}

	private static int set(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
		// Given an entity, capability, and value, set the capability value.
		String entityId = EntityResource.extract(context);
		String capability = CapabilityResource.extract(context);
		boolean value = ValueResource.extract(context);

		String capabilityString = capability.equals(SuggestionController.ALL_SYMBOL) ? "All capabilities" : capability;

		boolean success = setEntityCapability(entityId, capability, value);

		if(success) {
			CommandHelper.message(context, (
				Component.literal("").withStyle(style -> style.withColor(ChatFormatting.GRAY))
				.append(Component.literal(entityId).withStyle(style -> style.withColor(ChatFormatting.YELLOW)))
				.append(Component.literal(" now has "))
				.append(Component.literal(capabilityString).withStyle(style -> style.withColor(ChatFormatting.AQUA)))
				.append(Component.literal(" set to "))
				.append(Component.literal(value ? "true" : "false").withStyle(style -> style.withColor(ChatFormatting.GREEN)))
			));
			return 1;
		} else {
			String correctCommand = "/entityGriefing " + entityId;
			CommandHelper.message(context, (
				Component.literal("").withStyle(style -> style.withColor(ChatFormatting.RED))
				.append(Component.literal("Failed to set "))
				.append(Component.literal(capabilityString).withStyle(style -> style.withColor(ChatFormatting.AQUA)))
				.append(Component.literal(" for "))
				.append(Component.literal(entityId).withStyle(style -> style.withColor(ChatFormatting.YELLOW)))
				.append(Component.literal(". Is that a valid capability for this entity? ("))
				.append(Component.literal("Click here or type '" + correctCommand + "' to view capabilities")
						.withStyle(style -> style.withColor(ChatFormatting.GRAY)
								.withClickEvent(new ClickEvent.RunCommand(correctCommand))))
				.append(Component.literal(")"))
			));
			return 0;
		}
	}

	private static int printAll(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
		// Given an entity, print all capabilities.
		String entityId = EntityResource.extract(context);
		CommandSourceStack source = context.getSource();

		if(entityId.equals(SuggestionController.ALL_SYMBOL)) {
			Configs.getConfigDict().keySet().forEach(id -> printEntityCapability(source, id, SuggestionController.ALL_SYMBOL, true));
		} else {
			// Print one entity
			printEntityCapability(source, entityId, SuggestionController.ALL_SYMBOL, false);
		}

		return 1;
	}

	private static int print(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
		// Given just an entity and capability, print the capability value.
		String entityId = EntityResource.extract(context);
		String capability = CapabilityResource.extract(context);

		CommandSourceStack source = context.getSource();

		if(entityId.equals(SuggestionController.ALL_SYMBOL)) {
			Configs.getConfigDict().keySet().forEach(id -> printEntityCapability(source, id, capability, true));
		} else {
			// Print one entity
			printEntityCapability(source, entityId, capability, false);
		}

		return 1;
	}

	private static void printEntityCapability(CommandSourceStack source, String entityId, String capabilityString, boolean skipInvalid) {
		// Assumes inputs have already been validated

		if(capabilityString.equals(SuggestionController.ALL_SYMBOL)) {
			// Print all capabilities
			Configs.getConfigDict().get(entityId).getCapabilities().forEach((capability, value) -> {
				printEntityCapability(source, entityId, capability.name(), true);
			});
		} else {
			Capabilities capability = Utils.getCapability(capabilityString);

			if(skipInvalid && !Configs.getConfigDict().get(entityId).getAvailableCapabilities().contains(capability)) {
				return;
			}

			boolean value = Configs.getGriefingOption(entityId, capability);

			CommandHelper.message(source, (
				Component.literal("").withStyle(style -> style.withColor(ChatFormatting.GRAY))
				.append(Component.literal(entityId).withStyle(style -> style.withColor(ChatFormatting.YELLOW)))
				.append(Component.literal(" has "))
				.append(Component.literal(capabilityString).withStyle(style -> style.withColor(ChatFormatting.AQUA)))
				.append(Component.literal(" currently set to "))
				.append(Component.literal(value ? "true" : "false").withStyle(style -> style.withColor(value ? ChatFormatting.GREEN : ChatFormatting.RED)))
			));
		}
	}
}
