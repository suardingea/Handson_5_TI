import java.util.Arrays;

public class MethodsAdvancedPractice {

    private static int counter = 0;
    private String instanceName;

    public MethodsAdvancedPractice(String name) {
        this.instanceName = name;
        counter++;
    }

    public static void main(String[] args) {
        System.out.println("=== METHOD SIGNATURE DAN DECLARATION ===");
        System.out.println(calculate(5, 10));
        System.out.println(calculate(3.5, 2.5));
        System.out.println(calculate(1,2,3));
        System.out.println(calculate("Hello", "World"));

        System.out.println("\n=== METHOD OVERLOADING ===");
        print(100);
        print(3.1415);
        print("Overloading Demo");
        print(new int[]{1,2,3,4});

        System.out.println("\n=== STATIC VS INSTANCE METHODS ===");
        System.out.println("Counter: " + getCounter());
        incrementCounter();
        MethodsAdvancedPractice obj = new MethodsAdvancedPractice("Instance1");
        obj.displayInfo();

        System.out.println("\n=== PASS BY VALUE - PRIMITIVES ===");
        int originalNumber = 10;
        System.out.println("Before: " + originalNumber);
        modifyPrimitive(originalNumber);
        System.out.println("After: " + originalNumber);

        System.out.println("\n=== PASS BY VALUE OF REFERENCE - OBJECTS ===");
        int[] originalArray = {1,2,3,4,5};
        System.out.println("Before: " + Arrays.toString(originalArray));
        modifyArray(originalArray);
        System.out.println("After modifyArray: " + Arrays.toString(originalArray));

        int[] anotherArray = {10,20,30};
        System.out.println("Before reassign: " + Arrays.toString(anotherArray));
        reassignArray(anotherArray);
        System.out.println("After reassign: " + Arrays.toString(anotherArray));

        System.out.println("\n=== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE ===");
        int[] numbers = {64,34,25,12,22,11,90};
        System.out.println("Sorted copy: " + Arrays.toString(sortArrayCopy(numbers)));
        System.out.println("Stats (min,max,avg): " + Arrays.toString(getArrayStats(numbers)));
        int[] merged = mergeArrays(new int[]{1,2}, new int[]{3,4,5});
        System.out.println("Merged array: " + Arrays.toString(merged));

        System.out.println("\n=== VARIABLE ARGUMENTS (VARARGS) ===");
        System.out.println("Sum 1,2,3: " + sum(1,2,3));
        System.out.println("Sum 5,10: " + sum(5,10));
        printInfo("Numbers", 10,20,30);

        System.out.println("\n=== METHOD CHAINING ===");
        Calculator calc = new Calculator(5);
        double result = calc.add(10).multiply(2).subtract(5).getResult();
        System.out.println("Chained result: " + result);

        System.out.println("\n=== RECURSIVE METHODS ===");
        System.out.println("Factorial 5: " + factorial(5));
        System.out.println("Fibonacci 7: " + fibonacci(7));
        int[] sortedArr = {1,3,5,7,9};
        System.out.println("Binary search 5: " + binarySearchRecursive(sortedArr, 5,0,sortedArr.length-1));

        System.out.println("\n=== UTILITY STATIC METHODS ===");
        System.out.println("2^3 = " + MathUtils.power(2,3));
        System.out.println("Is 17 prime? " + MathUtils.isPrime(17));
        System.out.println("GCD 24 & 36 = " + MathUtils.gcd(24,36));

        System.out.println("Reverse 'hello': " + StringUtils.reverse("hello"));
        System.out.println("Is 'madam' palindrome? " + StringUtils.isPalindrome("madam"));
        System.out.println("Word count: " + StringUtils.countWords("This is a test"));

        int[][] matrix = {{1,2,3},{4,5,6}};
        ArrayUtils.printMatrix(matrix);
        System.out.println("Duplicates: " + Arrays.toString(ArrayUtils.findDuplicates(new int[]{1,2,2,3,3,3})));
        System.out.println("Arrays equal? " + ArrayUtils.areEqual(new int[]{1,2,3}, new int[]{1,2,3}));
    }

    // ===== METHOD OVERLOADING =====
    public static int calculate(int a, int b){ return a+b; }
    public static double calculate(double a, double b){ return a+b; }
    public static int calculate(int a,int b,int c){ return a+b+c; }
    public static String calculate(String a, String b){ return a+b; }

