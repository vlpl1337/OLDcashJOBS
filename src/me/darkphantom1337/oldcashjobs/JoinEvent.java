package me.darkphantom1337.oldcashjobs;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

import me.darkphantom1337.oldcashjobs.files.DataFile;

public class JoinEvent implements Listener {

	/*
	 * Author: DarkPhantom1337
	 */

	@SuppressWarnings("unused")
	private static Main plugin;

	@SuppressWarnings("static-access")
	public JoinEvent(Main plugin) {
		this.plugin = plugin;
	}

	@EventHandler
	public void onJoinPlayer(PlayerJoinEvent e) {
		if (DataFile.getDataFile().isSet(e.getPlayer().getUniqueId().toString()) == true)
			DataFile.setTime(e.getPlayer().getUniqueId(), 0);
	}

}
