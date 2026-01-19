import java.util.InputMismatchException;
import java.util.Scanner;

public class main {
    public Scanner sc = new Scanner(System.in);
    static final int MAX_DATA = 2;
    String[] namaPeminjam = new String[MAX_DATA];
    String[] judulBuku = new String[MAX_DATA];
    String[] jenisAnggota = new String[MAX_DATA];
    int[] durasiPinjam = new int[MAX_DATA];
    double[] totalBiaya = new double[MAX_DATA];
    String[] kategoriPeminjaman = new String[MAX_DATA];
    boolean sudahIsi = false;

    public void Menu() {
        System.out.println("\n=== Sistem Peminjaman Buku Perpustakaan ===");
        System.out.println("1. Mencatat Peminjaman Buku");
        System.out.println("2. Menampilkan Seluruh Data Peminjaman");
        System.out.println("3. Menampilkan Ringkasan Peminjaman");
        System.out.println("4. Keluar dari Program");
    }

    public void InputData() {
        System.out.println("======= Input Data Peminjaman Buku =======");
        for (int x = 0; x < MAX_DATA; x++) {
            try {
                System.out.println("\nData ke-" + (x + 1));
                System.out.print("Masukkan Nama Peminjam: ");
                namaPeminjam[x] = sc.nextLine();
                
                System.out.print("Masukkan Judul Buku: ");
                judulBuku[x] = sc.nextLine();
                
                System.out.print("Masukkan Jenis Anggota (Siswa/Mahasiswa/Umum): ");
                jenisAnggota[x] = sc.nextLine();
                
                System.out.print("Masukkan Jumlah Hari Peminjaman: ");
                durasiPinjam[x] = sc.nextInt();
                sc.nextLine();

                double tarif = ambilTarifDasar(jenisAnggota[x]);
                double bruto = tarif * durasiPinjam[x];
                
                totalBiaya[x] = hitungBiayaAkhir(bruto, durasiPinjam[x]);
                kategoriPeminjaman[x] = tentukanKategori(totalBiaya[x]);

            } catch (InputMismatchException e) {
                System.out.println("Error: Masukkan input angka yang benar!");
                sc.nextLine();
                x--; 
            }
        }
        sudahIsi = true;
        System.out.println("Data berhasil disimpan.");
    }

    public double ambilTarifDasar(String jenis) {
        if (jenis.equalsIgnoreCase("Siswa")) return 1000;
        if (jenis.equalsIgnoreCase("Mahasiswa")) return 1500;
        return 2000;
    }

    public double hitungBiayaAkhir(double bruto, int hari) {
        if (hari > 7) {
            return bruto * 0.9;
        }
        return bruto;
    }

    public String tentukanKategori(double biaya) {
        if (biaya < 10000) return "Hemat";
        if (biaya <= 20000) return "Standar";
        return "Premium";
    }

    public void TampilData() {
        if (!sudahIsi) {
            System.out.println("Data belum tersedia.");
        } else {
            System.out.println("===== Daftar Seluruh Peminjaman Buku =====");
            for (int x = 0; x < MAX_DATA; x++) {
                System.out.println((x + 1) + ". " + namaPeminjam[x] + " | " + judulBuku[x] + 
                                   " | " + jenisAnggota[x] + " | " + durasiPinjam[x] + 
                                   " hari | Rp" + totalBiaya[x] + " | Kategori: " + kategoriPeminjaman[x]);
            }
        }
    }

    public void HitungRingkasan() {
        if (!sudahIsi) {
            System.out.println("Ringkasan tidak dapat ditampilkan.");
        } else {
            double totalPendapatan = 0;
            int s = 0, m = 0, u = 0;
            for (int i = 0; i < MAX_DATA; i++) {
                totalPendapatan += totalBiaya[i];
                if (jenisAnggota[i].equalsIgnoreCase("Siswa")) s++;
                else if (jenisAnggota[i].equalsIgnoreCase("Mahasiswa")) m++;
                else u++;
            }
            System.out.println("===== Ringkasan Peminjaman Buku =====");
            System.out.println("Total Pendapatan: Rp" + totalPendapatan);
            System.out.println("Jumlah Siswa: " + s);
            System.out.println("Jumlah Mahasiswa: " + m);
            System.out.println("Jumlah Umum: " + u);
        }
    }

    public static void main(String[] args) {
        main obj = new main();
        boolean looping = true;
        int pilihan;

        do {
            obj.Menu();
            System.out.print("Pilih menu (1-4): ");
            try {
                pilihan = obj.sc.nextInt();
                obj.sc.nextLine();

                switch (pilihan) {
                    case 1:
                        obj.InputData();
                        break;
                    case 2:
                        obj.TampilData();
                        break;
                    case 3:
                        obj.HitungRingkasan();
                        break;
                    case 4:
                        System.out.println("Keluar program. Total peminjaman: ");
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Pilihan tidak valid!");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Masukkan angka 1-4!");
                obj.sc.nextLine();
            }

            System.out.print("\nApakah kembali ke menu? (yes/nah): ");
            String ulangi = obj.sc.nextLine();
            if (ulangi.equalsIgnoreCase("nah")) {
                looping = false;
            }
        } while (looping);
    }
}