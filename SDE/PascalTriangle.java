package SDE;

public class PascalTriangle {

    public static void main(String[] args) {
        int n = 5; // Row number (0-based)
        int r = 2; // Index in the row

        long element = NcR(n, r);
        System.out.println("Element at index " + r + " in row " + n + " is: " + element);
       
    }

    public static long NcR(int n, int r) {
        long res = 1;
        for (int i = 0; i < r; i++) {
            res *= (n - i);
            res /= (i + 1);
        }
        return res;
    }
}