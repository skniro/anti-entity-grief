package antientitygrief.commands.resources;

import antientitygrief.Utils;
import antientitygrief.commands.SuggestionController;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.ResourceArgument;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;

public class EntityResource {
	public static RequiredArgumentBuilder<CommandSourceStack, Holder.Reference<EntityType<?>>> request(CommandBuildContext commandRegistryAccess) {
		return Commands.argument("entity", ResourceArgument.resource(commandRegistryAccess, Registries.ENTITY_TYPE)).suggests(SuggestionController.ENTITY_SUGGESTIONS);
	}

	public static String extract(CommandContext<CommandSourceStack> commandContext) throws CommandSyntaxException {
		return Utils.getEntityId(ResourceArgument.getResource(commandContext, "entity", Registries.ENTITY_TYPE).value());
	}
}
