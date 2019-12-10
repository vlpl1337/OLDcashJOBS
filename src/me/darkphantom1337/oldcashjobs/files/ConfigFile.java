package me.darkphantom1337.oldcashjobs.files;

import java.io.File;
import java.io.IOException;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import me.darkphantom1337.oldcashjobs.Main;

public class ConfigFile {

	/*
	 * Author: DarkPhantom1337
	 */

	private static Main plugin;

	@SuppressWarnings("static-access")
	public ConfigFile(Main plugin) {
		this.plugin = plugin;
		setupConfigFile();
	}

	public static FileConfiguration filecfg;
	public static File file;

	public static void setupConfigFile() {
		if (!plugin.getDataFolder().exists()) {
			plugin.getDataFolder().mkdir();
		}
		file = new File(plugin.getDataFolder(), "config.yml");
		if (!file.exists()) {
			try {
				file.createNewFile();
			} catch (IOException localIOException) {
			}
		}
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	public static FileConfiguration getConfigFile() {
		return filecfg;
	}

	public static void saveConfigFile() {
		try {
			filecfg.save(file);
		} catch (IOException localIOException) {
		}
	}

	public static void reloadConfigFile() {
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}
	
	public static Boolean isSet() {
		return getConfigFile().isSet("OLDcashJOBS");
	}

	public static void firstFill() {
		getConfigFile().set("OLDcashJOBS", " File: config.yml || Author: DarkPhantom1337");
		getConfigFile().set("Cash-Message", "§aВам была выдана зарплата за пол часа работы в размере §e%summa% §a$");
		getConfigFile().set("Ranks.Member", 100);
		getConfigFile().set("Ranks.Police1", 500);
		getConfigFile().set("Ranks.Police2", 800);
		saveConfigFile();
	}
	
	public static Boolean isCash(String rank) {
		return getConfigFile().isSet("Ranks." + rank);
	}
	
	public static Integer getCash(String rank) {
		return getConfigFile().getInt("Ranks." + rank);
	}
	
	public static String cashmsg() {
		return getConfigFile().getString("Cash-Message");
	}

}
