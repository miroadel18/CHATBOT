package chat;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class database {
    
	//database access 
    // The connection details come from environment variables (see README.md),
    // so no password is written in the code.  Defaults: a local MySQL, user root.
    private static final String DB_URL = envOr("CHATBOT_DB_URL", "jdbc:mysql://localhost:3306/chatbot_db");
    private static final String DB_USER = envOr("CHATBOT_DB_USER", "root");
    private static final String DB_PASSWORD = envOr("CHATBOT_DB_PASSWORD", "");
    
    //an environment variable, or a default when it is not set
    private static String envOr(String name, String fallback) 
    {
        String value = System.getenv(name);
        return (value == null || value.isBlank()) ? fallback : value;
    }
    
    //to hold database connection
    private Connection conn;
    
    //constructor
    public database() 
    {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); //load mysql
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            System.out.println("Database connected successfully!");
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Database connection failed!");
            e.printStackTrace();
        }
    }
    
    public UserInfo checkOrCreateUser(String username) 
    {
        try {
            String checkQuery = "SELECT user_id, first_visit, last_visit FROM users WHERE username = ?";
            PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
            checkStmt.setString(1, username);
            ResultSet rs = checkStmt.executeQuery();
            
            if (rs.next()) 
            {
                int userId = rs.getInt("user_id");
                Timestamp lastVisit = rs.getTimestamp("last_visit");
                
                String updateQuery = "UPDATE users SET last_visit = NOW() WHERE user_id = ?";
                PreparedStatement updateStmt = conn.prepareStatement(updateQuery);
                updateStmt.setInt(1, userId);
                updateStmt.executeUpdate();
                
                System.out.println("Returning user: " + username);
                return new UserInfo(userId, lastVisit, true);
                
            } else 
            {
                String insertQuery = "INSERT INTO users (username) VALUES (?)";
                PreparedStatement insertStmt = conn.prepareStatement(insertQuery, Statement.RETURN_GENERATED_KEYS);
                insertStmt.setString(1, username);
                insertStmt.executeUpdate();
                
                ResultSet generatedKeys = insertStmt.getGeneratedKeys();
                if (generatedKeys.next()) 
                {
                    int userId = generatedKeys.getInt(1);
                    System.out.println("New user created: " + username);
                    return new UserInfo(userId, null, false);
                }
            }
            
        } catch (SQLException e) 
        {
            System.err.println("Error checking/creating user!");
            e.printStackTrace();
        }
        
        return null;
    }
    
    public void saveMessage(int userId, String botName, String botPersonality, String sender, String messageText) {
        try {
            String insertQuery = "INSERT INTO messages (user_id, bot_name, bot_personality, sender, message_text) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(insertQuery);
            stmt.setInt(1, userId);
            stmt.setString(2, botName);
            stmt.setString(3, botPersonality);
            stmt.setString(4, sender);
            stmt.setString(5, messageText);
            stmt.executeUpdate();
            
        } catch (SQLException e) 
        {
            System.err.println("Error saving message!");
            e.printStackTrace();
        }
    }
    
    
    public void closeConnection() 
    {
        try {
            if (conn != null && !conn.isClosed()) 
            {
                conn.close();
                System.out.println("Database connection closed.");
            }
        } catch (SQLException e) 
        {
            e.printStackTrace();
        }
    }
    
    public static class UserInfo 
    {
        public int userId;
        public Timestamp lastVisit;
        public boolean isReturning;
        
        public UserInfo(int userId, Timestamp lastVisit, boolean isReturning) 
        {
            this.userId = userId;
            this.lastVisit = lastVisit;
            this.isReturning = isReturning;
        }
        
        public String getFormattedLastVisit() 
        {
            if (lastVisit == null) return "";
            
            LocalDateTime dateTime = lastVisit.toLocalDateTime();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy 'at' HH:mm");
            return dateTime.format(formatter);
        }
    }
}