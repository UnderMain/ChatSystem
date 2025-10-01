package de.undermain.chat.listener;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.bukkit.ChatColor;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

import de.undermain.chat.config.configManager;
import de.undermain.chat.main.Main;

public class joinListener implements Listener{

	private configManager configManager;
	private Main main;

	public joinListener(configManager configManager, Main main) {
		this.configManager = configManager;
		this.main = main;
	}
	
	@EventHandler
	public void onJoin(PlayerJoinEvent e) {
		Player p = e.getPlayer();
		String playerRank = main.getRank(e.getPlayer().getName());
		String rankPrefix = main.getGroupPrefix(playerRank);
		String tablistName = rankPrefix + " " + e.getPlayer().getName();
		
		
        List<Player> players = new ArrayList<>(main.getServer().getOnlinePlayers());
        List<PlayerRank> playerRanks = new ArrayList<>();

        
        for (Player player : players) {
            String rank = main.getRank(player.getName());
            String prefix = main.getGroupPrefix(rank); // Prefix aus der Datenbank holen
            int prio = main.getPrio(rank); // Hole die Priorität des Rangs

            playerRanks.add(new PlayerRank(player, prefix, prio));
        }
        
        Collections.sort(playerRanks, (pr1, pr2) -> Integer.compare(pr1.getPrio(), pr2.getPrio()));

        
        for (PlayerRank playerRank1 : playerRanks) {
            Player player = playerRank1.getPlayer();
            String displayName = playerRank1.getPrefix() + " " + player.getName();
            player.setPlayerListName(ChatColor.translateAlternateColorCodes('&', displayName));
        }
		
		FileConfiguration cfg = configManager.getMessagesConfig();
		String nachricht1 = cfg.getString("join-message.1").replace("%player%", e.getPlayer().getName()).replace("%rang%", rankPrefix);
		String nachricht2 = cfg.getString("join-message.2").replace("%player%", e.getPlayer().getName()).replace("%rang%", rankPrefix);
		String nachricht3 = cfg.getString("join-message.3").replace("%player%", e.getPlayer().getName()).replace("%rang%", rankPrefix);
		String nachricht4 = cfg.getString("join-message.4").replace("%player%", e.getPlayer().getName()).replace("%rang%", rankPrefix);
		String nachricht5 = cfg.getString("join-message.5").replace("%player%", e.getPlayer().getName()).replace("%rang%", rankPrefix);
		String nachricht6 = cfg.getString("join-message.6").replace("%player%", e.getPlayer().getName()).replace("%rang%", rankPrefix);
		String nachricht7 = cfg.getString("join-message.7").replace("%player%", e.getPlayer().getName()).replace("%rang%", rankPrefix);
		String nachricht8 = cfg.getString("join-message.8").replace("%player%", e.getPlayer().getName()).replace("%rang%", rankPrefix);
		String nachricht9 = cfg.getString("join-message.9").replace("%player%", e.getPlayer().getName()).replace("%rang%", rankPrefix);

		
		@SuppressWarnings("unused")
		String on = cfg.getString("join-message-on");
		
		if(on.equalsIgnoreCase("true")) {
			p.sendMessage(ChatColor.translateAlternateColorCodes('&', nachricht1));
			p.sendMessage(ChatColor.translateAlternateColorCodes('&', nachricht2));
			p.sendMessage(ChatColor.translateAlternateColorCodes('&', nachricht3));
			p.sendMessage(ChatColor.translateAlternateColorCodes('&', nachricht4));
			p.sendMessage(ChatColor.translateAlternateColorCodes('&', nachricht5));
			p.sendMessage(ChatColor.translateAlternateColorCodes('&', nachricht6));
			p.sendMessage(ChatColor.translateAlternateColorCodes('&', nachricht7));
			p.sendMessage(ChatColor.translateAlternateColorCodes('&', nachricht8));
			p.sendMessage(ChatColor.translateAlternateColorCodes('&', nachricht9));

		}
		
		@SuppressWarnings("unused")
		String servermsg = cfg.getString("join-servermessage-on");
		if(servermsg.equalsIgnoreCase("true")) {
			String servermsg1 = cfg.getString("join-server-message.1").replace("%player%", e.getPlayer().getName()).replace("%rang%", rankPrefix);
			e.setJoinMessage(ChatColor.translateAlternateColorCodes('&', servermsg1));

		}else {
			e.setJoinMessage("");
		}




		
	}
	
}
