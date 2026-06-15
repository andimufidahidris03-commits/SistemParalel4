import java.util.Random;

public class PenjumlahanSerial {

    public static void main(String[] args) {

        // 1. Menentukan ukuran array besar
        int ukuranArray = 10000000; // 10 juta data

        // Membuat array
        int[] data = new int[ukuranArray];

        // Objek Random untuk menghasilkan angka acak
        Random random = new Random();

        // Mengisi array dengan angka acak 1 - 100
        for (int i = 0; i < ukuranArray; i++) {
            data[i] = random.nextInt(100) + 1;
        }

        // 2. Mencatat waktu mulai eksekusi
        long startTime = System.nanoTime();

        // Menjumlahkan seluruh elemen array secara serial
        long total = 0;

        for (int i = 0; i < ukuranArray; i++) {
            total += data[i];
        }

        // 3. Mencatat waktu selesai
        long endTime = System.nanoTime();

        // Menghitung lama eksekusi
        double executionTime = (endTime - startTime) / 1_000_000.0;

        // 4. Menampilkan hasil
        System.out.println("Jumlah seluruh elemen array : " + total);
        System.out.println("Waktu eksekusi : " + executionTime + " ms");
    }
}