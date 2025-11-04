import java.util.Arrays;

public class CountingSortDescending {

    // Metode utama untuk menjalankan Counting Sort Descending
    public static void countingSortDescending(int[] array) {
        if (array == null || array.length < 2) {
            return;
        }

        // 1. Temukan nilai maksimum (max) dan minimum (min)
        int max = array[0];
        int min = array[0];
        for (int x : array) {
            if (x > max) max = x;
            if (x < min) min = x;
        }

        // Hitung rentang (range) dari data
        int range = max - min + 1;

        // 2. Buat array count (frekuensi)
        // Ukuran array count adalah range. Indeks 0 mewakili nilai 'min'.
        int[] count = new int[range];

        // 3. Hitung frekuensi setiap elemen dan simpan di array count
        for (int x : array) {
            count[x - min]++;
        }

        // 4. Ubah array count menjadi array posisi/kumulatif (untuk Descending)
        for (int i = range - 2; i >= 0; i--) {
            count[i] += count[i + 1];
        }

        // 5. Bangun array hasil (output)
        int[] output = new int[array.length];

        // Iterasi array input dari KIRI ke KANAN
        for (int i = 0; i < array.length; i++) {
            // Posisi di output array (untuk Descending)
            // count[array[i] - min] - 1 adalah indeks tempat nilai harus diletakkan.
            output[count[array[i] - min] - 1] = array[i];

            // Kurangi count untuk nilai tersebut
            count[array[i] - min]--;
        }

        // 6. Salin elemen terurut dari output kembali ke array asli
        System.arraycopy(output, 0, array, 0, array.length);
    }

    // Metode main untuk menguji program
    public static void main(String[] args) {
        // Data input (minimal 8 elemen). Counting Sort paling efisien untuk data dengan range kecil.
        // a1=5, a2=2, a3=9, a4=5, a5=2, a6=3, a7=5, a8=7
        int[] data = {5, 2, 9, 5, 2, 3, 5, 7};

        System.out.print("Data Awal: ");
        printArray(data);

        // Panggil Counting Sort
        countingSortDescending(data);

        System.out.print("Hasil Counting Sort (Terbesar ke Terkecil): ");
        printArray(data);
    }

    // Metode bantu untuk mencetak array
    public static void printArray(int[] array) {
        System.out.print("[");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}