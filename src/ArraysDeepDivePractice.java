import java.util.Arrays;
import java.util.Random;

public class ArraysDeepDivePractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Arrays Deep Dive
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk menguasai
         * array multidimensi, operasi lanjutan, parameter/return value, dan utility methods.
         */

        // ===== ARRAY MULTIDIMENSI DASAR =====
        System.out.println("=== ARRAY MULTIDIMENSI DASAR ===");

        // Latihan 1: Membuat dan mengisi array 2D (matriks)
        int[][] matriks = new int[3][4];
        matriks[0] = new int[]{1, 2, 3, 4};
        matriks[1] = new int[]{5, 6, 7, 8};
        matriks[2] = new int[]{9, 10, 11, 12};
        displayMatrix(matriks);

        // Latihan 2: Array 2D dengan inisialisasi langsung
        String[][] papanCatur = {
                {".", ".", "."},
                {".", ".", "."},
                {".", ".", "."}
        };
        papanCatur[0][0] = "X";
        papanCatur[1][1] = "X";
        papanCatur[2][2] = "X";
        papanCatur[0][2] = "O";
        papanCatur[1][0] = "O";
        papanCatur[2][1] = "O";

        for (int i = 0; i < papanCatur.length; i++) {
            for (int j = 0; j < papanCatur[i].length; j++) {
                System.out.print(papanCatur[i][j] + " ");
            }
            System.out.println();
        }

        // ===== ARRAY JAGGED (IRREGULAR) =====
        System.out.println("\n=== ARRAY JAGGED (IRREGULAR) ===");

        // Latihan 3: Array dengan panjang baris yang berbeda
        int[][] jaggedArray = new int[4][];
        jaggedArray[0] = new int[2];
        jaggedArray[1] = new int[4];
        jaggedArray[2] = new int[3];
        jaggedArray[3] = new int[5];

        int count = 1;
        for (int i = 0; i < jaggedArray.length; i++) {
            for (int j = 0; j < jaggedArray[i].length; j++) {
                jaggedArray[i][j] = count++;
            }
        }

        for (int i = 0; i < jaggedArray.length; i++) {
            System.out.print("Baris " + i + " (panjang " + jaggedArray[i].length + "): ");
            for (int j = 0; j < jaggedArray[i].length; j++) {
                System.out.print(jaggedArray[i][j] + " ");
            }
            System.out.println();
        }

        // ===== OPERASI LANJUTAN PADA ARRAY =====
        System.out.println("\n=== OPERASI LANJUTAN PADA ARRAY ===");

        // Latihan 4: Operasi matematika pada array 2D
        int[][] matrixA = {
                {1, 2, 3},
                {4, 5, 6}
        };
        int[][] matrixB = {
                {7, 8, 9},
                {10, 11, 12}
        };

        int[][] sum = addMatrices(matrixA, matrixB);
        System.out.println("Hasil Penjumlahan Matriks:");
        displayMatrix(sum);

        int[][] scaled = multiplyByScalar(matrixA, 2);
        System.out.println("Hasil Perkalian Matriks dengan scalar 2:");
        displayMatrix(scaled);

        // ===== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE =====
        System.out.println("\n=== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE ===");

        int[] numbers = {64, 34, 25, 12, 22, 11, 90};
        int[] sorted = sortArray(numbers);
        System.out.println("Array setelah sorting: " + Arrays.toString(sorted));

        int[] reversed = reverseArray(sorted);
        System.out.println("Array setelah dibalik: " + Arrays.toString(reversed));

        int[] minMax = findMinMax(numbers);
        System.out.println("Nilai minimum: " + minMax[0] + ", nilai maksimum: " + minMax[1]);

        // ===== UTILITY METHODS JAVA.UTIL.ARRAYS =====
        System.out.println("\n=== UTILITY METHODS JAVA.UTIL.ARRAYS ===");

        int[] data = {5, 2, 8, 1, 9, 3};
        System.out.println("Array asli: " + Arrays.toString(data));

        Arrays.sort(data);
        System.out.println("Array setelah sort: " + Arrays.toString(data));

        int index = Arrays.binarySearch(data, 8);
        System.out.println("Index elemen '8': " + index);

        Arrays.fill(data, 0);
        System.out.println("Array setelah fill dengan 0: " + Arrays.toString(data));

        int[] copy1 = {1, 2, 3};
        int[] copy2 = {1, 2, 3};
        System.out.println("Array copy1 equals copy2? " + Arrays.equals(copy1, copy2));

        int[] copy3 = Arrays.copyOf(copy1, 5);
        System.out.println("Copy array dengan ukuran 5: " + Arrays.toString(copy3));

        // ===== ARRAY 3D DAN KOMPLEKS =====
        System.out.println("\n=== ARRAY 3D DAN KOMPLEKS ===");

        // Latihan 7: Array 3 dimensi
        int[][][] array3D = new int[2][3][4];
        int val = 1;
        for (int i = 0; i < array3D.length; i++) {
            for (int j = 0; j < array3D[i].length; j++) {
                for (int k = 0; k < array3D[i][j].length; k++) {
                    array3D[i][j][k] = val++;
                }
            }
        }
        for (int i = 0; i < array3D.length; i++) {
            System.out.println("Matrix ke-" + i + ":");
            for (int j = 0; j < array3D[i].length; j++) {
                for (int k = 0; k < array3D[i][j].length; k++) {
                    System.out.print(array3D[i][j][k] + "\t");
                }
                System.out.println();
            }
            System.out.println();
        }

        // ===== SKENARIO APLIKASI NYATA =====
        System.out.println("\n=== SKENARIO APLIKASI NYATA ===");

        // Latihan 8: Sistem nilai mahasiswa
        String[] namaMahasiswa = {"Alice", "Bob", "Charlie", "Diana", "Eva"};
        String[] mataKuliah = {"Math", "Physics", "Chemistry", "Biology"};
        int[][] nilaiMahasiswa = new int[namaMahasiswa.length][mataKuliah.length];
        fillRandomGrades(nilaiMahasiswa, 60, 100);

        System.out.println("Tabel Nilai Mahasiswa:");
        System.out.printf("%-10s", "");
        for (String matkul : mataKuliah) {
            System.out.printf("%-10s", matkul);
        }
        System.out.printf("%-10s\n", "Rata-rata");

        double[] rataMahasiswa = new double[namaMahasiswa.length];
        for (int i = 0; i < namaMahasiswa.length; i++) {
            System.out.printf("%-10s", namaMahasiswa[i]);
            for (int j = 0; j < mataKuliah.length; j++) {
                System.out.printf("%-10d", nilaiMahasiswa[i][j]);
            }
            rataMahasiswa[i] = calculateAverage(nilaiMahasiswa[i]);
            System.out.printf("%.2f\n", rataMahasiswa[i]);
        }

        System.out.print("Rata-rata    ");
        for (int j = 0; j < mataKuliah.length; j++) {
            int[] kolom = new int[nilaiMahasiswa.length];
            for (int i = 0; i < nilaiMahasiswa.length; i++) {
                kolom[i] = nilaiMahasiswa[i][j];
            }
            System.out.printf("%-10.2f", calculateAverage(kolom));
        }
        System.out.println();

        // Mahasiswa dengan nilai tertinggi (total nilai)
        double maxTotal = -1;
        int idxMax = -1;
        for (int i = 0; i < namaMahasiswa.length; i++) {
            double total = 0;
            for (int j = 0; j < mataKuliah.length; j++) {
                total += nilaiMahasiswa[i][j];
            }
            if (total > maxTotal) {
                maxTotal = total;
                idxMax = i;
            }
        }
        System.out.println("Mahasiswa dengan nilai tertinggi: " + namaMahasiswa[idxMax] + " (Total nilai: " + maxTotal + ")");

        // Latihan 9: Game Tic-Tac-Toe sederhana
        char[][] board = new char[3][3];
        for (char[] row : board) {
            Arrays.fill(row, ' ');
        }

        // Simulasi beberapa langkah
        board[0][0] = 'X';
        board[1][1] = 'O';
        board[0][1] = 'X';
        board[2][2] = 'O';
        board[0][2] = 'X'; // X menang

        System.out.println("Papan Tic-Tac-Toe:");
        printBoard(board);

        char winner = checkWinner(board);
        if (winner == ' ') {
            System.out.println("Belum ada pemenang.");
        } else {
            System.out.println("Pemenangnya adalah: " + winner);
        }
    }

    // ===== IMPLEMENTASI METHODS =====

    // Method untuk penjumlahan matriks
    public static int[][] addMatrices(int[][] matrix1, int[][] matrix2) {
        int rows = matrix1.length;
        int cols = matrix1[0].length;
        int[][] result = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = matrix1[i][j] + matrix2[i][j];
            }
        }
        return result;
    }

    // Method untuk perkalian scalar
    public static int[][] multiplyByScalar(int[][] matrix, int scalar) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] result = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = matrix[i][j] * scalar;
            }
        }
        return result;
    }

    // Method untuk sorting array
    public static int[] sortArray(int[] arr) {
        int[] copy = Arrays.copyOf(arr, arr.length);
        Arrays.sort(copy);
        return copy;
    }

    // Method untuk reverse array
    public static int[] reverseArray(int[] arr) {
        int[] reversed = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            reversed[i] = arr[arr.length - 1 - i];
        }
        return reversed;
    }

    // Method untuk find min dan max
    public static int[] findMinMax(int[] arr) {
        int min = arr[0];
        int max = arr[0];
        for (int val : arr) {
            if (val < min) min = val;
            if (val > max) max = val;
        }
        return new int[]{min, max};
    }

    // Method untuk display array 2D
    public static void displayMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.printf("%4d", val);
            }
            System.out.println();
        }
    }

    // Method untuk mengisi array 2D dengan nilai random
    public static void fillRandomGrades(int[][] grades, int min, int max) {
        Random rand = new Random();
        for (int i = 0; i < grades.length; i++) {
            for (int j = 0; j < grades[i].length; j++) {
                grades[i][j] = rand.nextInt(max - min + 1) + min;
            }
        }
    }

    // Method untuk menghitung rata-rata array
    public static double calculateAverage(int[] values) {
        int sum = 0;
        for (int val : values) {
            sum += val;
        }
        return (double) sum / values.length;
    }

    // Method untuk print papan Tic-Tac-Toe
    public static void printBoard(char[][] board) {
        for (int i = 0; i < board.length; i++) {
            System.out.print(" ");
            for (int j = 0; j < board[i].length; j++) {
                System.out.print(board[i][j]);
                if (j < board[i].length - 1) System.out.print(" | ");
            }
            System.out.println();
            if (i < board.length - 1) {
                System.out.println("---+---+---");
            }
        }
    }

    // Method untuk mengecek pemenang Tic-Tac-Toe
    public static char checkWinner(char[][] board) {
        // Cek baris dan kolom
        for (int i = 0; i < 3; i++) {
            // Cek baris
            if (board[i][0] != ' ' &&
                    board[i][0] == board[i][1] &&
                    board[i][1] == board[i][2]) {
                return board[i][0];
            }
            // Cek kolom
            if (board[0][i] != ' ' &&
                    board[0][i] == board[1][i] &&
                    board[1][i] == board[2][i]) {
                return board[0][i];
            }
        }
        // Cek diagonal
        if (board[0][0] != ' ' &&
                board[0][0] == board[1][1] &&
                board[1][1] == board[2][2]) {
            return board[0][0];
        }
        if (board[0][2] != ' ' &&
                board[0][2] == board[1][1] &&
                board[1][1] == board[2][0]) {
            return board[0][2];
        }
        return ' ';
    }
}

