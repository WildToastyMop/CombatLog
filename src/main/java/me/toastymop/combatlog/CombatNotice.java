package me.toastymop.combatlog;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.bossevents.CustomBossEvent;
import net.minecraft.server.bossevents.CustomBossEvents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.BossEvent;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;

//? if >=1.21.11 {
import net.minecraft.resources.Identifier;
//?} else {
/*import net.minecraft.resources.Identifier;
*///?}

import me.toastymop.combatlog.config.CombatConfig;

import static me.toastymop.combatlog.CombatTicks.tickRate;
import static me.toastymop.combatlog.config.CombatConfig.Config.combatTime;
import static me.toastymop.combatlog.config.CombatConfig.Config.noticeType;

public class CombatNotice {

	public static void displayNotice(ServerPlayer player,int tagTime, boolean endCombat) {
		MinecraftServer server = player.level().getServer();
		CustomBossEvents bossManager = server.getCustomBossEvents();
		//? if >= 1.21.1 {
		Identifier bossID = Identifier.fromNamespaceAndPath("combatlog", player.getUUID().toString());
		//?} else
		//Identifier bossID = Identifier.tryBuild("combatlog", player.getUUID().toString());
		if (!endCombat && CombatConfig.Config.combatNotice) {
			String message = CombatConfig.Config.inCombat
					.replace("{timeLeft}", String.valueOf(tagTime / tickRate));
			//? if >=1.19 {
			MutableComponent inCombat = Component.literal(message);
			//?} else {
			/*TextComponent inCombat = new TextComponent(message);
			 *///?}

			if (Objects.equals(noticeType, "hotbar")) {
				//? if <=1.21.11 {
                    	/*player.displayClientMessage(inCombat
                            .withStyle(Style.EMPTY.withColor(ChatFormatting.RED)), true);
						*///?} else {
				player.sendOverlayMessage(inCombat
						.withStyle(Style.EMPTY.withColor(ChatFormatting.RED)));
				//?}
			} else if (Objects.equals(noticeType, "bossbar")) {
				CustomBossEvent event = bossManager.get(bossID);
				if (event == null) {
					event = bossManager.create(/*? >1.21.11 >> 'bossID'*/ RandomSource.create(), bossID, inCombat);
					event.setColor(BossEvent.BossBarColor.RED);
				}
				event.addPlayer((ServerPlayer) player);
				event.setName(inCombat);
				event.setProgress((float) (tagTime / tickRate) / combatTime);
			}
		}

		if (endCombat && CombatConfig.Config.combatNotice) {
			//? if >=1.19 {
			MutableComponent outCombat = Component.literal(CombatConfig.Config.outCombat);
			//?} else {
			/*TextComponent outCombat = new TextComponent(CombatConfig.Config.outCombat);
			 *///?}

			if (Objects.equals(noticeType, "hotbar")) {
				//? if <=1.21.11 {
                    	/*player.displayClientMessage(outCombat
                            .withStyle(Style.EMPTY.withColor(ChatFormatting.GREEN)), true);
						*///?} else {
				player.sendOverlayMessage(outCombat
						.withStyle(Style.EMPTY.withColor(ChatFormatting.GREEN)));
				//?}
			} else if (Objects.equals(noticeType, "bossbar")) {
				CustomBossEvent event = bossManager.get(bossID);
				if (event == null) {
					return;
				}
				event.setName(outCombat);
				event.setProgress((float) (tagTime / tickRate) / combatTime);
				event.setColor(BossEvent.BossBarColor.GREEN);
				Timer timer = new Timer("BossTimer", true);
				timer.schedule(new TimerTask() {
					@Override
					public void run() {
						server.execute(() -> {
							destroyBossBar(player);
						});
					}
				}, 3000);
			}
		}
	}
	public static void destroyBossBar(ServerPlayer player) {
		//? if >=1.20 {
		MinecraftServer server = player.level().getServer();
		//?} else {
		/*MinecraftServer server = player.getLevel().getServer();*/
		//?}

		CustomBossEvents bossManager = server.getCustomBossEvents();

		//? if >=1.21.11 {
		Identifier bossID = Identifier.tryParse("combatlog:" + player.getStringUUID());
		//?} else {
		/*Identifier bossID = Identifier.tryParse("combatlog:" + player.getStringUUID());
		*///?}

		if (bossID == null) {
			return;
		}

		CustomBossEvent event = bossManager.get(bossID);
		if (event == null) {
			return;
		}

		event.removeAllPlayers();
		bossManager.remove(event);
	}
}
