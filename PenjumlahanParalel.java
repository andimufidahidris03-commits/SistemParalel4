import java.util.Random;

public class PenjumlahanParalel {

    // Kelas Thread untuk menghitung jumlah sebagian data array
    static class SumTask extends Thread {

        // Menyimpan array yang akan dihitung
        private int[] data;

        // Menyimpan indeks awal dan akhir bagian array
        private int start;
        private int end;

        // Menyimpan hasil penjumlahan sementara (partial sum)
        private long partialSum;

        // Constructor untuk menerima data dan rentang indeks
        public SumTask(int[] data, int start, int end) {
            this.data = data;
            this.start = start;
            this.end = end;
        }

        // Method yang otomatis dijalankan saat thread.start() dipanggil
        @Override
        public void run() {

            // Inisialisasi hasil sementara
            partialSum = 0;

            // Menjumlahkan elemen array sesuai bagian yang diberikan
            for (int i = start; i < end; i++) {
                partialSum += data[i];
            }
        }

        // Mengembalikan hasil penjumlahan bagian ini
        public long getPartialSum() {
            return partialSum;
        }
    }

    public static void main(String[] args) throws InterruptedException {

        // Menentukan ukuran data yang besar
        int ukuranArray = 10000000;

        // Membuat array dengan ukuran 10 juta elemen
        int[] data = new int[ukuranArray];

        // Membuat objek Random untuk menghasilkan angka acak
        Random random = new Random();

        // Mengisi seluruh elemen array dengan angka acak 1-100
        for (int i = 0; i < ukuranArray; i++) {
            data[i] = random.nextInt(100) + 1;
        }

        // Menentukan jumlah thread yang digunakan
        // Semakin banyak thread, semakin banyak pekerjaan yang bisa dilakukan bersamaan
        int jumlahThread = 4;

        // Membuat array untuk menyimpan objek thread
        SumTask[] threads = new SumTask[jumlahThread];

        // Menghitung ukuran data yang akan diproses tiap thread
        int chunkSize = ukuranArray / jumlahThread;

        // Mencatat waktu mulai proses paralel
        long startTime = System.nanoTime();

        // Membagi data ke beberapa thread
        for (int i = 0; i < jumlahThread; i++) {

            // Menentukan indeks awal bagian data
            int start = i * chunkSize;

            int end;

            // Thread terakhir mengambil sisa data agar tidak ada data yang terlewat
            if (i == jumlahThread - 1) {
                end = ukuranArray;
            } else {
                end = start + chunkSize;
            }

            // Membuat thread baru untuk menghitung bagian tertentu
            threads[i] = new SumTask(data, start, end);

            // Menjalankan thread secara paralel
            threads[i].start();
        }

        // Menunggu semua thread selesai bekerja
        for (int i = 0; i < jumlahThread; i++) {

            // join() membuat program utama berhenti sementara
            // sampai thread yang bersangkutan selesai
            threads[i].join();
        }

        // Variabel untuk menyimpan hasil akhir
        long totalSum = 0;

        // Menggabungkan hasil perhitungan dari setiap thread
        for (int i = 0; i < jumlahThread; i++) {

            // Menambahkan partial sum dari masing-masing thread
            totalSum += threads[i].getPartialSum();
        }

        // Mencatat waktu selesai
        long endTime = System.nanoTime();

        // Menghitung lama eksekusi dalam milidetik
        double executionTime =
                (endTime - startTime) / 1_000_000.0;

        // Menampilkan hasil penjumlahan seluruh data
        System.out.println("Jumlah Total = " + totalSum);

        // Menampilkan jumlah thread yang digunakan
        System.out.println("Jumlah Thread = " + jumlahThread);

        // Menampilkan waktu eksekusi program
        System.out.println("Waktu Eksekusi = " +
                executionTime + " ms");
    }
}