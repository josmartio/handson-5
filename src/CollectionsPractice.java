import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class CollectionsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Collections
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk menguasai
         * ArrayList, generics, operasi CRUD, dan iterasi collections.
         */

        // ===== PERBEDAAN ARRAY VS ARRAYLIST =====
        System.out.println("=== PERBEDAAN ARRAY VS ARRAYLIST ===");

        // Latihan 1: Demonstrasi keterbatasan array vs keunggulan ArrayList
        int[] arr = new int[3]; // array fixed size
        ArrayList<Integer> list = new ArrayList<>(); // dynamic size

        // coba tambahkan 5 elemen ke array (tidak bisa, akan error jika index > 2)
        for (int i = 0; i < 3; i++) {
            arr[i] = i + 1;
        }
        // arr[3] = 4; // error: ArrayIndexOutOfBoundsException

        // tambahkan 5 elemen ke ArrayList (dinamis)
        for (int i = 1; i <= 5; i++) {
            list.add(i);
        }

        System.out.println("Array length: " + arr.length); // 3
        System.out.println("ArrayList size: " + list.size()); // 5
        // komentar: Array punya ukuran tetap, ArrayList bisa bertambah ukuran secara dinamis

        // ===== GENERICS DASAR =====
        System.out.println("\n=== GENERICS DASAR ===");

        ArrayList rawList = new ArrayList(); // raw type
        rawList.add("String");
        rawList.add(10);
        rawList.add(3.14);

        ArrayList<String> stringList = new ArrayList<>();
        stringList.add("Java");
        // stringList.add(10); // error: incompatible types

        ArrayList<Double> doubleList = new ArrayList<>();
        doubleList.add(3.14);
        doubleList.add(2.71);
        // doubleList.add("hello"); // error: incompatible types

        System.out.println("Raw list: " + rawList);
        System.out.println("String list: " + stringList);
        System.out.println("Double list: " + doubleList);

        // ===== OPERASI CRUD PADA ARRAYLIST =====
        System.out.println("\n=== OPERASI CRUD PADA ARRAYLIST ===");

        // Latihan 3: Create - Menambah data
        ArrayList<String> daftarMahasiswa = new ArrayList<>();
        daftarMahasiswa.add("Alice");
        daftarMahasiswa.add("Bob");
        daftarMahasiswa.add("Charlie");
        daftarMahasiswa.add("Diana");
        daftarMahasiswa.add("Eva");

        daftarMahasiswa.add(2, "Fiona"); // insert di index 2

        System.out.println("Daftar mahasiswa: " + daftarMahasiswa);

        // Latihan 4: Read - Membaca data
        String firstStudent = daftarMahasiswa.get(0);
        String lastStudent = daftarMahasiswa.get(daftarMahasiswa.size() - 1);
        boolean containsBob = daftarMahasiswa.contains("Bob");
        int indexCharlie = daftarMahasiswa.indexOf("Charlie");
        int size = daftarMahasiswa.size();

        System.out.println("Mahasiswa pertama: " + firstStudent);
        System.out.println("Mahasiswa terakhir: " + lastStudent);
        System.out.println("Apakah ada Bob? " + containsBob);
        System.out.println("Index Charlie: " + indexCharlie);
        System.out.println("Ukuran daftar: " + size);

        // Latihan 5: Update - Mengubah data
        daftarMahasiswa.set(3, "Dina");
        System.out.println("Setelah update: " + daftarMahasiswa);

        // Latihan 6: Delete - Menghapus data
        daftarMahasiswa.remove(1); // hapus index 1 (Bob)
        daftarMahasiswa.remove("Eva"); // hapus object "Eva"
        System.out.println("Setelah hapus Bob dan Eva: " + daftarMahasiswa);

        daftarMahasiswa.clear();
        System.out.println("Setelah clear, kosong? " + daftarMahasiswa.isEmpty());

        // ===== ITERASI ARRAYLIST =====
        System.out.println("\n=== ITERASI ARRAYLIST ===");

        ArrayList<Integer> angka = new ArrayList<>();
        Collections.addAll(angka, 10, 20, 30, 40, 50);

        System.out.println("Iterasi dengan traditional for loop:");
        for (int i = 0; i < angka.size(); i++) {
            System.out.print(angka.get(i) + " ");
        }
        System.out.println();

        System.out.println("Iterasi dengan enhanced for loop:");
        for (int num : angka) {
            System.out.print(num + " ");
        }
        System.out.println();

        System.out.println("Iterasi dengan while loop:");
        int i = 0;
        while (i < angka.size()) {
            System.out.print(angka.get(i) + " ");
            i++;
        }
        System.out.println();

        System.out.println("Iterasi dengan Iterator:");
        Iterator<Integer> it = angka.iterator();
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();

        // ===== ARRAYLIST DENGAN TIPE DATA KOMPLEKS =====
        System.out.println("\n=== ARRAYLIST DENGAN TIPE DATA KOMPLEKS ===");

        ArrayList<String[]> dataMahasiswa = new ArrayList<>();
        dataMahasiswa.add(new String[]{"Alice", "123", "Informatika"});
        dataMahasiswa.add(new String[]{"Bob", "456", "Sistem Informasi"});
        dataMahasiswa.add(new String[]{"Charlie", "789", "Teknik Elektro"});

        System.out.printf("%-10s %-10s %-20s%n", "Nama", "NIM", "Jurusan");
        for (String[] mhs : dataMahasiswa) {
            System.out.printf("%-10s %-10s %-20s%n", mhs[0], mhs[1], mhs[2]);
        }

        // ===== UTILITY METHODS COLLECTIONS =====
        System.out.println("\n=== UTILITY METHODS COLLECTIONS ===");

        ArrayList<Integer> numbers = new ArrayList<>();
        Collections.addAll(numbers, 64, 34, 25, 12, 22, 11, 90);

        Collections.sort(numbers);
        System.out.println("Sorted: " + numbers);

        Collections.reverse(numbers);
        System.out.println("Reversed: " + numbers);

        Collections.shuffle(numbers);
        System.out.println("Shuffled: " + numbers);

        int max = Collections.max(numbers);
        int min = Collections.min(numbers);
        System.out.println("Max: " + max + ", Min: " + min);

        int freq = Collections.frequency(numbers, 22);
        System.out.println("Frequency of 22: " + freq);

        // ===== SEARCHING DAN SORTING =====
        System.out.println("\n=== SEARCHING DAN SORTING ===");

        ArrayList<String> buah = new ArrayList<>();
        Collections.addAll(buah, "Apel", "Jeruk", "Mangga", "Pisang", "Anggur");

        Collections.sort(buah);
        System.out.println("Sorted buah: " + buah);

        int idx = Collections.binarySearch(buah, "Mangga");
        System.out.println("Index binary search 'Mangga': " + idx);

        // Linear search implementasi
        int linIdx = linearSearch(buah, "Pisang");
        System.out.println("Index linear search 'Pisang': " + linIdx);

        // ===== ARRAYLIST 2D =====
        System.out.println("\n=== ARRAYLIST 2D ===");

        ArrayList<ArrayList<Integer>> matrix2D = new ArrayList<>();

        // buat 3 baris panjang berbeda (jagged)
        matrix2D.add(new ArrayList<>(Collections.nCopies(2, 0))); // baris 0 length 2
        matrix2D.add(new ArrayList<>(Collections.nCopies(4, 0))); // baris 1 length 4
        matrix2D.add(new ArrayList<>(Collections.nCopies(3, 0))); // baris 2 length 3

        // isi dengan nilai berurutan
        int val = 1;
        for (ArrayList<Integer> row : matrix2D) {
            for (int j = 0; j < row.size(); j++) {
                row.set(j, val++);
            }
        }

        printMatrix2D(matrix2D);

        // ===== SKENARIO APLIKASI NYATA =====
        System.out.println("\n=== SKENARIO APLIKASI NYATA ===");

        ArrayList<String[]> daftarBuku = new ArrayList<>();
        daftarBuku.add(new String[]{"Harry Potter", "J.K. Rowling", "1997", "tersedia"});
        daftarBuku.add(new String[]{"Laskar Pelangi", "Andrea Hirata", "2005", "tersedia"});
        daftarBuku.add(new String[]{"Bumi Manusia", "Pramoedya Ananta", "1980", "dipinjam"});
        daftarBuku.add(new String[]{"Negeri 5 Menara", "Ahmad Fuadi", "2009", "tersedia"});
        daftarBuku.add(new String[]{"Sang Pemimpi", "Andrea Hirata", "2006", "dipinjam"});

        System.out.println("Daftar buku tersedia:");
        for (String[] buku : daftarBuku) {
            if ("tersedia".equalsIgnoreCase(buku[3])) {
                System.out.printf("%-20s %-20s %-6s %-10s%n", buku[0], buku[1], buku[2], buku[3]);
            }
        }

        // pinjam buku
        pinjamBuku(daftarBuku, "Harry Potter");
        // kembalikan buku
        kembalikanBuku(daftarBuku, "Bumi Manusia");

        System.out.println("Daftar buku setelah transaksi:");
        for (String[] buku : daftarBuku) {
            System.out.printf("%-20s %-20s %-6s %-10s%n", buku[0], buku[1], buku[2], buku[3]);
        }

        // Implementasi pencarian buku
        String[] cari = cariBuku(daftarBuku, "Negeri 5 Menara");
        if (cari != null) {
            System.out.println("Buku ditemukan: " + cari[0] + " oleh " + cari[1]);
        } else {
            System.out.println("Buku tidak ditemukan.");
        }

        // ===== PERFORMANCE COMPARISON =====
        System.out.println("\n=== PERFORMANCE COMPARISON ===");
        // TODO: Implementasikan comparison waktu akses, insert, search
        System.out.println("Latihan performance comparison belum diimplementasikan.");
    }

    // ===== HELPER METHODS =====

    public static void printArrayList(ArrayList<?> list, String title) {
        System.out.println(title);
        for (Object obj : list) {
            System.out.println(obj);
        }
    }

    public static int linearSearch(ArrayList<String> list, String target) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).equals(target)) {
                return i;
            }
        }
        return -1;
    }

    public static void printMatrix2D(ArrayList<ArrayList<Integer>> matrix) {
        for (ArrayList<Integer> row : matrix) {
            for (Integer val : row) {
                System.out.print(val + "\t");
            }
            System.out.println();
        }
    }

    public static boolean pinjamBuku(ArrayList<String[]> daftarBuku, String judul) {
        for (String[] buku : daftarBuku) {
            if (buku[0].equalsIgnoreCase(judul)) {
                if ("tersedia".equalsIgnoreCase(buku[3])) {
                    buku[3] = "dipinjam";
                    return true;
                }
                break;
            }
        }
        return false;
    }

    public static boolean kembalikanBuku(ArrayList<String[]> daftarBuku, String judul) {
        for (String[] buku : daftarBuku) {
            if (buku[0].equalsIgnoreCase(judul)) {
                if ("dipinjam".equalsIgnoreCase(buku[3])) {
                    buku[3] = "tersedia";
                    return true;
                }
                break;
            }
        }
        return false;
    }

    public static String[] cariBuku(ArrayList<String[]> daftarBuku, String judul) {
        for (String[] buku : daftarBuku) {
            if (buku[0].equalsIgnoreCase(judul)) {
                return buku;
            }
        }
        return null;
    }

    public static double hitungRataRata(ArrayList<Integer> values) {
        if (values.isEmpty()) return 0.0;
        int sum = 0;
        for (int val : values) {
            sum += val;
        }
        return (double) sum / values.size();
    }
}
