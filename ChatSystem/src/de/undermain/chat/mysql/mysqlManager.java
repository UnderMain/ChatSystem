package de.undermain.chat.mysql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class mysqlManager {

	private Connection con;
	private final String host;
	private final int port;
	private final String database;
	private final String username;
	private final String password;
	private boolean isConnected = false;
	
	public mysqlManager(String host, int port, String database, String username, String password) {
		
		this.host = host;
		this.port = port;
		this.database = database;
		this.username = username;
		this.password = password;
		
	}
	
	public void connect() throws SQLException {
		if(con != null && !con.isClosed()) {
			return;
		}
		String url = "jdbc:mysql://" + host + ":" + port + "/" + database + "?useSSL=false&autoReconnect=true";
		con = DriverManager.getConnection(url, username, password);

	    try (PreparedStatement stmt = con.prepareStatement("SELECT 1")) {
	        stmt.executeQuery(); // Wenn das fehlschlägt, wird eine SQLException geworfen
	        isConnected = true;
	    } catch (SQLException e) {
	        isConnected = false;
	        throw new SQLException("Verbindung zur MySQL-Datenbank konnte nicht hergestellt werden.", e);
	    }
	}
	
	public void disconnect() throws SQLException {
		if(con != null && !con.isClosed()) {
			con.close();
			isConnected = false;
			System.out.println("Verbindung geschlossen!");
		}
	}
	
	public PreparedStatement prepareStatement(String query) throws SQLException {
		return con.prepareStatement(query);
	}
	
	public Connection getConnection() {
		return con;
	}
	
	public boolean isConnected() {
		return isConnected;
	}
	
}
