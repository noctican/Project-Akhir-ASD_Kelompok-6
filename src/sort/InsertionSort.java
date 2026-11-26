package sort;

import interfaces.SortingAlgorithm;

public class InsertionSort implements SortingAlgorithm {

    private static final int BATAS_LOG = 16;

    @Override
    public void sort(int[] data) {
        boolean tampilkanLangkah = data.length <= BATAS_LOG;

        System.out.println("\nProses Insertion Sort:");
        if (tampilkanLangkah) {
            System.out.println("Data awal: " + tampil(data));
        } else {
            System.out.println("(Data lebih dari " + BATAS_LOG + ", langkah detail tidak ditampilkan)");
        }

        for (int i = 1; i < data.length; i++) {
            int key = data[i];
            int j = i - 1;

            while (j >= 0 && data[j] > key) {
                data[j + 1] = data[j];
                j--;
            }
            data[j + 1] = key;

            if (tampilkanLangkah) {
                System.out.println("Langkah " + i + ": sisipkan " + key + " dari indeks " + i + " ke indeks " + (j + 1));
                System.out.println("  Hasil penyisipan: " + tampil(data));
            }
        }

        if (tampilkanLangkah) {
            System.out.println("Hasil akhir: " + tampil(data));
        }
    }

    private String tampil(int[] data) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < data.length; i++) {
            sb.append(data[i]);
            if (i < data.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