    public static void print(int value){ System.out.println("Int: " + value); }
    public static void print(double value){ System.out.println("Double: " + value); }
    public static void print(String value){ System.out.println("String: " + value); }
    public static void print(int[] array){ System.out.println("Array: " + Arrays.toString(array)); }

    // ===== STATIC VS INSTANCE =====
    public static int getCounter(){ return counter; }
    public static void incrementCounter(){ counter++; }
    public String getInstanceName(){ return instanceName; }
    public void setInstanceName(String name){ this.instanceName = name; }
    public void displayInfo(){
        System.out.println("Instance: " + instanceName + ", Counter: " + counter);
    }

    // ===== PASS BY VALUE =====
    public static void modifyPrimitive(int number){
        number += 100;
        System.out.println("Inside modifyPrimitive: " + number);
    }
    public static void modifyArray(int[] array){
        for(int i=0;i<array.length;i++) array[i] += 10;
    }
    public static void reassignArray(int[] array){
        array = new int[]{100,200,300};
        System.out.println("Inside reassignArray: " + Arrays.toString(array));
    }

    // ===== ARRAY METHODS =====
    public static int[] sortArrayCopy(int[] original){
        int[] copy = Arrays.copyOf(original, original.length);
        Arrays.sort(copy);
        return copy;
    }
    public static double[] getArrayStats(int[] array){
        int min=array[0], max=array[0]; double sum=0;
        for(int n: array){ if(n<min) min=n; if(n>max) max=n; sum+=n; }
        return new double[]{min,max,sum/array.length};
    }
    public static int[] mergeArrays(int[] a1, int[] a2){
        int[] merged = Arrays.copyOf(a1,a1.length + a2.length);
        System.arraycopy(a2,0,merged,a1.length,a2.length);
        return merged;
    }

    // ===== VARARGS =====
    public static int sum(int... numbers){
        int total=0; for(int n:numbers) total+=n; return total;
    }
    public static void printInfo(String title,int... values){
        System.out.println(title + ": " + Arrays.toString(values));
    }

    // ===== RECURSIVE METHODS =====
    public static long factorial(int n){ return (n<=1)?1:n*factorial(n-1); }
    public static int fibonacci(int n){ return (n<=1)?n:fibonacci(n-1)+fibonacci(n-2); }
    public static int binarySearchRecursive(int[] array,int target,int left,int right){
        if(left>right) return -1;
        int mid = left + (right-left)/2;
        if(array[mid]==target) return mid;
        else if(array[mid]<target) return binarySearchRecursive(array,target,mid+1,right);
        else return binarySearchRecursive(array,target,left,mid-1);
    }

    // ===== UTILITY CLASSES =====
    public static class MathUtils{
        public static double power(double base,int exp){ return Math.pow(base,exp); }
        public static boolean isPrime(int n){
            if(n<2) return false;
            for(int i=2;i<=Math.sqrt(n);i++) if(n%i==0) return false;
            return true;
        }
        public static int gcd(int a,int b){ return (b==0)?a:gcd(b,a%b); }
    }

    public static class StringUtils{
        public static String reverse(String str){ return new StringBuilder(str).reverse().toString(); }
        public static boolean isPalindrome(String str){ return str.equals(reverse(str)); }
        public static int countWords(String str){ return str.trim().split("\\s+").length; }
    }

    public static class ArrayUtils{
        public static void printMatrix(int[][] matrix){
            for(int[] row: matrix) System.out.println(Arrays.toString(row));
        }
        public static int[] findDuplicates(int[] array){
            java.util.ArrayList<Integer> list = new java.util.ArrayList<>();
            for(int i=0;i<array.length;i++)
                for(int j=i+1;j<array.length;j++)
                    if(array[i]==array[j] && !list.contains(array[i])) list.add(array[i]);
            return list.stream().mapToInt(Integer::intValue).toArray();
        }
        public static boolean areEqual(int[] a1,int[] a2){ return Arrays.equals(a1,a2); }
    }

    // ===== METHOD CHAINING =====
    public static class Calculator{
        private double value;
        public Calculator(double initial){ value=initial; }
        public Calculator add(double n){ value+=n; return this; }
        public Calculator multiply(double n){ value*=n; return this; }
        public Calculator subtract(double n){ value-=n; return this; }
        public double getResult(){ return value; }
    }
}
