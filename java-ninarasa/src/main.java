
import javax.swing.SwingUtilities;
import java.time.LocalDate;
import java.util.List;

import nimie_login.LoginForm;
import nimie_login.model.User;
import nimie_login.model.Pengguna;

import ninarasa.reservasi.DenahMeja;
import ninarasa.reservasi.LayananReservasi;

import ninarasa.pemesanan.Menu;
import ninarasa.pemesanan.ItemPesanan;
import ninarasa.pemesanan.JenisPesanan;
import ninarasa.pemesanan.Pesanan;
import ninarasa.pemesanan.LayananPemesanan;

import ninarasa.pembayaran.GatewayPembayaran;
import ninarasa.pembayaran.MidtransSimulasi;
import ninarasa.pembayaran.LayananPembayaran;
import ninarasa.pembayaran.Pembayaran;
import ninarasa.pembayaran.NotifikasiPembayaran;

public class main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            LoginForm loginForm = new LoginForm(main::setelahLogin);
            loginForm.setVisible(true);
        });
    }

    private static void setelahLogin(User user) {

        try {

            // 1. Validasi pengguna
            if (!(user instanceof Pengguna)) {
                System.out.println("Akun ini bukan akun pengguna.");
                return;
            }

            Pengguna pengguna = (Pengguna) user;

            System.out.println("=== LOGIN BERHASIL ===");
            System.out.println("Username: " + user.getUsername());
            System.out.println("Role: " + user.getRole());

            // 2. Inisialisasi reservasi
            DenahMeja denah = new DenahMeja();
            LayananReservasi layananReservasi =
                    new LayananReservasi(denah);

            // 3. Pengguna melakukan reservasi meja
            var reservasi = layananReservasi.pesan(
                    pengguna,
                    "MO1",
                    pengguna.getUsername(),
                    2,
                    LocalDate.now().plusDays(1).toString(),
                    "18:00"
            );

            System.out.println("\n=== RESERVASI BERHASIL ===");
            System.out.println("Meja: " + reservasi.getMeja().getId());
            System.out.println("Jumlah orang: 2");
            System.out.println("Tanggal: " + reservasi.getTanggal());
            
            // 4. Inisialisasi pemesanan
            LayananPemesanan layananPemesanan =
                    new LayananPemesanan();

            Menu menu = new Menu(1, "Nasi Goreng", 15000L, 10);
            layananPemesanan.tambahMenu(menu);

            // 5. Membuat pesanan Dine-in
            Pesanan pesanan = layananPemesanan.buatPesanan(
                    pengguna,
                    JenisPesanan.DINE_IN,
                    List.of(new ItemPesanan(menu, 2)),
                    "Tes integrasi",
                    layananReservasi
            );

            System.out.println("\n=== PEMESANAN BERHASIL ===");
            System.out.println("ID Pesanan: " + pesanan.getId());
            System.out.println("Jenis: " + pesanan.getJenis());
            System.out.println("Total: Rp" + pesanan.total());
            System.out.println("Status: " + pesanan.getStatus());

            // 6. Inisialisasi pembayaran
            String secret = "SECRET_DEMO";

            GatewayPembayaran gateway =
                    new MidtransSimulasi(false);

            LayananPembayaran layananPembayaran =
                    new LayananPembayaran(
                            gateway,
                            layananPemesanan,
                            secret
                    );

            // 7. Memulai pembayaran QRIS
            Pembayaran pembayaran =
                    layananPembayaran.mulaiPembayaran(
                            pesanan,
                            "qris"
                    );

            System.out.println("\n=== PEMBAYARAN ===");
            System.out.println("Order ID: " + pembayaran.getOrderId());
            System.out.println("Status: " + pembayaran.getStatus());

            // 8. Simulasi notifikasi pembayaran berhasil
            String statusCode = "200";
            String grossAmount =
                    pembayaran.getJumlah().toPlainString();

            String signature = LayananPembayaran.tandaTangan(
                    pembayaran.getOrderId(),
                    statusCode,
                    grossAmount,
                    secret
            );

            NotifikasiPembayaran notifikasi =
                    new NotifikasiPembayaran(
                            pembayaran.getOrderId(),
                            statusCode,
                            grossAmount,
                            "settlement",
                            "accept",
                            "qris",
                            "TRX-DEMO-001",
                            signature
                    );

            layananPembayaran.terimaNotifikasi(notifikasi);

            // 9. Hasil akhir
            System.out.println("\n=== HASIL INTEGRASI ===");
            System.out.println("Status pembayaran: "
                    + pembayaran.getStatus());
            System.out.println("Status pesanan: "
                    + pesanan.getStatus());
            System.out.println("Stok akhir: " + menu.getStok());

            System.out.println("\nSemua proses berhasil dijalankan!");

        } catch (Exception e) {
            System.out.println("Proses gagal: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
