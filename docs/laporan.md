# Laporan Project Akhir Algoritma dan Struktur Data

## Cover

Mata Kuliah: Algoritma dan Struktur Data

Kelas: TIF-F

Dosen: Naser Jawas, S.T., M.Kom., Ph.D

Kelompok: 6

### Anggota

| No | Nama | NIM |
| --- | --- | --- |
| 1 | Hudzaifah | 255150200111022 |
| 2 | Candra Andika Putra | 255150200111035 |
| 3 | Muhammad Hafizh Raihan | 255150200111036 |
| 4 | Naufal Fadhil Arkani | 255150200111037 |

## 1. Pendahuluan

Project ini membuat program Java yang mengimplementasikan algoritma sorting dan searching sesuai dengan ketentuan yang ada pada soal project akhir Algoritma dan Struktur Data. Program menerima data dari pengguna, mengurutkannya dengan algoritma sorting pilihan, lalu dapat melakukan pencarian data tertentu melalui algoritma searching.

Kelompok kami beranggotakan 4 orang, sehingga pembagian algoritma terdiri dari 2 algoritma sorting dan 2 algoritma searching. Laporan ini membahas keseluruhan implementasi program, mulai dari program utama, interface kontrak algoritma, sampai masing-masing algoritma sorting dan searching yang digunakan.

## 2. Struktur Folder

```text
.
├── docs
│   ├── Project_ASD.pdf
│   └── laporan.md
├── README.md
└── src
    ├── Main.java
    ├── interfaces
    │   ├── SearchingAlgorithm.java
    │   └── SortingAlgorithm.java
    ├── search
    │   ├── BinarySearch.java
    │   └── InterpolationSearch.java
    └── sort
        ├── InsertionSort.java
        └── MergeSort.java
```

Pembagian folder mengikuti tanggung jawab masing-masing anggota. Setiap class sorting diletakkan di `src/sort` dan setiap class searching di `src/search`, sehingga tidak ada file yang sama-sama perlu diubah saat digabung.

## 3. Desain Program

### 3.1 Interface sebagai kontrak algoritma

Setiap algoritma sorting dan searching dibuat sebagai class yang mengimplementasikan interface. Dua interface tersedia di folder `src/interfaces`:

```java
package interfaces;

public interface SortingAlgorithm {
    void sort(int[] data);
}
```

```java
package interfaces;

public interface SearchingAlgorithm {
    int search(int[] data, int target);
}
```

`SortingAlgorithm` mengubah array data di tempat, sehingga method-nya tidak mengembalikan nilai. `SearchingAlgorithm` mengembalikan indeks posisi target, atau `-1` jika target tidak ada di dalam array.

Penggunaan interface membuat program utama tidak perlu tahu detail implementasi tiap algoritma. Menu searching menyimpan objek sebagai tipe `SearchingAlgorithm`, lalu memanggil `search(data, target)` tanpa peduli algoritma apa yang dipakai.

### 3.2 Struktur class algoritma

Setiap algoritma dibuat sebagai class tersendiri di folder yang sesuai, yaitu `src/sort` untuk algoritma sorting dan `src/search` untuk algoritma searching. Class searching berada di package `search` dan mengimplementasikan `SearchingAlgorithm`, dengan satu method `search` yang menerima array data beserta target pencarian dan mengembalikan indeks target. Class sorting berada di package `sort` dan mengimplementasikan `SortingAlgorithm`, dengan satu method `sort` yang mengubah array data di tempat tanpa mengembalikan nilai.

Pemisahan ini membuat tiap algoritma dapat diuji secara terpisah, lalu digabungkan ke program utama melalui menu yang sama.

### 3.3 Alur program

Program dijalankan melalui `src/Main.java` dengan alur berikut:

