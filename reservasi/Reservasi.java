
package ninarasa.reservasi;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;

import nimie_login.model.Pengguna;

/** Satu baris reservasi meja. Selama statusnya AKTIF, meja itu milik pengguna ini. */
public class Reservasi {

    private final int id;
    private final Meja meja;
    private final Pengguna pengguna;
    private String namaPemesan;
    private int jumlahOrang;
    private LocalDate tanggal;
    private LocalTime waktu;
    private StatusReservasi status;
    private Instant dirilisPada;

    public Reservasi(int id, Meja meja, Pengguna pengguna, String namaPemesan,
                     int jumlahOrang, LocalDate tanggal, LocalTime waktu) {
        this.id = id;
        this.meja = meja;
        this.pengguna = pengguna;
        this.namaPemesan = namaPemesan;
        this.jumlahOrang = jumlahOrang;
        this.tanggal = tanggal;
        this.waktu = waktu;
        this.status = StatusReservasi.AKTIF;
    }

    /** Booking ulang meja yang sama: rinciannya diperbarui. */
    public void ubah(String namaPemesan, int jumlahOrang,
                     LocalDate tanggal, LocalTime waktu) {
        this.namaPemesan = namaPemesan;
        this.jumlahOrang = jumlahOrang;
        this.tanggal = tanggal;
        this.waktu = waktu;
    }

    /** Melepas meja. */
    public void lepas() {
        if (status == StatusReservasi.AKTIF) {
            status = StatusReservasi.SELESAI;
            dirilisPada = Instant.now();
        }
    }

    public boolean aktif() {
        return status == StatusReservasi.AKTIF;
    }

    public int getId() {
        return id;
    }

    public Meja getMeja() {
        return meja;
    }

    public Pengguna getPengguna() {
        return pengguna;
    }

    public String getNamaPemesan() {
        return namaPemesan;
    }

    public int getJumlahOrang() {
        return jumlahOrang;
    }

    public LocalDate getTanggal() {
        return tanggal;
    }

    public LocalTime getWaktu() {
        return waktu;
    }

    public StatusReservasi getStatus() {
        return status;
    }

    public Instant getDirilisPada() {
        return dirilisPada;
    }
}
