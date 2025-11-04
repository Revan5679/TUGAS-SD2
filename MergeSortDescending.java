public class MergeSortDescending {

    // Metode utama untuk menjalankan Merge Sort
    public static void mergeSort(int[] array) {
        if (array == null || array.length < 2) {
            return; // Basis kasus: array kosong atau hanya satu elemen sudah terurut
        }
        mergeSort(array, new int[array.length], 0, array.length - 1);
    }

    // Metode rekursif Merge Sort
    private static void mergeSort(int[] array, int[] temp, int low, int high) {
        if (low < high) {
            int middle = low + (high - low) / 2; // Menemukan titik tengah

            // Rekursif mengurutkan bagian kiri dan kanan
            mergeSort(array, temp, low, middle); // Bagian kiri
            mergeSort(array, temp, middle + 1, high); // Bagian kanan

            // Menggabungkan (merge) kedua bagian yang sudah terurut
            merge(array, temp, low, middle, high);
        }
    }

    // Metode untuk menggabungkan dua sub-array yang sudah terurut
    private static void merge(int[] array, int[] temp, int low, int middle, int high) {
        // Menyalin elemen ke array sementara (temp)
        for (int i = low; i <= high; i++) {
            temp[i] = array[i];
        }

        int i = low;       
        int j = middle + 1; 
        int k = low;       

        // Membandingkan dan menggabungkan (dari terbesar ke terkecil)
        while (i <= middle && j <= high) {
            // Urutan Descending: Jika elemen kiri lebih BESAR atau SAMA DENGAN elemen kanan, masukkan elemen kiri
            if (temp[i] >= temp[j]) {
                array[k] = temp[i];
                i++;
            } else { // Jika elemen kanan lebih besar, masukkan elemen kanan
                array[k] = temp[j];
                j++;
            }
            k++;
        }

        // Menyalin sisa elemen dari sub-array kiri (jika ada)
        while (i <= middle) {
            array[k] = temp[i];
            k++;
            i++;
        }
        // Catatan: Tidak perlu menyalin sisa elemen dari sub-array kanan,
        // karena elemen tersebut sudah berada di posisi yang benar dalam array.
    }

    // Metode main untuk menguji program
    public static void main(String[] args) {
        // Data input (minimal 8 elemen)
        // a1=20, a2=5, a3=18, a4=1, a5=100, a6=3, a7=90, a8=15
        int[] data = {20, 5, 18, 1, 100, 3, 90, 15};

        System.out.print("Data Awal: ");
        printArray(data);

        // Panggil Merge Sort
        mergeSort(data);

        System.out.print("Hasil Merge Sort (Terbesar ke Terkecil): ");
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