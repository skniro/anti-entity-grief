package antientitygrief.commands;

import antientitygrief.commands.commands.AllCommand;
import antientitygrief.commands.commands.ResetCommand;
import antientitygrief.commands.commands.SpecificCommand;
import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;


public class CommandController {
	public static void register(CommandDispatcher<CommandSourceStack> commandDispatcher, CommandBuildContext commandRegistryAccess) {
		SpecificCommand.register(commandDispatcher, commandRegistryAccess);
		AllCommand.register(commandDispatcher);
		ResetCommand.register(commandDispatcher);
	}
}
