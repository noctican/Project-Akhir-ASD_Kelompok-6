import interfaces.SearchingAlgorithm;
import interfaces.SortingAlgorithm;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;
import search.BinarySearch;
import search.InterpolationSearch;
import sort.InsertionSort;
import sort.MergeSort;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] data = inputData(scanner);

        if (data.length == 0) {
            System.out.println("Data kosong. Program selesai.");
            scanner.close();
            return;
        }

        System.out.println("\nData awal:");
        printArray(data);

        boolean sorted = false;
        boolean running = true;

        while (running) {
            System.out.println("\n## Menu Utama ##");
            System.out.println("1. Sorting");
            System.out.println("2. Searching");
            System.out.println("3. Tampilkan data");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    sorted = sortingMenu(scanner, data);
                    System.out.println("\nData setelah sorting:");
                    printArray(data);
                    break;
                case "2":
                    searchingMenu(scanner, data, sorted);
                    break;
                case "3":
                    System.out.println("\nData saat ini:");
                    printArray(data);
                    System.out.println("Status sorting: " + (sorted ? "sudah terurut" : "belum terurut"));
                    break;
                case "4":
                    running = false;
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }

        scanner.close();
    }

    private static int[] inputData(Scanner scanner) {
        while (true) {
            System.out.println("## Pilih Mode Input Data ##");
            System.out.println("1. Random Input");
            System.out.println("2. User Input");
            System.out.print("Pilih mode: ");

            String mode = scanner.nextLine().trim();
            if ("1".equals(mode)) {
                return randomInput(scanner);
            }
            if ("2".equals(mode)) {
                return userInput(scanner);
            }
            System.out.println("Pilihan tidak valid.\n");
        }
    }

    private static int[] randomInput(Scanner scanner) {
        while (true) {
            System.out.print("Masukkan jumlah angka yang akan di-random: ");
            String input = scanner.nextLine().trim();
            try {
                int count = Integer.parseInt(input);
                if (count <= 0) {
                    System.out.println("Jumlah harus lebih dari 0.");
                    continue;
                }

                int[] data = new int[count];
                Random random = new Random();
                for (int i = 0; i < count; i++) {
                    data[i] = random.nextInt(100);
                }
                return data;
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka.");
            }
        }
    }

    private static int[] userInput(Scanner scanner) {
        System.out.println("Masukkan angka satu per baris. Ketik 'selesai' untuk berhenti.");

        int[] temp = new int[10];
        int size = 0;

        while (true) {
            System.out.print("Data ke-" + (size + 1) + ": ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("selesai")) {
                break;
            }

            try {
                int value = Integer.parseInt(input);
                if (size == temp.length) {
                    temp = growArray(temp);
                }
                temp[size] = value;
                size++;
            } catch (NumberFormatException e) {
                System.out.println("Input tidak valid. Masukkan angka atau ketik 'selesai'.");
            }
        }

        int[] data = new int[size];
        for (int i = 0; i < size; i++) {
            data[i] = temp[i];
        }
        return data;
    }

    private static int[] growArray(int[] oldArray) {
        int[] newArray = new int[oldArray.length * 2];
        for (int i = 0; i < oldArray.length; i++) {
            newArray[i] = oldArray[i];
        }
        return newArray;
    }

    private static boolean sortingMenu(Scanner scanner, int[] data) {
        System.out.println("\n## Pilih Algoritma Sorting ##");
        System.out.println("1. Merge Sort");
        System.out.println("2. Insertion Sort");
        System.out.println("3. Urutkan dengan Arrays.sort (sementara untuk pengujian)");
        System.out.print("Pilih sorting: ");

        String choice = scanner.nextLine().trim();

        SortingAlgorithm sorter;
        switch (choice) {
            case "1":
                sorter = new MergeSort();
                sorter.sort(data);
                System.out.println("Data berhasil diurutkan menggunakan Merge Sort.");
                return true;
            case "2":
                sorter = new InsertionSort();
                sorter.sort(data);
                System.out.println("Data berhasil diurutkan menggunakan Insertion Sort.");
                return true;
            case "3":
                Arrays.sort(data);
                System.out.println("Data berhasil diurutkan menggunakan Arrays.sort.");
                return true;
            default:
                System.out.println("Pilihan tidak valid.");
                return false;
        }
    }

    private static void searchingMenu(Scanner scanner, int[] data, boolean sorted) {
        System.out.println("\n## Pilih Algoritma Searching ##");
        System.out.println("1. Binary Search");
        System.out.println("2. Interpolation Search");
        System.out.print("Pilih searching: ");

        String choice = scanner.nextLine().trim();
        SearchingAlgorithm searcher = null;

        switch (choice) {
            case "1":
                if (!sorted) {
                    System.out.println("Binary Search membutuhkan data yang sudah terurut.");
                    System.out.println("Silakan lakukan sorting terlebih dahulu.");
                    return;
                }
                searcher = new BinarySearch();
                break;
            case "2":
                if (!sorted) {
                    System.out.println("Interpolation Search membutuhkan data yang sudah terurut.");
                    System.out.println("Silakan lakukan sorting terlebih dahulu.");
                    return;
                }
                searcher = new InterpolationSearch();
                break;
            default:
                System.out.println("Pilihan tidak valid.");
                return;
        }

        System.out.print("Masukkan data yang dicari: ");
        String targetInput = scanner.nextLine().trim();
        int target;
        try {
            target = Integer.parseInt(targetInput);
        } catch (NumberFormatException e) {
            System.out.println("Input target harus berupa angka.");
            return;
        }

        int index = searcher.search(data, target);
        if (index == -1) {
            System.out.println("\nHasil akhir: data " + target + " tidak ditemukan.");
        } else {
            System.out.println("\nHasil akhir: data " + target + " ditemukan pada indeks " + index + ".");
        }
    }

    private static void printArray(int[] data) {
        if (data.length == 0) {
            System.out.println("[]");
            return;
        }

        System.out.print("[");
        for (int i = 0; i < data.length; i++) {
            System.out.print(data[i]);
            if (i < data.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}
