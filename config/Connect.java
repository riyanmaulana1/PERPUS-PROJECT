package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.logging.Level;
import java.util.logging.Logger;;

public class Connect{
    private static Connection conn;
    // TODO :menghubungkan dengan MySQL dan memilih db_campus
    public static Connection getConnection(){
        if (conn != null){
            try {
                String url = "jdbc:mysql://localhost:3306/db_campus";
                String user = "root";
                String pass ="1106";
                DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
                conn = (Connection) DriverManager.getConnection(url, user, pass);
                System.out.println("berhasil terkoneksi");
            } catch (Exception e) {
                // TODO: handle exception
                System.out.println("gagal menghubungkan ke database");
                //menampilkan pesan error
                Logger.getLogger(Connect.class.getName()).log(Level.SEVERE, null, e);

            }
        }
        return conn;
    }

}