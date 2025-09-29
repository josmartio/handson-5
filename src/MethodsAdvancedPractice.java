import java.util.Arrays;

public class MethodsAdvancedPractice {

    // Static variable untuk demonstrasi
    private static int counter = 0;

    // Instance variable untuk demonstrasi
    private String instanceName;

    // Constructor
    public MethodsAdvancedPractice(String name) {
        this.instanceName = name;
        counter++;
    }

    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Methods Advanced
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk menguasai
         * method signature, overloading, pass by value/reference, static vs instance methods.
         */

        // ===== METHOD SIGNATURE DAN DECLARATION =====
        System.out.println("=== METHOD SIGNATURE DAN DECLARATION ===");

        // Contoh pemanggilan method calculate dengan signature berbeda
        System.out.println(calculate(3, 4));
        System.out.println(calculate(3.5, 4.2));
        System.out.println(calculate(1, 2, 3));
        System.out.println(calculate("Hello", "World"));

        // ===== METHOD OVERLOADING =====
        System.out.println("\n=== METHOD OVERLOADING ===");

        print(100);
        print(99.99);
        print("Overloading");
        print(new int[]{1, 2, 3, 4});

        // ===== STATIC VS INSTANCE METHODS =====
        System.out.println("\n=== STATIC VS INSTANCE METHODS ===");

        System.out.println("Counter sebelum increment: " + getCounter());
        incrementCounter();
        System.out.println("Counter setelah increment: " + getCounter());

        MethodsAdvancedPractice obj = new MethodsAdvancedPractice("Instance1");
        System.out.println("Instance name: " + obj.getInstanceName());
        obj.setInstanceName("UpdatedInstance");
        obj.displayInfo();

        // ===== PASS BY VALUE - PRIMITIVES =====
        System.out.println("\n=== PASS BY VALUE - PRIMITIVES ===");

        int originalNumber = 10;
        System.out.println("Sebelum modifyPrimitive: " + originalNumber);
        modifyPrimitive(originalNumber);
        System.out.println("Sesudah modifyPrimitive: " + originalNumber);
        System.out.println("Nilai asli tidak berubah karena pass by value untuk primitives.");

        // ===== PASS BY VALUE OF REFERENCE - OBJECTS =====
        System.out.println("\n=== PASS BY VALUE OF REFERENCE - OBJECTS ===");

        int[] originalArray = {1, 2, 3, 4, 5};
        System.out.println("Array sebelum modifyArray: " + Arrays.toString(originalArray));
        modifyArray(originalArray);
        System.out.println("Array setelah modifyArray: " + Arrays.toString(originalArray));
        System.out.println("Isi array berubah karena pass by value dari reference, isi objek bisa dimodifikasi.");

        int[] anotherArray = {10, 20, 30};
        System.out.println("Array sebelum reassignArray: " + Arrays.toString(anotherArray));
        reassignArray(anotherArray);
        System.out.println("Array setelah reassignArray: " + Arrays.toString(anotherArray));
        System.out.println("Reference asli tidak berubah karena reassignment hanya pada parameter lokal method.");

        // ===== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE =====
        System.out.println("\n=== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE ===");

        int[] numbers = {64, 34, 25, 12, 22, 11, 90};
        int[] sortedNumbers = sortArrayCopy(numbers);
        System.out.println("Original: " + Arrays.toString(numbers));
        System.out.println("Sorted copy: " + Arrays.toString(sortedNumbers));

        double[] stats = getArrayStats(numbers);
        System.out.printf("Min: %.2f, Max: %.2f, Avg: %.2f%n", stats[0], stats[1], stats[2]);

        int[] merged = mergeArrays(new int[]{1, 3, 5}, new int[]{2, 4, 6});
        System.out.println("Merged arrays: " + Arrays.toString(merged));

        // ===== VARIABLE ARGUMENTS (VARARGS) =====
        System.out.println("\n=== VARIABLE ARGUMENTS (VARARGS) ===");

