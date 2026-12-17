
import nimie_login.model.Pengguna;

import ninarasa.reservasi.DenahMeja;
import ninarasa.reservasi.LayananReservasi;
import ninarasa.reservasi.Reservasi;

public class UjiReservasi {

    public static void main(String[] args) throws Exception {

        DenahMeja denah = new DenahMeja();
        LayananReservasi layanan = new LayananReservasi(denah);

        Pengguna pengguna1 = new Pengguna("pengguna1");
        Pengguna pengguna2 = new Pengguna("pengguna2");

        System.out.println("=== TES RESERVASI KURSI ===");

        // Tes 1: Pengguna pertama memesan meja
        Reservasi reservasi = layanan.pesan(
                pengguna1,
                "MO1",
                "Pengguna Pertama",
                2,
                "2026-12-20",
                "18:00"
        );

        System.out.println("Tes 1: Berhasil memesan meja");
        System.out.println("Meja: " + reservasi.getMeja().getId());
        System.out.println("Reservasi aktif: " + reservasi.aktif());

        // Tes 2: Pengguna kedua mencoba meja yang sama
        System.out.println("\nTes 2: Pengguna lain mencoba meja yang sama");

        try {
            layanan.pesan(
                    pengguna2,
                    "MO1",
                    "Pengguna Kedua",
                    2,
                    "2026-12-20",
                    "19:00"
            );

            System.out.println("Gagal: meja seharusnya tidak tersedia.");

        } catch (Exception e) {
            System.out.println("Berhasil ditolak: " + e.getMessage());
        }

        // Tes 3: Pengguna pertama mengganti meja
        System.out.println("\nTes 3: Mengganti meja");

        Reservasi reservasiBaru = layanan.pesan(
                pengguna1,
                "MO2",
                "Pengguna Pertama",
                3,
                "2026-12-20",
                "19:00"
        );

        System.out.println("Meja baru: " + reservasiBaru.getMeja().getId());
        System.out.println("Reservasi lama aktif: " + reservasi.aktif());
        System.out.println("Reservasi baru aktif: " + reservasiBaru.aktif());

        System.out.println("\n=== SELESAI ===");
    }
}
