package de.undermain.chat.main;

import java.sql.SQLException;

import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import de.undermain.chat.config.configManager;
import de.undermain.chat.listener.chatListener;
import de.undermain.chat.listener.joinListener;
import de.undermain.chat.mysql.mysqlManager;
import de.undermain.chat.mysql.queryManager;


public class Main extends JavaPlugin {

	private static Main instance;
	private String prefix;
	private configManager configManager;
	private mysqlManager mysqlManager;
	private queryManager queryManager;
	ConsoleCommandSender console = getServer().getConsoleSender();
	public String getPrefix() {
		return prefix;
	}
	public void leer(int zahl) {
        for (int i = 0; i < zahl; i++) {
        	console.sendMessage("");
        }
	}
	
	
	
	public void onEnable() {
		instance = this;
		prefix  = "§cSystem §7» ";
		

		
		this.configManager = new configManager(this);
		FileConfiguration cfgg = configManager.getMySQLConfig();
		String host = cfgg.getString("host");
		int port = cfgg.getInt("port");
		String database = cfgg.getString("database");
		String username = cfgg.getString("username");
		String password = cfgg.getString("password");
		this.mysqlManager = new mysqlManager(host, port, database, username, password);
		
		try {
			mysqlManager.connect();
			queryManager = new queryManager(mysqlManager, this);

		} catch (SQLException e) {
		}

		
		configManager.setupConfigs();
		getServer().getPluginManager().registerEvents(new joinListener(configManager, this), this);
		getServer().getPluginManager().registerEvents(new chatListener(configManager, this), this);

		console.sendMessage("███████████████████████████████████████████████████████████████████\r\n"
				+ "█────█─██─█────█───█████───█──█──█───█───█───█─███─████────██──█──█\r\n"
				+ "█─██─█─██─█─██─██─██████─████───██─████─██─███──█──████─██──██───██\r\n"
				+ "█─████────█────██─██───█───███─███───██─██───█─█─█─████────████─███\r\n"
				+ "█─██─█─██─█─██─██─████████─███─█████─██─██─███─███─████─██──███─███\r\n"
				+ "█────█─██─█─██─██─██████───███─███───██─██───█─███─████────████─███\r\n"
				+ "███████████████████████████████████████████████████████████████████\r\n"
				+ "");
		console.sendMessage("█───█─███─███─████─████─████─███─█──█─███\r\n"
				+ "██─██─█────█──█──█─█──█─█──█──█──██─█──█─\r\n"
				+ "█─█─█─███──█──████─████─█──█──█──█─██──█─\r\n"
				+ "█───█─█────█──█──█─█────█──█──█──█──█──█─\r\n"
				+ "█───█─███──█──█──█─█────████─███─█──█──█─\r\n"
				+ ""
				+ "");
		console.sendMessage("§m§b-----------------------------------------------");
		console.sendMessage("");
		console.sendMessage(" §c§lChat-System §7by §3metapoint §7Version §a§l1.1");
		console.sendMessage("");
		console.sendMessage(" §eMySQL Status §7» " + status());
		console.sendMessage("");
		console.sendMessage("§m§b-----------------------------------------------");




		
	}
	
	
	public String status() {
		
		try {
			if(mysqlManager.isConnected() == true ) {
				return "§aVerbunden!";
			}else if(mysqlManager.isConnected() == false) {
				return "§cNicht Verbunden!";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "";
	}
	public String getRank(String name) {
		return queryManager.getPlayerRank(name);
	}
	public String getGroupPrefix(String groupName) {
		return queryManager.getGroupPrefix(groupName);
	}
	
	public int getPrio(String groupName) {
		return queryManager.getGroupPrio(groupName);
	}
	
	public void onDisable() {
		try {
			mysqlManager.disconnect();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public static Main getInstance() {
		return instance;

	}
	
}
