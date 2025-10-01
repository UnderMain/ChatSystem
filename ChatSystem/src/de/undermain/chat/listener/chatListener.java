package de.undermain.chat.listener;

import org.bukkit.ChatColor;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

import de.undermain.chat.config.configManager;
import de.undermain.chat.main.Main;

public class chatListener implements Listener{
	
	private configManager configManager;
	private Main main;
	
	public chatListener(configManager configManager, Main main) {
		this.configManager = configManager;
		this.main = main;
	}
	
	@EventHandler
	public void playerChat(AsyncPlayerChatEvent e) {
		String message = e.getMessage();
		
		e.setMessage(ChatColor.translateAlternateColorCodes('&', message));

		String playerRank = main.getRank(e.getPlayer().getName());
		String rankPrefix = main.getGroupPrefix(playerRank);
		String chatFormat = configManager.getConfig().getString("chat-format");
		chatFormat = chatFormat.replace("%player%", e.getPlayer().getName()).replace("%message%", e.getMessage()).replace("%rank%", rankPrefix);
		chatFormat = ChatColor.translateAlternateColorCodes('&', chatFormat);
		e.setFormat(chatFormat);

	}

}
