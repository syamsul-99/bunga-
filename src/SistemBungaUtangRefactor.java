import java.util.Scanner;

/**
 * Kelas {@code Peminjam} berfungsi untuk menyimpan data peminjam,
 * meliputi nama, jumlah pinjaman, lama pinjaman (dalam bulan), dan bunga per bulan.
 * <p>
 * Kelas ini digunakan sebagai representasi dari satu entitas peminjam
 * yang datanya akan digunakan untuk perhitungan bunga dan total pembayaran.
 * </p>
 *
 * <p><b>Contoh:</b></p>
 * <pre>
 *     Peminjam p = new Peminjam("Andi", 5000000, 6, 3.5);
 * </pre>
 *
 * @author syamsul
 * @version 1.0
 */
class Peminjam {
    private String nama;
    private double jumlahPinjaman;
    private int lamaBulan;
    private double bungaPerBulan;

    /**
     * Konstruktor untuk membuat objek {@code Peminjam} baru.
     *
     * @param nama           nama peminjam
     * @param jumlahPinjaman jumlah uang yang dipinjam
     * @param lamaBulan      durasi pinjaman dalam bulan
     * @param bungaPerBulan  bunga per bulan dalam persen
     */
    public Peminjam(String nama, double jumlahPinjaman, int lamaBulan, double bungaPerBulan) {
        this.nama = nama;
        this.jumlahPinjaman = jumlahPinjaman;
        this.lamaBulan = lamaBulan;
        this.bungaPerBulan = bungaPerBulan;
    }

    /**
     * Mengambil nama peminjam.
     *
     * @return nama peminjam
     */
    public String getNama() {
        return nama;
    }

    /**
     * Mengambil jumlah pinjaman yang diajukan.
     *
     * @return jumlah pinjaman (dalam rupiah)
     */
    public double getJumlahPinjaman() {
        return jumlahPinjaman;
    }

    /**
     * Mengambil lama pinjaman dalam bulan.
     *
     * @return jumlah bulan
     */
    public int getLamaBulan() {
        return lamaBulan;
    }

    /**
     * Mengambil besar bunga per bulan dalam persen.
     *
     * @return bunga per bulan (%)
     */
    public double getBungaPerBulan() {
        return bungaPerBulan;
    }
}

/**
 * Kelas {@code HitungBunga} berfungsi untuk melakukan perhitungan bunga pinjaman
 * dan total pembayaran dari data yang dimiliki oleh objek {@code Peminjam}.
 * <p>
 * Semua method di kelas ini bersifat statis (static), sehingga dapat dipanggil
 * tanpa perlu membuat objek baru.
 * </p>
 *
 * <p><b>Contoh:</b></p>
 * <pre>
 *     double bunga = HitungBunga.totalBunga(peminjam);
 *     double total = HitungBunga.totalBayar(peminjam);
 * </pre>
 */
class HitungBunga {

    /** Konstanta pembagi untuk konversi persen ke desimal. */
    public static final int persenan = 100;

    /**
     * Menghitung total bunga selama masa pinjaman.
     * Rumus: pinjaman * (bunga per bulan / 100) * lama pinjaman.
     *
     * @param p objek {@code Peminjam} yang berisi data pinjaman
     * @return total bunga yang harus dibayar
     */
    public static double totalBunga(Peminjam p) {
        return (p.getJumlahPinjaman() * (p.getBungaPerBulan() / persenan)) * p.getLamaBulan();
    }

    /**
     * Menghitung total pembayaran (pokok + bunga).
     *
     * @param p objek {@code Peminjam} yang berisi data pinjaman
     * @return total pembayaran keseluruhan
     */
    public static double totalBayar(Peminjam p) {
        return p.getJumlahPinjaman() + totalBunga(p);
    }
}

/**
 * Kelas utama {@code SistemBungaUtangRefactor} merupakan titik masuk program
 * untuk melakukan perhitungan bunga pinjaman berdasarkan data dari pengguna.
 * <p>
 * Program ini akan meminta input berupa nama peminjam, jumlah pinjaman,
 * lama pinjaman, dan bunga per bulan, kemudian menampilkan hasil perhitungan
 * berupa total bunga dan total pembayaran.
 * </p>
 *
 * <p><b>Alur program:</b></p>
 * <ol>
 *   <li>Pengguna memasukkan data peminjam</li>
 *   <li>Program menghitung bunga dan total pembayaran</li>
 *   <li>Program menampilkan hasil ke layar</li>
 * </ol>
 *
 * @author syamsul
 * @version 1.0
 */
public class SistemBungaUtangRefactor {

    /**
     * Titik masuk utama program Java.
     *
     * @param args argumen baris perintah (tidak digunakan dalam program ini)
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Peminjam peminjam = inputData(input);
        tampilkanHasil(peminjam);
    }

    /**
     * Menerima input data peminjam dari pengguna melalui terminal.
     *
     * @param input objek {@code Scanner} untuk membaca input dari pengguna
     * @return objek {@code Peminjam} yang berisi data input
     */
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

    /**
     * Menampilkan hasil perhitungan bunga dan total pembayaran peminjam.
     *tesssssssssssssssssssssss
     * @param p objek {@code Peminjam} yang datanya akan ditampilkan
     */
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
