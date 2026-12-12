package antientitygrief;

import antientitygrief.commands.CommandController;
import antientitygrief.config.ConfigParser;
import antientitygrief.config.Configs;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AntiEntityGrief implements ModInitializer {
	public static final String MOD_ID = "antientitygrief";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static ServerLevel overworld;

	@Override
	public void onInitialize() {
		CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
				CommandController.register(dispatcher, registryAccess));

		ServerLifecycleEvents.SERVER_STARTED.register(server -> {
			overworld = server.getLevel(Level.OVERWORLD);
			Configs.applyCalculatedCapabilities();
			ConfigParser.loadConfig();
			selfTestMixinTargets();
		});

        LOGGER.info("{} loaded.", LOGGER.getName());
	}

	private static void selfTestMixinTargets() {
		String[] targets = {
			"net.minecraft.world.level.block.CropBlock",
			"net.minecraft.world.level.block.PitcherCropBlock",
			"net.minecraft.world.level.block.FarmBlock",
			"net.minecraft.world.level.block.PowderSnowBlock",
			"net.minecraft.world.level.block.TurtleEggBlock",
			"net.minecraft.world.entity.ai.goal.BreakDoorGoal",
			"net.minecraft.world.entity.ai.goal.EatBlockGoal",
			"net.minecraft.world.entity.ai.goal.RemoveBlockGoal",
			"net.minecraft.world.entity.ai.behavior.HarvestFarmland",
			"net.minecraft.world.entity.animal.allay.Allay",
			"net.minecraft.world.entity.monster.Creeper",
			"net.minecraft.world.entity.boss.enderdragon.EndCrystal",
			"net.minecraft.world.entity.boss.enderdragon.EnderDragon",
			"net.minecraft.world.entity.monster.EnderMan$EndermanLeaveBlockGoal",
			"net.minecraft.world.entity.monster.EnderMan$EndermanTakeBlockGoal",
			"net.minecraft.world.entity.animal.fox.Fox$FoxEatBerriesGoal",
			"net.minecraft.world.entity.projectile.hurtingprojectile.LargeFireball",
			"net.minecraft.world.entity.LightningBolt",
			"net.minecraft.world.entity.LivingEntity",
			"net.minecraft.world.entity.item.PrimedTnt",
			"net.minecraft.world.entity.vehicle.minecart.MinecartTNT",
			"net.minecraft.world.entity.animal.rabbit.Rabbit$RaidGardenGoal",
			"net.minecraft.world.entity.monster.Ravager",
			"net.minecraft.world.entity.monster.Silverfish$SilverfishWakeUpFriendsGoal",
			"net.minecraft.world.entity.monster.Silverfish$SilverfishMergeWithStoneGoal",
			"net.minecraft.world.entity.projectile.hurtingprojectile.SmallFireball",
			"net.minecraft.world.entity.animal.golem.SnowGolem",
			"net.minecraft.world.entity.animal.turtle.Turtle$TurtleLayEggGoal",
			"net.minecraft.world.entity.boss.wither.WitherBoss",
			"net.minecraft.world.entity.projectile.hurtingprojectile.WitherSkull"
		};

		for (String target : targets) {
			try {
				Class.forName(target);
				LOGGER.info("Self-test loaded {}", target);
			} catch (Throwable t) {
				LOGGER.error("Self-test FAILED for {}", target, t);
			}
		}
	}
}
