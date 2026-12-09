
package nimie_login.config;

import java.sql.Connection;

public class TestConnection {

    public static void main(String[] args) {
        try {
            Connection conn = DatabaseConnection.getConnection();

            System.out.println("Koneksi PostgreSQL berhasil!");

            conn.close();

        } catch (Exception e) {
            System.out.println("Koneksi gagal!");
            e.printStackTrace();
        }
    }
}
