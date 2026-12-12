package antientitygrief.commands.resources;

import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;

public class ValueResource {
	public static RequiredArgumentBuilder<CommandSourceStack, Boolean> request() {
		return Commands.argument("value", BoolArgumentType.bool());
	}

	public static boolean extract(CommandContext<CommandSourceStack> commandContext) {
		return BoolArgumentType.getBool(commandContext, "value");
	}
}