1. Pengguna memilih mode input data, yaitu Random Input atau User Input.
2. Data yang sudah terkumpul ditampilkan ke layar.
3. Menu utama menampilkan pilihan Sorting, Searching, Tampilkan data, dan Keluar.
4. Jika pengguna memilih Sorting, algoritma dipilih dari submenu, lalu data langsung diubah di dalam array yang sama.
5. Jika pengguna memilih Searching, algoritma dipilih dari submenu, lalu pengguna diminta memasukkan target yang dicari.
6. Menu utama berulang sampai pengguna memilih Keluar.

Program menyimpan status apakah data sudah terurut dalam variabel `boolean sorted`. Binary Search dan Interpolation Search menolak dijalankan jika status ini masih false, karena kedua algoritma tersebut hanya bekerja pada data terurut.

Setiap algoritma didaftarkan pada submenu yang sesuai di `src/Main.java`. Untuk sorting, objek algoritma disimpan pada variabel bertipe `SortingAlgorithm`, lalu method `sort(data)` dipanggil. Untuk searching, variabel `searcher` bertipe `SearchingAlgorithm`, lalu method `search(data, target)` dipanggil. Karena kedua variabel bertipe interface, penambahan algoritma cukup dilakukan pada blok `switch` tanpa mengubah bagian program lain.

### 3.4 Mode input data

Random Input meminta jumlah data, lalu mengisinya dengan angka acak pada rentang 0 sampai 99. User Input meminta angka satu per satu sampai pengguna mengetik `selesai`. Karena jumlah data tidak diketahui di awal, User Input memakai array sementara berukuran 10 yang ukurannya digandakan setiap kali penuh, lalu dipindahkan ke array final dengan ukuran pas pada akhir input.

Penvalidan input dilakukan dengan `Integer.parseInt` di dalam blok `try-catch`. Jumlah acak harus lebih besar dari nol, sedangkan nilai yang diinput user boleh negatif.

## 4. Implementasi sorting dan searching

### 4.1 Binary Search

Binary Search berada di `src/search/BinarySearch.java` dan mengimplementasikan `SearchingAlgorithm`. Algoritma bekerja dengan menyimpan batas kiri dan kanan dari rentang pencarian, lalu menghitung indeks tengah dengan:

```java
int mid = left + (right - left) / 2;
```

Perhitungan ini menghindari overflow integer untuk array berukuran besar, karena selisih `right - left` selalu lebih kecil dari `right`.

Setiap perbandingan menghasilkan satu dari tiga kemungkinan. Jika `data[mid]` sama dengan target, indeks tengah langsung dikembalikan. Jika `data[mid]` lebih kecil dari target, batas kiri digeser ke `mid + 1`. Selain itu, batas kanan digeser ke `mid - 1`. Perulangan berhenti saat batas kiri melewati batas kanan, dan method mengembalikan `-1`.

Implementasi lengkapnya:

```java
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
```

Program menampilkan langkah demi langkah pencarian, bukan hanya hasil akhir. Pada setiap iterasi, program mencetak posisi batas kiri, batas kanan, indeks tengah, dan nilai yang tersimpan di indeks tengah, lalu mencetak arah pergeseran berikutnya. Contoh keluaran untuk data `[10, 20, 30, 40, 50, 60, 70]` dengan target `50`:

```text
Proses Binary Search:
Target: 50
Langkah 1: left=0, right=6, mid=3, data[mid]=40
data[mid] < target, geser left ke 4
Langkah 2: left=4, right=6, mid=5, data[mid]=60
data[mid] > target, geser right ke 4
Langkah 3: left=4, right=4, mid=4, data[mid]=50
Data ditemukan pada indeks 4.
```

Penampilan ini dipakai saat pengujian untuk memeriksa apakah langkah yang diambil algoritma sesuai dengan yang diharapkan, sekaligus menjadi bahan lampiran pada laporan pengujian.

