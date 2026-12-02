package search;

import interfaces.SearchingAlgorithm;

public class InterpolationSearch implements SearchingAlgorithm {

    @Override
    public int search(int[] data, int target) {
        int low = 0;
        int high = data.length - 1;
        int step = 1;

        System.out.println("\nProses Interpolation Search:");
        System.out.println("Target: " + target);

        while (low <= high && target >= data[low] && target <= data[high]) {
            int pos;
            if (data[low] == data[high]) {
                pos = low;
            } else {
                pos = low + (int) (((long) target - data[low]) * (high - low) / ((long) data[high] - data[low]));
            }

            System.out.println("Langkah " + step + ": low=" + low + ", high=" + high + ", pos=" + pos + ", data[pos]=" + data[pos]);

            if (data[pos] == target) {
                System.out.println("Data ditemukan pada indeks " + pos + ".");
                return pos;
            }
            if (data[pos] < target) {
                System.out.println("data[pos] < target, geser low ke " + (pos + 1));
                low = pos + 1;
            } else {
                System.out.println("data[pos] > target, geser high ke " + (pos - 1));
                high = pos - 1;
            }

            step++;
        }

        if (low <= high) {
            System.out.println("Target berada di luar rentang [" + data[low] + ", " + data[high] + "] (low=" + low + ", high=" + high + ").");
        }
        System.out.println("Data tidak ditemukan.");
        return -1;
    }
}
