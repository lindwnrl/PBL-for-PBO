
import java.util.List;

import nimie_login.model.Pengguna;

import ninarasa.pemesanan.Menu;
import ninarasa.pemesanan.ItemPesanan;
import ninarasa.pemesanan.JenisPesanan;
import ninarasa.pemesanan.Pesanan;
import ninarasa.pemesanan.LayananPemesanan;

import ninarasa.reservasi.DenahMeja;
import ninarasa.reservasi.LayananReservasi;

import ninarasa.pembayaran.GatewayPembayaran;
import ninarasa.pembayaran.MidtransSimulasi;
import ninarasa.pembayaran.LayananPembayaran;
import ninarasa.pembayaran.Pembayaran;
import ninarasa.pembayaran.NotifikasiPembayaran;

public class UjiPembayaran {

    public static void main(String[] args) throws Exception {

        String secret = "SECRET_DEMO";

        // 1. Membuat pengguna
        Pengguna pengguna = new Pengguna("pengguna_demo");

        // 2. Menyiapkan modul pemesanan
        LayananPemesanan layananPemesanan = new LayananPemesanan();

        Menu menu = new Menu(1, "Nasi Goreng", 15000L, 10);
        layananPemesanan.tambahMenu(menu);

        // 3. Membuat layanan reservasi
        DenahMeja denahMeja = new DenahMeja();
        LayananReservasi layananReservasi =
                new LayananReservasi(denahMeja);

        // 4. Membuat pesanan takeaway
        Pesanan pesanan = layananPemesanan.buatPesanan(
                pengguna,
                JenisPesanan.TAKEAWAY,
                List.of(new ItemPesanan(menu, 2)),
                "Tes pembayaran",
                layananReservasi
        );

        System.out.println("=== TES PEMESANAN ===");
        System.out.println("ID Pesanan: " + pesanan.getId());
        System.out.println("Total: Rp" + pesanan.total());
        System.out.println("Stok tersisa: " + menu.getStok());
        System.out.println("Status: " + pesanan.getStatus());

        // 5. Membuat pembayaran simulasi
        GatewayPembayaran gateway = new MidtransSimulasi(false);

        LayananPembayaran layananPembayaran =
                new LayananPembayaran(
                        gateway,
                        layananPemesanan,
                        secret
                );

        Pembayaran pembayaran =
                layananPembayaran.mulaiPembayaran(pesanan, "qris");

        System.out.println("\n=== TES PEMBAYARAN ===");
        System.out.println("Order ID: " + pembayaran.getOrderId());
        System.out.println("Status pembayaran: " + pembayaran.getStatus());

        // 6. Membuat tanda tangan notifikasi simulasi
        String statusCode = "200";
        String grossAmount = pembayaran.getJumlah().toPlainString();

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

        // 7. Mengirim notifikasi ke layanan pembayaran
        layananPembayaran.terimaNotifikasi(notifikasi);

        System.out.println("\n=== HASIL AKHIR ===");
        System.out.println("Status pembayaran: " + pembayaran.getStatus());
        System.out.println("Status pesanan: " + pesanan.getStatus());
        System.out.println("Stok akhir: " + menu.getStok());
    }
}