Dari sisi kompleksitas, Binary Search memerlukan O(log n) waktu pada kasus terburuk. Jumlah perbandingan berkurang drastis setiap kali jumlah elemen data bertambah dua kali lipat. Algoritma ini jauh lebih cepat dibanding pencarian linear yang memerlukan O(n), tetapi hanya dapat bekerja pada data yang sudah terurut.

### 4.2 Insertion Sort

Class `InsertionSort` mengimplementasikan `SortingAlgorithm` dan dapat dijalankan melalui opsi **2. Insertion Sort** pada submenu sorting. Method `sort(int[] data)` mengurutkan data secara menaik langsung pada array yang sama.

Perulangan dimulai dari indeks 1 karena satu elemen pertama sudah terurut. Pada setiap iterasi, nilai yang akan disisipkan disimpan di `key`, lalu elemen di sebelah kiri yang lebih besar dari `key` digeser satu posisi ke kanan. Setelah pergeseran selesai, `key` ditempatkan pada indeks `j + 1`. Kondisi `data[j] > key` mempertahankan urutan relatif elemen yang nilainya sama.

Implementasi lengkapnya sebagai berikut.

```java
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
```

Untuk data berisi paling banyak 16 elemen, program menampilkan data awal, indeks asal dan tujuan tiap penyisipan, serta hasil akhir. Method `tampil(int[] data)` membentuk teks array dengan `StringBuilder` dan perulangan `for`. Jika jumlah elemen melebihi 16, pengurutan tetap berjalan dan hasilnya ditampilkan oleh program utama.

Contoh keluaran Insertion Sort untuk data `[5, -2, 5, 0, -8]` ditunjukkan di bawah ini.

```text
Proses Insertion Sort:
Data awal: [5, -2, 5, 0, -8]
Langkah 1: sisipkan -2 dari indeks 1 ke indeks 0
  Hasil penyisipan: [-2, 5, 5, 0, -8]
Langkah 2: sisipkan 5 dari indeks 2 ke indeks 2
  Hasil penyisipan: [-2, 5, 5, 0, -8]
Langkah 3: sisipkan 0 dari indeks 3 ke indeks 1
  Hasil penyisipan: [-2, 0, 5, 5, -8]
Langkah 4: sisipkan -8 dari indeks 4 ke indeks 0
  Hasil penyisipan: [-8, -2, 0, 5, 5]
Hasil akhir: [-8, -2, 0, 5, 5]
```

Proses pengurutan memerlukan waktu O(n) jika data sudah terurut dan O(n²) pada kasus terburuk, misalnya saat data terurut menurun. Proses pengurutan menggunakan ruang bantu O(1).

### 4.3 Interpolation Search

Interpolation Search berada di `src/search/InterpolationSearch.java` dan mengimplementasikan `SearchingAlgorithm`. Algoritma ini dapat dijalankan melalui opsi **2. Interpolation Search** pada submenu searching setelah data diurutkan. Berbeda dengan Binary Search yang selalu memeriksa indeks tengah, Interpolation Search memperkirakan posisi target secara proporsional berdasarkan perbandingan nilai `target` terhadap nilai pada batas bawah `data[low]` dan batas atas `data[high]`:

```java
pos = low + (int) (((long) target - data[low]) * (high - low) / ((long) data[high] - data[low]));
```

Selisih nilai dikonversi ke tipe `long` terlebih dahulu sebelum dikalikan agar terhindar dari overflow integer saat rentang nilai elemen sangat besar atau memuat bilangan negatif. Selain itu, terdapat dua penjagaan penting pada perulangan pencarian:

1. Perulangan hanya berjalan selama `low <= high && target >= data[low] && target <= data[high]` agar hasil interpolasi `pos` selalu berada di dalam rentang indeks `[low, high]`.
2. Jika `data[low] == data[high]`, posisi `pos` langsung ditetapkan ke `low` untuk mencegah pembagian dengan nol ketika seluruh elemen pada rentang pencarian bernilai sama.