        System.out.println("Sum 1,2,3: " + sum(1, 2, 3));
        System.out.println("Sum 10,20: " + sum(10, 20));
        printInfo("Values:", 5, 10, 15);

        // ===== METHOD CHAINING =====
        System.out.println("\n=== METHOD CHAINING ===");

        Calculator calc = new Calculator(10);
        double result = calc.add(5).multiply(2).subtract(3).getResult();
        System.out.println("Result after chaining: " + result);

        // ===== RECURSIVE METHODS =====
        System.out.println("\n=== RECURSIVE METHODS ===");

        System.out.println("Factorial 5: " + factorial(5));
        System.out.println("Fibonacci 7: " + fibonacci(7));
        int[] bsArray = {1, 3, 5, 7, 9, 11};
        int bsResult = binarySearchRecursive(bsArray, 7, 0, bsArray.length - 1);
        System.out.println("Binary search 7 found at index: " + bsResult);

        // ===== UTILITY STATIC METHODS =====
        System.out.println("\n=== UTILITY STATIC METHODS ===");

        System.out.println("2^10 = " + MathUtils.power(2, 10));
        System.out.println("Is 17 prime? " + MathUtils.isPrime(17));
        System.out.println("GCD 36 and 60: " + MathUtils.gcd(36, 60));

        System.out.println("Reverse 'hello': " + StringUtils.reverse("hello"));
        System.out.println("Is 'madam' palindrome? " + StringUtils.isPalindrome("madam"));
        System.out.println("Word count 'Hello world from Java': " + StringUtils.countWords("Hello world from Java"));

        int[][] matrix = {{1, 2}, {3, 4}, {5, 6}};
        ArrayUtils.printMatrix(matrix);

        int[] dupArray = {1, 2, 3, 2, 4, 1, 5};
        System.out.println("Duplicates: " + Arrays.toString(ArrayUtils.findDuplicates(dupArray)));

        System.out.println("Are arrays equal? " + ArrayUtils.areEqual(new int[]{1, 2, 3}, new int[]{1, 2, 3}));

