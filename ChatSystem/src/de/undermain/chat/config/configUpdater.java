package de.undermain.chat.config;

import java.io.File;
import java.io.IOException;

import org.bukkit.configuration.file.FileConfiguration;



public class configUpdater {

	private final configManager configManager;
	
	
	public configUpdater(configManager configManager) {
		this.configManager = configManager;	
	}
	
	public void updateConfig() {
		FileConfiguration cfg = configManager.getConfig();
		
		
		
		try {
			cfg.save(new File(configManager.getPlugin().getDataFolder(), "config.yml"));
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}
	
	public void updateMYSQL() {
		FileConfiguration cfg = configManager.getMySQLConfig();

		System.out.println("Config/mysql.yml wurde geladen!");
		try {
			cfg.save(new File(configManager.getPlugin().getDataFolder(), "mysql.yml"));
		} catch (IOException e) {
			e.printStackTrace();
		}

	}
	
}
