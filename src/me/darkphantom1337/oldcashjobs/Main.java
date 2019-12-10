package me.darkphantom1337.oldcashjobs;

import org.bukkit.Bukkit;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.java.JavaPlugin;

import me.darkphantom1337.oldcashjobs.files.ConfigFile;
import me.darkphantom1337.oldcashjobs.files.DataFile;
import net.milkbowl.vault.economy.Economy;

public class Main extends JavaPlugin {

	/*
	 * Author: DarkPhantom1337
	 */

	private static Economy economy = null;
	public static ConfigFile cfg;
	public static DataFile data;

	public void onEnable() {
		loadFiles();
		setupEconomy();
		new CashCore(this);
		CashCore.startCashCore();
		Bukkit.getPluginCommand("cash").setExecutor(new CashCMD(this));
		Bukkit.getPluginManager().registerEvents(new JoinEvent(this), this);
		send("\n\n\n&aПлагин &eOLDcashJOBS  &aуспешно включён!&e(v.1.0.0)\n         --> &eby DarkPhantom1337\n\n");

	}

	public void onDisable() {
		send("\n\n\n&cПлагин &eOLDcashJOBS  &cуспешно включён!&e(v.1.0.0)\n         --> &eby DarkPhantom1337\n\n");
	}

	public static void send(String s) {
		Bukkit.getServer().getConsoleSender().sendMessage(s.replace("&", "§"));
	}

	@SuppressWarnings("static-access")
	public void loadFiles() {
		cfg = new ConfigFile(this);
		data = new DataFile(this);
		if (cfg.isSet())
			cfg.saveConfigFile();
		else
			cfg.firstFill();
		if (data.isSet())
			data.saveDataFile();
		else
			data.firstFill();
	}

	private boolean setupEconomy() {
		if (getServer().getPluginManager().getPlugin("Vault") == null) {
			return false;
		}
		RegisteredServiceProvider<Economy> rsp = getServer().getServicesManager().getRegistration(Economy.class);
		if (rsp == null) {
			return false;
		}
		economy = rsp.getProvider();
		return economy != null;
	}

	public static Economy getEconomy() {
		return economy;
	}

}