Pada setiap langkah, jika `data[pos]` sama dengan `target`, indeks `pos` langsung dikembalikan. Jika `data[pos]` lebih kecil dari `target`, batas bawah `low` digeser ke `pos + 1`. Sebaliknya, jika `data[pos]` lebih besar dari `target`, batas atas `high` digeser ke `pos - 1`. Jika target berada di luar rentang nilai atau batas bawah melewati batas atas, method mengembalikan `-1`.

Implementasi lengkapnya sebagai berikut.

```java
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
```

Pada setiap iterasi, program mencetak nilai `low`, `high`, `pos`, serta `data[pos]` beserta arah pergeseran batas pencarian. Contoh keluaran Interpolation Search untuk data terurut `[2, 5, 8, 12, 16, 23, 38, 56, 72, 91]` dengan target `23`:

```text
Proses Interpolation Search:
Target: 23
Langkah 1: low=0, high=9, pos=2, data[pos]=8
data[pos] < target, geser low ke 3
Langkah 2: low=3, high=9, pos=3, data[pos]=12
data[pos] < target, geser low ke 4
Langkah 3: low=4, high=9, pos=4, data[pos]=16
data[pos] < target, geser low ke 5
Langkah 4: low=5, high=9, pos=5, data[pos]=23
Data ditemukan pada indeks 5.
```

Dari sisi kompleksitas waktu, Interpolation Search memerlukan O(log(log n)) pada kasus rata-rata ketika nilai data tersebar secara seragam, dan O(1) pada kasus terbaik saat posisi estimasi pertama langsung tepat pada target. Pada kasus terburuk ketika sebaran nilai data sangat timpang, kompleksitas waktunya menjadi O(n). Algoritma ini menggunakan ruang bantu O(1) dan membutuhkan data yang sudah terurut secara menaik.

### 4.4 Merge Sort

Class `MergeSort` berada di `src/sort/MergeSort.java` dan mengimplementasikan `SortingAlgorithm`. Algoritma ini dapat dijalankan melalui opsi **1. Merge Sort** pada submenu sorting. Method `sort(int[] data)` mengurutkan data secara menaik langsung pada array yang sama.

Merge Sort bekerja dengan prinsip *divide and conquer* yang terdiri atas tiga tahap. Tahap pertama adalah *divide*, yaitu membagi array menjadi dua bagian pada indeks tengah yang dihitung dengan:

```java
int mid = left + (right - left) / 2;
```

Tahap kedua adalah *conquer*, yaitu mengurutkan kedua bagian secara rekursif sampai setiap bagian hanya berisi satu elemen. Array dengan satu elemen sudah pasti terurut, sehingga kondisi `left >= right` menjadi kondisi berhenti rekursi. Tahap ketiga adalah *merge*, yaitu menggabungkan dua bagian yang telah terurut menjadi satu bagian terurut.

Inti algoritma terdapat pada method `merge`. Method ini menyalin bagian kiri dan bagian kanan ke dua array bantu, yaitu `leftArr` dan `rightArr`. Dua penunjuk, `i` untuk `leftArr` dan `j` untuk `rightArr`, membandingkan elemen terdepan dari masing-masing array. Elemen yang lebih kecil ditulis kembali ke array asli pada posisi `k`, lalu penunjuk array tersebut digeser. Proses berulang sampai salah satu array habis, kemudian sisa elemen pada array lainnya disalin ke array asli. Karena kedua bagian sudah terurut, penggabungan hanya memerlukan satu kali penelusuran sehingga berjalan dalam waktu O(n).

Kondisi `leftArr[i] <= rightArr[j]` menggunakan operator `<=` agar elemen bernilai sama tetap mempertahankan urutan semula. Dengan demikian, Merge Sort bersifat stabil.

Implementasi lengkapnya sebagai berikut.

