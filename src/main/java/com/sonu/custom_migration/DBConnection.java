package com.sonu.custom_migration;
import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    private static final String url="jdbc:mysql://localhost:3306/migration_db";
    private static final String user="root";
    private static final String password="Sonu@123";
    public static Connection getConnection() throws Exception{
        Connection connection = DriverManager.getConnection(url,user,password);
        System.out.println("Database Connected Successfully");
        return connection;
    }
}
