import java.util.Scanner;

// Class untuk menyimpan data peminjam
class Peminjam {
    private String nama;
    private double jumlahPinjaman;
    private int lamaBulan;
    private double bungaPerBulan;

    public Peminjam(String nama, double jumlahPinjaman, int lamaBulan, double bungaPerBulan) {
        this.nama = nama;
        this.jumlahPinjaman = jumlahPinjaman;
        this.lamaBulan = lamaBulan;
        this.bungaPerBulan = bungaPerBulan;
    }

    public String getNama() {
        return nama;
    }

    public double getJumlahPinjaman() {
        return jumlahPinjaman;
    }

    public int getLamaBulan() {
        return lamaBulan;
    }

    public double getBungaPerBulan() {
        return bungaPerBulan;
    }
}

// Class untuk menghitung bunga dan total pembayaran
class HitungBunga {

    public static final int persenan = 100;

    public static double totalBunga(Peminjam p) {
        return (p.getJumlahPinjaman() * (p.getBungaPerBulan() / persenan)) * p.getLamaBulan();
    }

    public static double totalBayar(Peminjam p) {
        return p.getJumlahPinjaman() + totalBunga(p);
    }
}

// Class utama (main program)
public class SistemBungaUtangRefactor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Peminjam peminjam = inputData(input);
        tampilkanHasil(peminjam);
    }

    // Memisahkan logika input data agar kode rapi
    private static Peminjam inputData(Scanner input) {
        System.out.println("=== SISTEM PERHITUNGAN BUNGA UTANG ===");
        System.out.println("=== utang membunuhmu ===");
        System.out.print("Masukkan nama peminjam: ");
        String nama = input.nextLine();
        System.out.print("Masukkan jumlah pinjaman: ");
        double pinjaman = input.nextDouble();
        System.out.print("Masukkan lama pinjaman (bulan): ");
        int bulan = input.nextInt();
        System.out.print("Masukkan bunga per bulan (%): ");
        double bunga = input.nextDouble();

        return new Peminjam(nama, pinjaman, bulan, bunga);
    }

    // Memisahkan logika output agar mudah diatur dan dibaca
    private static void tampilkanHasil(Peminjam p) {
        double bunga = HitungBunga.totalBunga(p);
        double total = HitungBunga.totalBayar(p);

        System.out.println("\n===== RINCIAN PEMBAYARAN =====");
        System.out.println("Nama Peminjam     : " + p.getNama());
        System.out.println("Pinjaman Pokok    : Rp " + p.getJumlahPinjaman());
        System.out.println("Total Bunga       : Rp " + bunga);
        System.out.println("Total Pembayaran  : Rp " + total);
    }
}