```java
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
        // Base case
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

        // Array bantu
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

        // Ambil terkecil
        while (i < sizeL && j < sizeR) {
            // Stabil
            if (leftArr[i] <= rightArr[j]) {
                data[k] = leftArr[i];
                i++;
            } else {
                data[k] = rightArr[j];
                j++;
            }
            k++;
        }

        // Salin sisa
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
```

Program menampilkan proses pengurutan dalam dua fase. Pada fase pemecahan, program mencetak pohon pembagian array dengan indentasi yang menunjukkan kedalaman rekursi, lengkap dengan rentang indeks tiap bagian. Pada fase penggabungan, setiap langkah mencetak isi bagian kiri, isi bagian kanan, dan hasil gabungannya. Hasil akhir dicetak satu kali setelah seluruh penggabungan selesai. Method `format(int[] arr, int from, int to)` membentuk teks sebagian array dengan `StringBuilder`. Jika jumlah elemen melebihi 16, pengurutan tetap berjalan dan hasilnya ditampilkan oleh program utama.

Contoh keluaran Merge Sort untuk data `[5, -2, 5, 0, -8]` ditunjukkan di bawah ini.

```text
Proses Merge Sort:
Data awal: [5, -2, 5, 0, -8]

=== FASE 1: PEMECAHAN (DIVIDE) ===
Array dibagi dua terus sampai tiap bagian tinggal 1 elemen.
[5, -2, 5, 0, -8] (indeks 0..4) -> bagi jadi 0..2 dan 3..4
  [5, -2, 5] (indeks 0..2) -> bagi jadi 0..1 dan 2..2
    [5, -2] (indeks 0..1) -> bagi jadi 0..0 dan 1..1
      [5] (indeks 0..0) -> 1 elemen, berhenti
      [-2] (indeks 1..1) -> 1 elemen, berhenti
    [5] (indeks 2..2) -> 1 elemen, berhenti
  [0, -8] (indeks 3..4) -> bagi jadi 3..3 dan 4..4
    [0] (indeks 3..3) -> 1 elemen, berhenti
    [-8] (indeks 4..4) -> 1 elemen, berhenti

=== FASE 2: PENGGABUNGAN (MERGE) ===
Bagian kecil digabung sambil diurutkan, sampai jadi satu array.

Langkah 1:
  Kiri  (indeks 0..0)    : [5]
  Kanan (indeks 1..1)    : [-2]
  Hasil gabungan          : [-2, 5]

Langkah 2:
  Kiri  (indeks 0..1)    : [-2, 5]
  Kanan (indeks 2..2)    : [5]
  Hasil gabungan          : [-2, 5, 5]

Langkah 3:
  Kiri  (indeks 3..3)    : [0]
  Kanan (indeks 4..4)    : [-8]
  Hasil gabungan          : [-8, 0]

Langkah 4:
  Kiri  (indeks 0..2)    : [-2, 5, 5]
  Kanan (indeks 3..4)    : [-8, 0]
  Hasil gabungan          : [-8, -2, 0, 5, 5]

Hasil akhir: [-8, -2, 0, 5, 5]
```

Pada contoh di atas, Langkah 3 menggabungkan `[0]` dan `[-8]` terlebih dahulu karena keduanya berasal dari pembagian yang sama, yaitu indeks 3 sampai 4. Hasil gabungan tersebut baru digabungkan dengan `[-2, 5, 5]` pada Langkah 4. Urutan ini menunjukkan bahwa Merge Sort hanya menggabungkan dua bagian yang masing-masing sudah terurut.

Dari sisi kompleksitas, Merge Sort memerlukan waktu O(n log n) pada kasus terbaik, rata-rata, maupun terburuk. Array dibagi dua secara berulang sehingga terbentuk sekitar log n tingkat, dan pada setiap tingkat seluruh n elemen diproses satu kali saat penggabungan. Algoritma ini membutuhkan ruang bantu O(n) untuk array `leftArr` dan `rightArr`, serta bersifat stabil. Karena kinerjanya tidak bergantung pada susunan data awal, Merge Sort sesuai untuk data berjumlah besar.

