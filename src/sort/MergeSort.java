package sort;

import interfaces.SortingAlgorithm;

public class MergeSort implements SortingAlgorithm {

    private static final int BATAS_LOG = 16;

    private boolean tampilkanLangkah;
    private int step;

    @Override
    public void sort(int[] data) {
        tampilkanLangkah = data.length <= BATAS_LOG;
        step = 1;

        System.out.println("\nProses Merge Sort:");
        if (!tampilkanLangkah) {
            System.out.println("(Data lebih dari " + BATAS_LOG + ", langkah detail tidak ditampilkan)");
        } else {
            System.out.println("Data awal: " + format(data, 0, data.length - 1));

            System.out.println("\n=== FASE 1: PEMECAHAN (DIVIDE) ===");
            System.out.println("Array dibagi dua terus sampai tiap bagian tinggal 1 elemen.");
            tampilkanPemecahan(data, 0, data.length - 1, 0);

            System.out.println("\n=== FASE 2: PENGGABUNGAN (MERGE) ===");
            System.out.println("Bagian kecil digabung sambil diurutkan, sampai jadi satu array.\n");
        }

        mergeSort(data, 0, data.length - 1);

        if (tampilkanLangkah) {
            System.out.println("Hasil akhir: " + format(data, 0, data.length - 1));
        }
    }

    private void tampilkanPemecahan(int[] data, int left, int right, int depth) {
        String indent = "  ".repeat(depth);
        String info = "(indeks " + left + ".." + right + ")";

        if (left == right) {
            System.out.println(indent + format(data, left, right) + " " + info + " -> 1 elemen, berhenti");
            return;
        }

        int mid = left + (right - left) / 2;
        System.out.println(indent + format(data, left, right) + " " + info
                + " -> bagi jadi " + left + ".." + mid + " dan " + (mid + 1) + ".." + right);

        tampilkanPemecahan(data, left, mid, depth + 1);
        tampilkanPemecahan(data, mid + 1, right, depth + 1);
    }

    private void mergeSort(int[] data, int left, int right) {
        if (left >= right) {
            return;
        }

        int mid = left + (right - left) / 2;

        mergeSort(data, left, mid);
        mergeSort(data, mid + 1, right);
        merge(data, left, mid, right);
    }

    private void merge(int[] data, int left, int mid, int right) {
        int sizeL = mid - left + 1;
        int sizeR = right - mid;

        int[] leftArr = new int[sizeL];
        int[] rightArr = new int[sizeR];

        for (int i = 0; i < sizeL; i++) {
            leftArr[i] = data[left + i];
        }
        for (int j = 0; j < sizeR; j++) {
            rightArr[j] = data[mid + 1 + j];
        }

        int i = 0;
        int j = 0;
        int k = left;

        while (i < sizeL && j < sizeR) {
            if (leftArr[i] <= rightArr[j]) {
                data[k] = leftArr[i];
                i++;
            } else {
                data[k] = rightArr[j];
                j++;
            }
            k++;
        }

        while (i < sizeL) {
            data[k] = leftArr[i];
            i++;
            k++;
        }
        while (j < sizeR) {
            data[k] = rightArr[j];
            j++;
            k++;
        }

        if (tampilkanLangkah) {
            System.out.println("Langkah " + step + ":");
            System.out.println("  Kiri  (indeks " + left + ".." + mid + ")    : " + format(leftArr, 0, sizeL - 1));
            System.out.println("  Kanan (indeks " + (mid + 1) + ".." + right + ")    : " + format(rightArr, 0, sizeR - 1));
            System.out.println("  Hasil gabungan          : " + format(data, left, right));
            System.out.println();
        }
        step++;
    }

    private String format(int[] arr, int from, int to) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = from; i <= to; i++) {
            sb.append(arr[i]);
            if (i < to) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}