package me.despical.clientchecker;

import org.bukkit.ChatColor;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerLoginEvent;
import org.bukkit.event.server.ServerListPingEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class ClientChecker extends JavaPlugin implements Listener {

	@Override
	public void onEnable() {
		getServer().getPluginManager().registerEvents(this, this);
	}

	@EventHandler
	public void onLogin(PlayerLoginEvent event) {
		String[] host = event.getHostname().split(":")[0].split("\0");

		if (host.length <= 1 || !host[1].equals("1973102023")) {
			event.disallow(PlayerLoginEvent.Result.KICK_OTHER, ChatColor.RED + "Bu sunucuya sadece özel bir Client ile giriş yapılabilir!");
		}
	}

	@EventHandler
	public void onPing(ServerListPingEvent event) {
		event.setMotd(ChatColor.AQUA + "Survival Server by Despical & EmirB");
	}
}
