import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Random;

public class CollectionsPractice {
    public static void main(String[] args) {
        // ===== PERBEDAAN ARRAY VS ARRAYLIST =====
        System.out.println("=== PERBEDAAN ARRAY VS ARRAYLIST ===");
        int[] array = new int[3]; // Ukuran tetap, tidak bisa tambah lebih dari 3
        ArrayList<Integer> arrayList = new ArrayList<>(); // Dinamis, bisa tambah elemen sebanyak apapun

        // Menambahkan 5 elemen
        // array[0] = 1; array[1] = 2; array[2] = 3; // array hanya bisa 3 elemen
        arrayList.add(1);
        arrayList.add(2);
        arrayList.add(3);
        arrayList.add(4);
        arrayList.add(5);

        System.out.println("Ukuran array: " + array.length); // 3
        System.out.println("Ukuran ArrayList: " + arrayList.size()); // 5

        // ===== GENERICS DASAR =====
        System.out.println("\n=== GENERICS DASAR ===");
        ArrayList rawList = new ArrayList();
        rawList.add(1);
        rawList.add("String");
        rawList.add(3.14);

        ArrayList<String> stringList = new ArrayList<>();
        stringList.add("Alice");
        // stringList.add(10); // Error, type safety

        ArrayList<Double> doubleList = new ArrayList<>();
        doubleList.add(3.14);
        doubleList.add(2.718);

        // ===== OPERASI CRUD PADA ARRAYLIST =====
        System.out.println("\n=== OPERASI CRUD PADA ARRAYLIST ===");
        ArrayList<String> daftarMahasiswa = new ArrayList<>();
        daftarMahasiswa.add("Alice");
        daftarMahasiswa.add("Bob");
        daftarMahasiswa.add("Charlie");
        daftarMahasiswa.add("Diana");
        daftarMahasiswa.add("Eva");
        daftarMahasiswa.add(2, "Frank"); // insert index 2
        System.out.println("Daftar Mahasiswa: " + daftarMahasiswa);

        // Read
        System.out.println("Mahasiswa pertama: " + daftarMahasiswa.get(0));
        System.out.println("Mahasiswa terakhir: " + daftarMahasiswa.get(daftarMahasiswa.size() - 1));
        System.out.println("Apakah ada 'Diana'? " + daftarMahasiswa.contains("Diana"));
        System.out.println("Index 'Charlie': " + daftarMahasiswa.indexOf("Charlie"));
        System.out.println("Ukuran: " + daftarMahasiswa.size());

        // Update
        daftarMahasiswa.set(1, "Bobby");
        System.out.println("Setelah update: " + daftarMahasiswa);

        // Delete
        daftarMahasiswa.remove(0); // berdasarkan index
        daftarMahasiswa.remove("Eva"); // berdasarkan object
        System.out.println("Setelah remove: " + daftarMahasiswa);
        daftarMahasiswa.clear();
        System.out.println("Apakah kosong? " + daftarMahasiswa.isEmpty());

        // ===== ITERASI ARRAYLIST =====
        System.out.println("\n=== ITERASI ARRAYLIST ===");
        ArrayList<Integer> angka = new ArrayList<>();
        Collections.addAll(angka, 10, 20, 30, 40, 50);

        System.out.println("Traditional for loop:");
        for (int i = 0; i < angka.size(); i++) System.out.println(angka.get(i));

        System.out.println("Enhanced for loop:");
        for (int n : angka) System.out.println(n);

        System.out.println("While loop:");
        int idx = 0;
        while (idx < angka.size()) {
            System.out.println(angka.get(idx));
            idx++;
        }

        System.out.println("Iterator:");
        Iterator<Integer> iter = angka.iterator();
        while (iter.hasNext()) System.out.println(iter.next());

        // ===== ARRAYLIST DENGAN TIPE DATA KOMPLEKS =====
        System.out.println("\n=== ARRAYLIST DENGAN TIPE DATA KOMPLEKS ===");
        ArrayList<String[]> dataMahasiswa = new ArrayList<>();
        dataMahasiswa.add(new String[]{"Alice", "101", "TI"});
        dataMahasiswa.add(new String[]{"Bob", "102", "SI"});
        dataMahasiswa.add(new String[]{"Charlie", "103", "MI"});

        System.out.printf("%-10s%-10s%-10s\n", "Nama", "NIM", "Jurusan");
        for (String[] mhs : dataMahasiswa) {
            System.out.printf("%-10s%-10s%-10s\n", mhs[0], mhs[1], mhs[2]);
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
        System.out.println("Max: " + Collections.max(numbers));
        System.out.println("Min: " + Collections.min(numbers));
        System.out.println("Frequency of 22: " + Collections.frequency(numbers, 22));

        // ===== SEARCHING DAN SORTING =====
        System.out.println("\n=== SEARCHING DAN SORTING ===");
        ArrayList<String> buah = new ArrayList<>();
        Collections.addAll(buah, "Apel", "Jeruk", "Mangga", "Pisang", "Anggur");
        Collections.sort(buah);
        System.out.println("Sorted alphabetically: " + buah);
        int idxSearch = Collections.binarySearch(buah, "Mangga");
        System.out.println("Binary search 'Mangga': index " + idxSearch);
        System.out.println("Linear search 'Jeruk': index " + linearSearch(buah, "Jeruk"));

        // ===== ARRAYLIST 2D =====
        System.out.println("\n=== ARRAYLIST 2D ===");
        ArrayList<ArrayList<Integer>> matrix2D = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            ArrayList<Integer> row = new ArrayList<>();
            for (int j = 1; j <= i + 2; j++) row.add(j * 10);
            matrix2D.add(row);
        }
        printMatrix2D(matrix2D);

        // ===== SKENARIO APLIKASI NYATA: Perpustakaan =====
        System.out.println("\n=== SISTEM PERPUSTAKAAN ===");
        ArrayList<String[]> daftarBuku = new ArrayList<>();
        daftarBuku.add(new String[]{"Java Basics", "Alice", "2020", "tersedia"});
        daftarBuku.add(new String[]{"Python Intro", "Bob", "2019", "tersedia"});
        daftarBuku.add(new String[]{"Data Structures", "Charlie", "2018", "tersedia"});
        daftarBuku.add(new String[]{"Algorithms", "Diana", "2021", "tersedia"});
        daftarBuku.add(new String[]{"Database", "Eva", "2022", "tersedia"});

        pinjamBuku(daftarBuku, "Python Intro");
        kembalikanBuku(daftarBuku, "Python Intro");

        String[] bukuDicari = cariBuku(daftarBuku, "Data Structures");
        if (bukuDicari != null)
            System.out.println("Ditemukan: " + bukuDicari[0] + ", Status: " + bukuDicari[3]);

        System.out.println("Daftar buku tersedia:");
        for (String[] b : daftarBuku) {
            if (b[3].equalsIgnoreCase("tersedia"))
                System.out.println(b[0] + " - " + b[3]);
        }
    }

