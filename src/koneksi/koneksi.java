/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package koneksi;
import java.sql.*;
/**
 *
 * @author root
 */
public class koneksi {
    private Connection koneksi;
  public Connection connect() {
    Connection conn = null;
    try {
        String url = "jdbc:mysql://localhost/penjualan";
        String user = "root";
        String pass = "";
        conn = DriverManager.getConnection(url, user, pass);
    } catch (SQLException e) {
        System.out.println("Koneksi gagal: " + e);
    }
    return conn;
}
}