        // ===== SKENARIO APLIKASI NYATA =====
        System.out.println("\n=== SKENARIO APLIKASI NYATA ===");
        // Latihan 12 & 13 bisa diisi nanti sesuai kebutuhan
    }

    // ===== METHOD OVERLOADING EXAMPLES =====

    public static int calculate(int a, int b) {
        // Penjumlahan dua integer
        return a + b;
    }

    public static double calculate(double a, double b) {
        // Penjumlahan dua double
        return a + b;
    }

    public static int calculate(int a, int b, int c) {
        // Penjumlahan tiga integer
        return a + b + c;
    }

    public static String calculate(String a, String b) {
        // Concatenation dua string
        return a + b;
    }

    public static void print(int value) {
        System.out.println("Integer: " + value);
    }

    public static void print(double value) {
        System.out.println("Double: " + value);
    }

    public static void print(String value) {
        System.out.println("String: \"" + value + "\"");
    }

    public static void print(int[] array) {
        System.out.println("Array: " + Arrays.toString(array));
    }

    // ===== STATIC VS INSTANCE METHODS =====

    public static int getCounter() {
        return counter;
    }

    public static void incrementCounter() {
        counter++;
    }

    public String getInstanceName() {
        return instanceName;
    }

    public void setInstanceName(String name) {
        this.instanceName = name;
    }

    public void displayInfo() {
        System.out.println("Instance name: " + instanceName + ", Counter: " + counter);
    }

    // ===== PASS BY VALUE DEMONSTRATIONS =====

    public static void modifyPrimitive(int number) {
        number = 100;
        System.out.println("Inside modifyPrimitive: " + number);
    }

    public static void modifyArray(int[] array) {
        if (array.length > 0) {
            array[0] = 999;
            System.out.println("Inside modifyArray: modified first element");
        }
    }

    public static void reassignArray(int[] array) {
        array = new int[]{7, 8, 9};
        System.out.println("Inside reassignArray: reassigned local reference");
    }

    // ===== ARRAY METHODS =====

    public static int[] sortArrayCopy(int[] original) {
        int[] copy = Arrays.copyOf(original, original.length);
        Arrays.sort(copy);
        return copy;
    }

    public static double[] getArrayStats(int[] array) {
        if (array == null || array.length == 0) return new double[]{0,0,0};
        int min = array[0], max = array[0], sum = 0;
        for (int val : array) {
            if (val < min) min = val;
            if (val > max) max = val;
            sum += val;
        }
        double avg = (double) sum / array.length;
        return new double[]{min, max, avg};
    }

    public static int[] mergeArrays(int[] array1, int[] array2) {
        int[] merged = new int[array1.length + array2.length];
        System.arraycopy(array1, 0, merged, 0, array1.length);
        System.arraycopy(array2, 0, merged, array1.length, array2.length);
        return merged;
    }

    // ===== VARIABLE ARGUMENTS (VARARGS) =====

    public static int sum(int... numbers) {
        int total = 0;
        for (int n : numbers) total += n;
        return total;
    }

    public static void printInfo(String title, int... values) {
        System.out.print(title + " ");
        for (int v : values) {
            System.out.print(v + " ");
        }
        System.out.println();
    }

    // ===== RECURSIVE METHODS =====

    public static long factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }

    public static int fibonacci(int n) {
        if (n <= 0) return 0;
        if (n == 1) return 1;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static int binarySearchRecursive(int[] array, int target, int left, int right) {
        if (left > right) return -1;
        int mid = (left + right) / 2;
        if (array[mid] == target) return mid;
        else if (array[mid] > target) return binarySearchRecursive(array, target, left, mid - 1);
        else return binarySearchRecursive(array, target, mid + 1, right);
    }

    // ===== UTILITY CLASSES (INNER STATIC CLASSES) =====

    public static class MathUtils {
        public static double power(double base, int exponent) {
            double result = 1.0;
            for (int i = 0; i < exponent; i++) {
                result *= base;
            }
            return result;
        }

        public static boolean isPrime(int number) {
            if (number <= 1) return false;
            for (int i = 2; i <= Math.sqrt(number); i++) {
                if (number % i == 0) return false;
            }
            return true;
        }

        public static int gcd(int a, int b) {
            if (b == 0) return a;
            return gcd(b, a % b);
        }
    }

    public static class StringUtils {
        public static String reverse(String str) {
            return new StringBuilder(str).reverse().toString();
        }

        public static boolean isPalindrome(String str) {
            String rev = reverse(str);
            return str.equalsIgnoreCase(rev);
        }

        public static int countWords(String str) {
            if (str == null || str.isEmpty()) return 0;
            String[] words = str.trim().split("\\s+");
            return words.length;
        }
    }

    public static class ArrayUtils {
        public static void printMatrix(int[][] matrix) {
            for (int[] row : matrix) {
                for (int val : row) {
                    System.out.print(val + "\t");
                }
                System.out.println();
            }
        }

        public static int[] findDuplicates(int[] array) {
            java.util.Set<Integer> seen = new java.util.HashSet<>();
            java.util.Set<Integer> duplicates = new java.util.HashSet<>();
            for (int val : array) {
                if (!seen.add(val)) duplicates.add(val);
            }
            int[] result = new int[duplicates.size()];
            int i = 0;
            for (int d : duplicates) {
                result[i++] = d;
            }
            return result;
        }

        public static boolean areEqual(int[] array1, int[] array2) {
            return Arrays.equals(array1, array2);
        }
    }

    // ===== METHOD CHAINING EXAMPLE =====

    public static class Calculator {
        private double value;

        public Calculator(double initial) {
            this.value = initial;
        }

        public Calculator add(double n) {
            this.value += n;
            return this;
        }

        public Calculator multiply(double n) {
            this.value *= n;
            return this;
        }

        public Calculator subtract(double n) {
            this.value -= n;
            return this;
        }

        public double getResult() {
            return value;
        }
    }
}
