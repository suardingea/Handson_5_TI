import java.util.Arrays;
import java.util.Random;

public class ArraysDeepDivePractice {
    public static void main(String[] args) {
        // ===== ARRAY MULTIDIMENSI DASAR =====
        System.out.println("=== ARRAY MULTIDIMENSI DASAR ===");
        // Latihan 1
        int[][] matrix = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12}
        };
        displayMatrix(matrix);

        // Latihan 2
        String[][] board = {
                {".", ".", "."},
                {".", ".", "."},
                {".", ".", "."}
        };
        board[0][0] = "X";
        board[1][1] = "X";
        board[2][2] = "X";
        board[0][2] = "O";
        board[1][0] = "O";
        board[2][1] = "O";

        System.out.println("\nPapan Catur 3x3:");
        for (String[] row : board) {
            for (String cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }

        // ===== ARRAY JAGGED (IRREGULAR) =====
        System.out.println("\n=== ARRAY JAGGED (IRREGULAR) ===");
        int[][] jagged = new int[4][];
        jagged[0] = new int[2];
        jagged[1] = new int[4];
        jagged[2] = new int[3];
        jagged[3] = new int[5];

        int counter = 1;
        for (int i = 0; i < jagged.length; i++) {
            for (int j = 0; j < jagged[i].length; j++) {
                jagged[i][j] = counter++;
            }
        }
        for (int i = 0; i < jagged.length; i++) {
            System.out.println("Baris " + i + " (panjang " + jagged[i].length + "): " + Arrays.toString(jagged[i]));
        }

        // ===== OPERASI LANJUTAN PADA ARRAY =====
        System.out.println("\n=== OPERASI LANJUTAN PADA ARRAY ===");
        int[][] mat1 = {{1,2,3},{4,5,6}};
        int[][] mat2 = {{6,5,4},{3,2,1}};
        int[][] sum = addMatrices(mat1, mat2);
        int[][] multiplied = multiplyByScalar(mat1, 2);
        System.out.println("Penjumlahan Matriks:");
        displayMatrix(sum);
        System.out.println("Perkalian Matriks dengan Scalar 2:");
        displayMatrix(multiplied);

        // ===== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE =====
        System.out.println("\n=== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE ===");
        int[] numbers = {64, 34, 25, 12, 22, 11, 90};
        int[] sorted = sortArray(numbers);
        System.out.println("Sorted: " + Arrays.toString(sorted));

        int[] reversed = reverseArray(numbers);
        System.out.println("Reversed: " + Arrays.toString(reversed));

        int[] minMax = findMinMax(numbers);
        System.out.println("Min: " + minMax[0] + ", Max: " + minMax[1]);

        // ===== UTILITY METHODS JAVA.UTIL.ARRAYS =====
        System.out.println("\n=== UTILITY METHODS JAVA.UTIL.ARRAYS ===");
        int[] data = {5, 2, 8, 1, 9, 3};
        System.out.println("Original: " + Arrays.toString(data));
        Arrays.sort(data);
        System.out.println("Sorted: " + Arrays.toString(data));
        int idx = Arrays.binarySearch(data, 8);
        System.out.println("Index of 8: " + idx);
        Arrays.fill(data, 0);
        System.out.println("Filled with 0: " + Arrays.toString(data));
        int[] copyData = Arrays.copyOf(data, 10);
        System.out.println("Copy with size 10: " + Arrays.toString(copyData));
        System.out.println("Equals original? " + Arrays.equals(data, copyData));

        // ===== ARRAY 3D DAN KOMPLEKS =====
        System.out.println("\n=== ARRAY 3D DAN KOMPLEKS ===");
        int[][][] array3D = new int[2][3][4];
        counter = 1;
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                for (int k = 0; k < 4; k++) {
                    array3D[i][j][k] = counter++;
                }
            }
        }
        for (int i = 0; i < array3D.length; i++) {
            System.out.println("Matrix " + i + ":");
            displayMatrix(array3D[i]);
        }

        // ===== SKENARIO APLIKASI NYATA =====
        System.out.println("\n=== SKENARIO APLIKASI NYATA ===");
        String[] namaMahasiswa = {"Thomas", "Suardin Gea", "Adrian", "Andreas", ""};
        String[] mataKuliah = {"Math", "Physics", "Chemistry", "Biology"};
        int[][] nilai = new int[5][4];
        fillRandomGrades(nilai, 60, 100);

        System.out.println("Tabel Nilai Mahasiswa:");
        System.out.printf("%-10s", "Nama");
        for (String m : mataKuliah) System.out.printf("%-10s", m);
        System.out.printf("%-10s\n", "Rata-rata");

        double[] rataMahasiswa = new double[nilai.length];
        double[] rataMatkul = new double[mataKuliah.length];
        int maxNilai = 0;
        String topStudent = "";
        for (int i = 0; i < nilai.length; i++) {
            System.out.printf("%-10s", namaMahasiswa[i]);
            int sumNilai = 0;
            for (int j = 0; j < nilai[i].length; j++) {
                System.out.printf("%-10d", nilai[i][j]);
                sumNilai += nilai[i][j];
                rataMatkul[j] += nilai[i][j];
                if (nilai[i][j] > maxNilai) {
                    maxNilai = nilai[i][j];
                    topStudent = namaMahasiswa[i];
                }
            }
            rataMahasiswa[i] = sumNilai / (double) nilai[i].length;
            System.out.printf("%-10.2f\n", rataMahasiswa[i]);
        }
        for (int j = 0; j < rataMatkul.length; j++) {
            rataMatkul[j] /= nilai.length;
        }
        System.out.println("Rata-rata per mata kuliah: " + Arrays.toString(rataMatkul));
        System.out.println("Mahasiswa dengan nilai tertinggi: " + topStudent + " (" + maxNilai + ")");

        // Latihan 9: Tic-Tac-Toe sederhana
        System.out.println("\n=== Tic-Tac-Toe ===");
        char[][] ticTacToe = {
                {' ', ' ', ' '},
                {' ', ' ', ' '},
                {' ', ' ', ' '}
        };
        ticTacToe[0][0] = 'X';
        ticTacToe[1][1] = 'O';
        ticTacToe[0][1] = 'X';
        ticTacToe[2][2] = 'O';
        displayBoard(ticTacToe);
        System.out.println("Winner: " + checkWinner(ticTacToe));
    }

    // ===== IMPLEMENTASI METHODS =====
    public static int[][] addMatrices(int[][] matrix1, int[][] matrix2) {
        int rows = matrix1.length;
        int cols = matrix1[0].length;
        int[][] result = new int[rows][cols];
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                result[i][j] = matrix1[i][j] + matrix2[i][j];
        return result;
    }

    public static int[][] multiplyByScalar(int[][] matrix, int scalar) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] result = new int[rows][cols];
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                result[i][j] = matrix[i][j] * scalar;
        return result;
    }

    public static int[] sortArray(int[] arr) {
        int[] copy = Arrays.copyOf(arr, arr.length);
        Arrays.sort(copy);
        return copy;
    }

    public static int[] reverseArray(int[] arr) {
        int[] rev = new int[arr.length];
        for (int i = 0; i < arr.length; i++)
            rev[i] = arr[arr.length - 1 - i];
        return rev;
    }

    public static int[] findMinMax(int[] arr) {
        int min = arr[0], max = arr[0];
        for (int val : arr) {
            if (val < min) min = val;
            if (val > max) max = val;
        }
        return new int[]{min, max};
    }

    public static void displayMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row)
                System.out.printf("%5d", val);
            System.out.println();
        }
    }

    public static void fillRandomGrades(int[][] grades, int min, int max) {
        Random rand = new Random();
        for (int i = 0; i < grades.length; i++)
            for (int j = 0; j < grades[i].length; j++)
                grades[i][j] = rand.nextInt(max - min + 1) + min;
    }

    public static double calculateAverage(int[] values) {
        int sum = 0;
        for (int v : values) sum += v;
        return sum / (double) values.length;
    }

    // Tic-Tac-Toe methods
    public static void displayBoard(char[][] board) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                System.out.print(board[i][j]);
                if (j < board[i].length - 1) System.out.print("|");
            }
            System.out.println();
            if (i < board.length - 1) System.out.println("-----");
        }
    }

    public static String checkWinner(char[][] board) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] != ' ' &&
                    board[i][0] == board[i][1] &&
                    board[i][1] == board[i][2])
                return String.valueOf(board[i][0]);
            if (board[0][i] != ' ' &&
                    board[0][i] == board[1][i] &&
                    board[1][i] == board[2][i])
                return String.valueOf(board[0][i]);
        }
        if (board[0][0] != ' ' && board[0][0] == board[1][1] && board[1][1] == board[2][2])
            return String.valueOf(board[0][0]);
        if (board[0][2] != ' ' && board[0][2] == board[1][1] && board[1][1] == board[2][0])
            return String.valueOf(board[0][2]);
        return "None";
    }
}