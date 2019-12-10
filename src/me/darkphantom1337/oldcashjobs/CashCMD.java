package me.darkphantom1337.oldcashjobs;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public class CashCMD implements CommandExecutor {

	/*
	 * Author: DarkPhantom1337
	 */

	private static Main plugin;

	@SuppressWarnings("static-access")
	public CashCMD(Main plugin) {
		this.plugin = plugin;
	}

	@SuppressWarnings({ "static-access", "deprecation" })
	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		Integer size = args.length;
		if (size == 0 || size >= 3) {
			sender.sendMessage("§cТакой команды не существует!");
			return false;
		}
		if (!sender.hasPermission("oldcashjobs.admin")) {
			sender.sendMessage("§cУ вас нет права на использование этой команды!");
			return false;
		}
		if (size == 1) {
			if (args[0].equalsIgnoreCase("reload")) {
				plugin.cfg.reloadConfigFile();
				plugin.data.reloadDataFile();
				sender.sendMessage("§a[OLDcashJOBS] Вы успешно перезагрузили плагин!");
				return true;
			}
		}
		if (size == 2) { // /cash give <nick>
			if (args[0].equalsIgnoreCase("give")) {
				String nick = args[1];
				Integer cash = plugin.cfg.getCash(CashCore.getRank(nick));
				plugin.getEconomy().depositPlayer(nick, cash);
				Bukkit.getPlayer(nick).sendMessage(plugin.cfg.cashmsg().replaceAll("%summa%", cash.toString()));
				sender.sendMessage("§a[OLDcashJOBS] Вы выдали зарплату игроку §e" + nick
						+ ", §aего зарплата составили §e" + cash + "§a $");
				return true;
			}
		}
		sender.sendMessage("§cТакой команды не существует!");
		return false;
	}

}