    // ===== HELPER METHODS =====
    public static int linearSearch(ArrayList<String> list, String target) {
        for (int i = 0; i < list.size(); i++)
            if (list.get(i).equals(target)) return i;
        return -1;
    }

    public static void printMatrix2D(ArrayList<ArrayList<Integer>> matrix) {
        for (ArrayList<Integer> row : matrix) System.out.println(row);
    }

    public static boolean pinjamBuku(ArrayList<String[]> daftarBuku, String judul) {
        for (String[] b : daftarBuku) {
            if (b[0].equalsIgnoreCase(judul) && b[3].equalsIgnoreCase("tersedia")) {
                b[3] = "dipinjam";
                System.out.println("Buku '" + judul + "' berhasil dipinjam.");
                return true;
            }
        }
        System.out.println("Buku '" + judul + "' tidak tersedia.");
        return false;
    }

    public static boolean kembalikanBuku(ArrayList<String[]> daftarBuku, String judul) {
        for (String[] b : daftarBuku) {
            if (b[0].equalsIgnoreCase(judul) && b[3].equalsIgnoreCase("dipinjam")) {
                b[3] = "tersedia";
                System.out.println("Buku '" + judul + "' berhasil dikembalikan.");
                return true;
            }
        }
        System.out.println("Buku '" + judul + "' tidak sedang dipinjam.");
        return false;
    }

    public static String[] cariBuku(ArrayList<String[]> daftarBuku, String judul) {
        for (String[] b : daftarBuku)
            if (b[0].equalsIgnoreCase(judul)) return b;
        return null;
    }

    public static double hitungRataRata(ArrayList<Integer> values) {
        int sum = 0;
        for (int v : values) sum += v;
        return sum / (double) values.size();
    }
}