// ============================================================
// Nama : Abzachrie Defghi Ferdyan
// NIM : 2902741953
// ============================================================

import java.util.Scanner;

public class Mahasiswa {

    // # No. 1 — Class dan Object                          #

    // --------------------------------------------------------
    // ATRIBUT
    // --------------------------------------------------------
    private String nama;
    private String nim;
    private String jurusan;
    private double ipk;

    // --------------------------------------------------------
    // CONSTRUCTOR — initialize data mahasiswa
    // --------------------------------------------------------
    public Mahasiswa(String nama, String nim, String jurusan, double ipk) {
        this.nama    = nama;
        this.nim     = nim;
        this.jurusan = jurusan;
        this.ipk     = ipk;
    }

    // --------------------------------------------------------
    // METHOD: tampilkanInfo()
    // Menampilkan seluruh data mahasiswa ke konsol
    // --------------------------------------------------------
    public void tampilkanInfo() {
        System.out.println("=== Data Mahasiswa ===");
        System.out.println("Nama    : " + nama);
        System.out.println("NIM     : " + nim);
        System.out.println("Jurusan : " + jurusan);
        System.out.printf ("IPK     : %.2f%n", ipk);
        System.out.println("Status  : " + cekKelulusan());
        System.out.println("Predikat: " + hitungPredikat());
        System.out.println();
    }

    // No. 2 — Enkapsulasi dan Method                              #
  
    // --------------------------------------------------------
    // GETTER — baca nilai atribut dari luar class
    // --------------------------------------------------------
    public String getNama()    { return nama; }
    public String getNim()     { return nim; }
    public String getJurusan() { return jurusan; }
    public double getIpk()     { return ipk; }

    // --------------------------------------------------------
    // SETTER — update ipk dengan validasi range 0.00 - 4.00
    // --------------------------------------------------------
    public void setIpk(double ipkBaru) {
        if (ipkBaru < 0.0 || ipkBaru > 4.0) {
            System.out.println("IPK tidak valid! Nilai harus antara 0.00 - 4.00.");
        } else {
            this.ipk = ipkBaru;
        }
    }

    // --------------------------------------------------------
    // METHOD: cekKelulusan()
    // Mengembalikan status kelulusan berdasarkan nilai IPK
    //   IPK >= 3.00 -> Lulus
    //   IPK <  3.00 -> Belum Lulus
    // --------------------------------------------------------
    public String cekKelulusan() {
        return (ipk >= 3.00) ? "Lulus" : "Belum Lulus";
    }

    // --------------------------------------------------------
    // METHOD: updateIpk(double ipkBaru)
    // Memperbarui IPK lalu menampilkan info terbaru secara otomatis
    // --------------------------------------------------------
    public void updateIpk(double ipkBaru) {
        setIpk(ipkBaru);      // validasi tetap berjalan lewat setter
        System.out.println("Data berhasil diperbarui!");
        System.out.println();
        tampilkanInfo();      // tampil ulang data + status setelah update
    }

    // # No. 3 — Define Predikat Akademik                        #

    // --------------------------------------------------------
    // METHOD: hitungPredikat()
    // Menentukan predikat akademik berdasarkan rentang IPK:
    //   IPK >= 3.75          -> Dengan Pujian
    //   3.50 <= IPK < 3.75   -> Sangat Memuaskan
    //   3.00 <= IPK < 3.50   -> Memuaskan
    //   IPK < 3.00           -> Perlu Perbaikan
    // --------------------------------------------------------
    public String hitungPredikat() {
        if (ipk >= 3.75) {
            return "Dengan Pujian";
        } else if (ipk >= 3.50) {
            return "Sangat Memuaskan";
        } else if (ipk >= 3.00) {
            return "Memuaskan";
        } else {
            return "Perlu Perbaikan";
        }
    }

    // MAIN METHOD — Entry point program

    public static void main(String[] args) {

        // --- SOAL 1: Membuat 5 objek mahasiswa ---
        Mahasiswa[] daftarMhs = {
            new Mahasiswa("Akmal Pratama",   "2440001", "Teknik Informatika", 3.75),
            new Mahasiswa("Arhan Wahid",   "2440002", "Sistem Informasi",   3.40),
            new Mahasiswa("Reza Budi",  "2440003", "Teknik Informatika", 3.90),
            new Mahasiswa("Joni Suhartono", "2440004", "Teknik Industri",    3.00),
            new Mahasiswa("Ilham Noer",     "2440005", "Akuntansi",          3.20)
        };

        // --- SOAL 2: Input NIM & update IPK ---
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan NIM mahasiswa yang ingin diupdate: ");
        String nimInput = scanner.nextLine().trim();

        Mahasiswa target = null;
        for (Mahasiswa mhs : daftarMhs) {
            if (mhs.getNim().equals(nimInput)) {
                target = mhs;
                break;
            }
        }

        if (target == null) {
            System.out.println("Mahasiswa dengan NIM " + nimInput + " tidak ditemukan.");
        } else {
            System.out.print("Masukkan IPK baru: ");
            double ipkBaru = scanner.nextDouble();
            System.out.println();

            target.updateIpk(ipkBaru);
        }

        scanner.close();
    }
}