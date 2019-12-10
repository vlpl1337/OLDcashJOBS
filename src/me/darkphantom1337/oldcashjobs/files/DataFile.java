package me.darkphantom1337.oldcashjobs.files;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import me.darkphantom1337.oldcashjobs.Main;

public class DataFile {

	/*
	 * Author: DarkPhantom1337
	 */

	private static Main plugin;

	@SuppressWarnings("static-access")
	public DataFile(Main plugin) {
		this.plugin = plugin;
		setupDataFile();
	}

	public static FileConfiguration filecfg;
	public static File file;

	public static void setupDataFile() {
		if (!plugin.getDataFolder().exists()) {
			plugin.getDataFolder().mkdir();
		}
		file = new File(plugin.getDataFolder(), "data.yml");
		if (!file.exists()) {
			try {
				file.createNewFile();
			} catch (IOException localIOException) {
			}
		}
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	public static FileConfiguration getDataFile() {
		return filecfg;
	}

	public static void saveDataFile() {
		try {
			filecfg.save(file);
		} catch (IOException localIOException) {
		}
	}

	public static void reloadDataFile() {
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	public static Boolean isSet() {
		return getDataFile().isSet("OLDcashJOBS");
	}

	public static void firstFill() {
		getDataFile().set("OLDcashJOBS", " File: data.yml || Author: DarkPhantom1337");
		saveDataFile();
	}

	public static Integer getTime(UUID id) {
		return getDataFile().getInt(id.toString());
	}

	public static void setTime(UUID id, Integer time) {
		getDataFile().set(id.toString(), time);
		saveDataFile();
	}

	public static void addTime(UUID id) {
		setTime(id, getTime(id) + 1);
	}
}
