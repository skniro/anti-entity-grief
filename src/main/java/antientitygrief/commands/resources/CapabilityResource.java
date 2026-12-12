package antientitygrief.commands.resources;

import antientitygrief.commands.SuggestionController;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;

public class CapabilityResource {
	public static RequiredArgumentBuilder<CommandSourceStack, String> request() {
		return Commands.argument("capability", StringArgumentType.string())
				.suggests(SuggestionController::suggestEntityCapabilities);
	}

	public static RequiredArgumentBuilder<CommandSourceStack, String> requestAll() {
		return Commands.argument("capability", StringArgumentType.string())
				.suggests(SuggestionController::suggestCapabilities);
	}

	public static String extract(CommandContext<CommandSourceStack> commandContext) {
		return StringArgumentType.getString(commandContext, "capability");
	}
}
