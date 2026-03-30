package com.sample.core.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    public static Connection getConnection() {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/barcito",
                "root",
                "1234"
            );

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}