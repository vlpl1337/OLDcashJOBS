package me.darkphantom1337.oldcashjobs;

import java.io.File;

import org.bukkit.Bukkit;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class CashCore {

	/*
	 * Author: DarkPhantom1337
	 */

	private static Main plugin;

	@SuppressWarnings("static-access")
	public CashCore(Main plugin) {
		this.plugin = plugin;
	}

	public static BukkitRunnable cash_core = null;

	public static void startCashCore() {
		cash_core = new BukkitRunnable() {

			@SuppressWarnings({ "static-access", "deprecation" })
			@Override
			public void run() {
				for (Player p : Bukkit.getOnlinePlayers()) {
					String nick = p.getName(), rank = getRank(nick);
					if (plugin.cfg.isCash(rank)) {
						if (plugin.data.getTime(p.getUniqueId())+1 >= 30) {
							plugin.data.setTime(p.getUniqueId(), 0);
							Integer cash = plugin.cfg.getCash(CashCore.getRank(nick));
							plugin.getEconomy().depositPlayer(nick, cash);
							p.sendMessage(plugin.cfg.cashmsg().replaceAll("%summa%", cash.toString()));
						} else {
							plugin.data.addTime(p.getUniqueId());
						}
					}
				}
			}
		};
		cash_core.runTaskTimerAsynchronously(plugin, 60, 1200);
	}

	public static String getRank(String nick) {
		File playerFile = new File("plugins" + File.separator + "PowerRanks" + File.separator + "Ranks" + File.separator
				+ "Players" + ".yml");
		YamlConfiguration playerYaml = new YamlConfiguration();
		String rank = "RankNotFinded";
		try {
			playerYaml.load(playerFile);
			rank = playerYaml.getString("players." + nick);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rank;
	}

}
