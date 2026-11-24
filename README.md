# Project Akhir Algoritma dan Struktur Data

Implementasi algoritma sorting dan searching menggunakan Java.

## Struktur Folder

```text
.
├── docs
│   └── Project_ASD.pdf
├── README.md
└── src
    ├── Main.java
    ├── interfaces
    │   ├── SearchingAlgorithm.java
    │   └── SortingAlgorithm.java
    ├── search
    │   └── BinarySearch.java
    └── sort
```

## Komponen

- `src/Main.java`: Program utama untuk input data, menu sorting, menu searching, dan tampilan data.
- `src/interfaces/SortingAlgorithm.java`: Interface algoritma sorting dengan method `void sort(int[] data)`.
- `src/interfaces/SearchingAlgorithm.java`: Interface algoritma searching dengan method `int search(int[] data, int target)`.
- `src/search/BinarySearch.java`: Implementasi Binary Search yang menampilkan alur pencarian tiap langkah.

## Fitur

- **Input data**
  - `Random Input`: generate sejumlah data acak.
  - `User Input`: input data manual hingga mengetik `selesai`.
- **Sorting**
  - 2 slot algoritma sorting untuk pembagian tugas kelompok.
  - Opsi `Arrays.sort` sementara untuk pengujian.
- **Searching**
  - `Binary Search`.
  - 1 slot algoritma searching untuk pembagian tugas kelompok.
- **Alur Binary Search**
  - Menampilkan `left`, `right`, `mid`, nilai `data[mid]`, dan arah pergeseran pada setiap langkah.
  - Menampilkan hasil akhir ditemukan/tidak ditemukan.

## Cara Compile dan Run

Dari root project:

```bash
javac $(find src -name "*.java")
java -cp src Main
```

## Catatan

- Binary Search membutuhkan data dalam kondisi terurut.
- Untuk kolaborasi, tambahkan algoritma sorting di `src/sort/` dengan implementasi `SortingAlgorithm`.
- Tambahkan algoritma searching di `src/search/` dengan implementasi `SearchingAlgorithm`.
- Setelah class algoritma dibuat, daftarkan pilihan baru di menu `src/Main.java`.
