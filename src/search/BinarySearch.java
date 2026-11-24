package search;

import interfaces.SearchingAlgorithm;

public class BinarySearch implements SearchingAlgorithm {

    @Override
    public int search(int[] data, int target) {
        int left = 0;
        int right = data.length - 1;
        int step = 1;

        System.out.println("\nProses Binary Search:");
        System.out.println("Target: " + target);

        while (left <= right) {
            int mid = left + (right - left) / 2;

            System.out.println("Langkah " + step + ": left=" + left + ", right=" + right + ", mid=" + mid + ", data[mid]=" + data[mid]);

            if (data[mid] == target) {
                System.out.println("Data ditemukan pada indeks " + mid + ".");
                return mid;
            }
            if (data[mid] < target) {
                System.out.println("data[mid] < target, geser left ke " + (mid + 1));
                left = mid + 1;
            } else {
                System.out.println("data[mid] > target, geser right ke " + (mid - 1));
                right = mid - 1;
            }

            step++;
        }

        System.out.println("Data tidak ditemukan.");
        return -1;
    }
}