## 5. Pengujian

Pengujian dilakukan secara manual dengan menjalankan program dan memberi input lewat terminal. Tabel di bawah ini merangkum skenario pengujian beserta hasilnya.

| No | Skenario | Input | Hasil yang Diharapkan | Hasil Aktual |
| --- | --- | --- | --- | --- |
| 1 | Random Input dengan jumlah valid | 1, lalu 10 | 10 data acak terbentuk | Sesuai |
| 2 | Random Input dengan jumlah nol | 1, lalu 0 | Pesan jumlah harus lebih dari 0, program meminta ulang | Sesuai |
| 3 | Random Input dengan input non angka | 1, lalu `abc` | Pesan input harus berupa angka, program meminta ulang | Sesuai |
| 4 | User Input normal | 2, lalu 10 20 30 40 50, lalu `selesai` | 5 data tersimpan dan ditampilkan | Sesuai |
| 5 | User Input dengan input tidak valid | 2, lalu `10`, `abc`, `20`, `selesai` | Input `abc` ditolak, 2 data valid tersimpan | Sesuai |
| 6 | User Input kosong | 2, lalu langsung `selesai` | Program berhenti dengan pesan data kosong | Sesuai |
| 7 | Sorting data | 1, lalu 3 | Data terurut, status sorting berubah menjadi sudah terurut | Sesuai |
| 8 | Binary Search data ditemukan | 2, lalu data terurut, lalu 1 dan target 50 | Target ditemukan pada indeks 4 | Sesuai |
| 9 | Binary Search data tidak ditemukan | 2, lalu data terurut, lalu 1 dan target 99 | Program menampilkan seluruh langkah lalu menyatakan data tidak ditemukan | Sesuai |
| 10 | Binary Search tanpa sorting | 2, lalu data acak, lalu 1 | Program menolak dan meminta sorting lebih dulu | Sesuai |
| 11 | Pilihan menu tidak valid | 9 | Pesan pilihan tidak valid, menu ditampilkan ulang | Sesuai |
| 12 | Keluar dari program | 4 | Program berhenti | Sesuai |
| 13 | Insertion Sort dengan angka negatif dan duplikat | 2, lalu 5 -2 5 0 -8, lalu `selesai`, lalu 1 dan 2 | Data terurut menjadi -8, -2, 0, 5, 5 dan empat langkah penyisipan ditampilkan | Sesuai |
| 14 | Insertion Sort dengan satu elemen | 2, lalu 42, lalu `selesai`, lalu 1 dan 2 | Data tetap 42 dan hasil akhir ditampilkan tanpa langkah penyisipan | Sesuai |
| 15 | Insertion Sort dengan 17 elemen | 2, lalu angka 16 sampai 0, lalu `selesai`, lalu 1 dan 2 | Data terurut dari 0 sampai 16 tanpa detail langkah penyisipan | Sesuai |
| 16 | Interpolation Search data ditemukan | 2, lalu 2 5 8 12 16 23 38 56 72 91, lalu `selesai`, lalu 1 dan 2, lalu 2 dan 2 dan target 23 | Target ditemukan pada indeks 5 dalam empat langkah | Sesuai |
| 17 | Interpolation Search data tidak ditemukan | 2, lalu 2 5 8 12 16 23 38 56 72 91, lalu `selesai`, lalu 1 dan 2, lalu 2 dan 2 dan target 35 | Program menampilkan langkah pencarian lalu menyatakan target di luar rentang dan tidak ditemukan | Sesuai |
| 18 | Interpolation Search dengan elemen identik | 2, lalu 5 5 5 5, lalu `selesai`, lalu 1 dan 2, lalu 2 dan 2 dan target 5 | Target ditemukan pada indeks 0 pada langkah pertama tanpa pembagian nol | Sesuai |
| 19 | Interpolation Search tanpa sorting | 2, lalu data acak, lalu 2 dan 2 | Program menolak dan meminta sorting lebih dulu | Sesuai |
| 20 | Merge Sort dengan angka negatif dan duplikat | 2, lalu 5 -2 5 0 -8, lalu `selesai`, lalu 1 dan 1 | Data terurut menjadi -8, -2, 0, 5, 5 dan empat langkah penggabungan ditampilkan | Sesuai |
| 21 | Merge Sort dengan satu elemen | 2, lalu 42, lalu `selesai`, lalu 1 dan 1 | Data tetap 42, fase pemecahan menampilkan satu elemen, tanpa langkah penggabungan | Sesuai |
| 22 | Merge Sort dengan 17 elemen | 2, lalu angka 16 sampai 0, lalu `selesai`, lalu 1 dan 1 | Data terurut dari 0 sampai 16 tanpa detail langkah | Sesuai |
| 23 | Merge Sort pada data acak lalu Binary Search | 1, lalu 10, lalu 1 dan 1, lalu 2 dan 1 dengan target yang ada | Data terurut dan target ditemukan | Sesuai |

