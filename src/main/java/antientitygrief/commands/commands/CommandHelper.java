package antientitygrief.commands.commands;

import antientitygrief.commands.SuggestionController;
import antientitygrief.config.Capabilities;
import antientitygrief.config.Configs;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

import java.util.List;
import java.util.function.Predicate;

public class CommandHelper {
	public static Predicate<CommandSourceStack> isOp() {
		return Commands.hasPermission(Commands.LEVEL_GAMEMASTERS);
	}

	public static void message(CommandSourceStack source, Component message) {
		source.sendSuccess(() -> message, true);
	}

	public static void message(CommandContext<CommandSourceStack> context, Component message) {
		message(context.getSource(), message);
	}

	public static boolean setEntityCapability(String entityId, String capability, boolean value) {
		if(capability.equals(SuggestionController.ALL_SYMBOL)) {
			// Set all capabilities
			List<Capabilities> capabilities = Configs.getEntityCapabilities(entityId);
			for (Capabilities c : capabilities) {
				Configs.setGriefingOption(entityId, c.toString(), value);
			}
			return true;
		} else {
			// Set one capability
			return Configs.setGriefingOption(entityId, capability, value);
		}
	}
}
