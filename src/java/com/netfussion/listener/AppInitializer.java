package com.netfussion.listener;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Properties;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

@WebListener
public class AppInitializer implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("Initializing database...");
        try {
            Properties props = new Properties();
            InputStream input = getClass().getClassLoader().getResourceAsStream("db.properties");
            props.load(input);
            
            Class.forName("org.postgresql.Driver");
            Connection conn = DriverManager.getConnection(
                props.getProperty("db.url"),
                props.getProperty("db.user"),
                props.getProperty("db.password")
            );
            
            Statement stmt = conn.createStatement();
            
            String createTable = "CREATE TABLE IF NOT EXISTS bank_fixed_assets (" +
                "id SERIAL PRIMARY KEY," +
                "category_id VARCHAR(10) NOT NULL," +
                "assets_name VARCHAR(255) NOT NULL," +
                "assets_amount DECIMAL(15, 2) NOT NULL," +
                "duration_months INTEGER NOT NULL," +
                "purchased_date DATE," +
                "branch VARCHAR(100) NOT NULL," +
                "last_dep_date DATE," +
                "status VARCHAR(20) NOT NULL)";
            
            stmt.execute(createTable);
            
            var rs = stmt.executeQuery("SELECT COUNT(*) FROM bank_fixed_assets");
            rs.next();
            int count = rs.getInt(1);
            
            if (count == 0) {
                System.out.println("Loading data from CSV...");
                loadCSV(conn);
            }
            
            stmt.close();
            conn.close();
            System.out.println("Database initialized successfully!");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
    }
    
    private void loadCSV(Connection conn) throws Exception {
        InputStream is = getClass().getClassLoader().getResourceAsStream("data.csv");
        BufferedReader reader = new BufferedReader(new InputStreamReader(is));
        
        String sql = "INSERT INTO bank_fixed_assets (category_id, assets_name, assets_amount, duration_months, purchased_date, branch, last_dep_date, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        
        String line;
        boolean firstLine = true;
        
        while ((line = reader.readLine()) != null) {
            if (firstLine) {
                firstLine = false;
                continue;
            }
            
            String[] fields = line.split(",");
            
            pstmt.setString(1, fields[0].trim());
            pstmt.setString(2, fields[1].trim());
            pstmt.setDouble(3, Double.parseDouble(fields[2].trim()));
            pstmt.setInt(4, Integer.parseInt(fields[3].trim()));
            
            try {
                pstmt.setDate(5, new java.sql.Date(sdf.parse(fields[4].trim()).getTime()));
            } catch (Exception e) {
                pstmt.setNull(5, java.sql.Types.DATE);
            }
            
            pstmt.setString(6, fields[5].trim());
            
            if (fields.length > 6 && !fields[6].trim().isEmpty()) {
                try {
                    pstmt.setDate(7, new java.sql.Date(sdf.parse(fields[6].trim()).getTime()));
                } catch (Exception e) {
                    pstmt.setNull(7, java.sql.Types.DATE);
                }
            } else {
                pstmt.setNull(7, java.sql.Types.DATE);
            }
            
            pstmt.setString(8, fields[7].trim());
            pstmt.executeUpdate();
        }
        
        reader.close();
        pstmt.close();
        System.out.println("CSV data loaded successfully!");
    }
}