Kasus 8 sampai 10 berkaitan langsung dengan Binary Search. Berikut keluaran lengkap untuk kasus 9, pencarian target yang tidak ada di dalam data:

```text
Proses Binary Search:
Target: 99
Langkah 1: left=0, right=4, mid=2, data[mid]=30
data[mid] < target, geser left ke 3
Langkah 2: left=3, right=4, mid=3, data[mid]=40
data[mid] < target, geser left ke 4
Langkah 3: left=4, right=4, mid=4, data[mid]=50
data[mid] < target, geser left ke 5
Data tidak ditemukan.

Hasil akhir: data 99 tidak ditemukan.
```

Pada kasus 10, program menampilkan pesan berikut dan langsung kembali ke menu utama tanpa meminta target:

```text
Binary Search membutuhkan data yang sudah terurut.
Silakan lakukan sorting terlebih dahulu.
```

Kasus 16 sampai 19 menguji Interpolation Search. Berikut keluaran lengkap untuk kasus 17 ketika target `35` berada di antara elemen array tetapi tidak ditemukan:

```text
Proses Interpolation Search:
Target: 35
Langkah 1: low=0, high=9, pos=3, data[pos]=12
data[pos] < target, geser low ke 4
Langkah 2: low=4, high=9, pos=5, data[pos]=23
data[pos] < target, geser low ke 6
Target berada di luar rentang [38, 91] (low=6, high=9).
Data tidak ditemukan.

Hasil akhir: data 35 tidak ditemukan.
```

### 5.1 Uji kompilasi

Seluruh file dikompilasi dengan perintah:

```bash
javac $(find src -name "*.java")
```

Perintah ini berjalan tanpa error maupun warning. Program dijalankan dengan:

```bash
java -cp src Main
```

## 6. Cara Menjalankan Program

```bash
javac $(find src -name "*.java")
java -cp src Main
```

Kompilasi cukup dijalankan sekali setiap ada perubahan kode. Berkas `.class` yang dihasilkan tidak dimasukkan ke repository.

## Lampiran: Pembagian Tugas

### Repository

Source code project ini tersedia di GitHub:

https://github.com/noctican/Project-Akhir-ASD_Kelompok-6

### Pembagian Tugas

| No | Nama | NIM | Algoritma |
| --- | --- | --- | --- |
| 1 | Hudzaifah | 255150200111022 | Interpolation Search |
| 2 | Candra Andika Putra | 255150200111035 | Program utama, interface, Binary Search |
| 3 | Muhammad Hafizh Raihan | 255150200111036 | Merge Sort |
| 4 | Naufal Fadhil Arkani | 255150200111037 | Insertion Sort |
