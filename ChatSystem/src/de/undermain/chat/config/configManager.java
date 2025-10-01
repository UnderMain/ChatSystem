package de.undermain.chat.config;

import java.io.File;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;


public class configManager {

	private final JavaPlugin plugin;
    String red = "\u001B[31m";     // Rot
    String yellow = "\u001B[33m";  // Gelb
    String reset = "\u001B[0m";   // Zurücksetzen der Farbe

	public configManager(JavaPlugin plugin) {
		this.plugin = plugin;
	}
	
	public void setupConfigs() {
		
		if(!plugin.getDataFolder().exists()) {
			plugin.getDataFolder().mkdirs();
		}
		saveDefaultConfig("config.yml");
		saveDefaultConfig("mysql.yml");
		saveDefaultConfig("messages.yml");

		System.out.println(red + "System » " + yellow + "Die Configurations Dateien mysql.yml, config.yml und messages.yml wurden erfolgreich geladen!" + reset);

	}
	
	private void saveDefaultConfig(String filename) {
		if(!new File(plugin.getDataFolder(), filename).exists()) {
			plugin.saveResource(filename, false);
		}
	}
	
	public FileConfiguration getConfig() {
		return plugin.getConfig();
	}
	
	public FileConfiguration getMySQLConfig() {
		return YamlConfiguration.loadConfiguration(new File(plugin.getDataFolder(), "mysql.yml"));
	}
	
	public FileConfiguration getMessagesConfig() {
		return YamlConfiguration.loadConfiguration(new File(plugin.getDataFolder(), "messages.yml"));
	}
	
	public JavaPlugin getPlugin() {
		return plugin;
	}
	
}
