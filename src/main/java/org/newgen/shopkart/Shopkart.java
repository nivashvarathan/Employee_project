package org.newgen.shopkart;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Shopkart {

    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/test?user=root&password=admin123"
            );

            System.out.println("MySQL connected successfully");

    
            String sql = "INSERT INTO students (name, age) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "Kumar");
            ps.setInt(2, 21);

            ps.executeUpdate();

            System.out.println("Data inserted successfully");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
