import java.util.InputMismatchException;
import java.util.Scanner;

public class uaspemrogramansatu_C1_IF1B_0702 {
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

    