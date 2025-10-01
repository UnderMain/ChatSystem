package de.undermain.chat.mysql;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


import de.undermain.chat.main.Main;

public class queryManager {

	private mysqlManager mysql;
	private Main main;
	public queryManager(mysqlManager mysql, Main main) {
		this.mysql = mysql;
		this.main = main;
	}
	
	public void consoleMessage(String message) {
		main.getServer().getConsoleSender().sendMessage(message);
	}
	
	public void addPlayer(String uuid, String name, String rank) {
		
        if (playerExists(uuid)) {
        	consoleMessage(main.getPrefix() + "Spieler mit UUID " + uuid + " existiert bereits.");
            
            return;
        }
		String query = "INSERT INTO player_database (uuid, name, rank) VALUES (?, ?, ?)";
		try(PreparedStatement stmt = mysql.prepareStatement(query)) {
			stmt.setString(1, uuid);
			stmt.setString(2, name);
			stmt.setString(3, rank);
			stmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	
	
    public boolean playerExists(String uuid) {
        String query = "SELECT COUNT(*) FROM player_database WHERE uuid = ?";
        try (PreparedStatement stmt = mysql.prepareStatement(query)) {
            stmt.setString(1, uuid);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.err.println("Fehler bei der Überprüfung der Spielerexistenz: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
    
    //Wenn die Bullen kommen gebe ich Gas
    //Frag nach wir haben alles da
    //40k zahl die Audemars bar

    
    public String getPlayerRank(String name) {
        String query = "SELECT rank FROM player_database WHERE name = ?";
        try (PreparedStatement stmt = mysql.prepareStatement(query)) {
            stmt.setString(1, name);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getString("rank");
            }
        } catch (SQLException e) {
            System.err.println("Fehler beim Abrufen des Rangs des Spielers: " + e.getMessage());
            e.printStackTrace();
        }
        return ""; // Optional zurückgeben, wenn der Spieler nicht gefunden wird
    }
    
    public String getGroupPrefix(String groupName) {
        String query = "SELECT prefix FROM groups WHERE rank_name = ?";
        try (PreparedStatement stmt = mysql.prepareStatement(query)) {
            stmt.setString(1, groupName);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getString("prefix");
            }
        } catch (SQLException e) {
            System.err.println("Fehler beim Abrufen des Prefix der Gruppe: " + e.getMessage());
            e.printStackTrace();
        }
        return ""; // Optional zurückgeben, wenn der Spieler nicht gefunden wird
    }
    
    public int getGroupPrio(String groupName) {
        String query = "SELECT priority FROM groups WHERE rank_name = ?";
        try (PreparedStatement stmt = mysql.prepareStatement(query)) {
            stmt.setString(1, groupName);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("priority");
            }
        } catch (SQLException e) {
            System.err.println("Fehler beim Abrufen des Prefix der Gruppe: " + e.getMessage());
            e.printStackTrace();
        }
        return 0; // Optional zurückgeben, wenn der Spieler nicht gefunden wird
    }
	
}
