
import javax.swing.SwingUtilities;

import nimie_login.LoginForm;
import nimie_login.model.User;

import ninarasa.reservasi.DenahMeja;
import ninarasa.reservasi.LayananReservasi;

import ninarasa.pemesanan.LayananPemesanan;

import ninarasa.pembayaran.GatewayPembayaran;
import ninarasa.pembayaran.MidtransSimulasi;
import ninarasa.pembayaran.LayananPembayaran;

public class main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            // Menjalankan halaman Login
            LoginForm loginForm = new LoginForm(main::setelahLogin);
            loginForm.setVisible(true);

        });
    }

    private static void setelahLogin(User user) {

        // Inisialisasi modul Reservasi
        DenahMeja denahMeja = new DenahMeja();
        LayananReservasi layananReservasi =
                new LayananReservasi(denahMeja);

        // Inisialisasi modul Pemesanan
        LayananPemesanan layananPemesanan =
                new LayananPemesanan();

        // Inisialisasi modul Pembayaran
        GatewayPembayaran gateway =
                new MidtransSimulasi(false);

        LayananPembayaran layananPembayaran =
                new LayananPembayaran(
                        gateway,
                        layananPemesanan,
                        "SECRET_DEMO"
                );

        System.out.println("=== NINARASA ===");
        System.out.println("Login berhasil!");
        System.out.println("Username: " + user.getUsername());
        System.out.println("Role: " + user.getRole());

        System.out.println("Modul Reservasi siap.");
        System.out.println("Modul Pemesanan siap.");
        System.out.println("Modul Pembayaran siap.");
    }
}
