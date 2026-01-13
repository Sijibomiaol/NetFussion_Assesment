package com.netfussion.dao;

import com.netfussion.model.BankFixedAsset;
import java.io.InputStream;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class AssetDAO {
    private String url;
    private String user;
    private String password;

    public AssetDAO() {
        try {
            Properties props = new Properties();
            InputStream input = getClass().getClassLoader().getResourceAsStream("db.properties");
            props.load(input);
            url = props.getProperty("db.url");
            user = props.getProperty("db.user");
            password = props.getProperty("db.password");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Connection getConnection() throws SQLException {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return DriverManager.getConnection(url, user, password);
    }

    public List<BankFixedAsset> getAllAssets() {
        List<BankFixedAsset> assets = new ArrayList<>();
        String sql = "SELECT * FROM bank_fixed_assets ORDER BY id";
        
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                BankFixedAsset asset = new BankFixedAsset();
                asset.setId(rs.getInt("id"));
                asset.setCategoryId(rs.getString("category_id"));
                asset.setAssetsName(rs.getString("assets_name"));
                asset.setAssetsAmount(rs.getDouble("assets_amount"));
                asset.setDurationMonths(rs.getInt("duration_months"));
                asset.setPurchasedDate(rs.getDate("purchased_date"));
                asset.setBranch(rs.getString("branch"));
                asset.setLastDepDate(rs.getDate("last_dep_date"));
                asset.setStatus(rs.getString("status"));
                assets.add(asset);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return assets;
    }
}
