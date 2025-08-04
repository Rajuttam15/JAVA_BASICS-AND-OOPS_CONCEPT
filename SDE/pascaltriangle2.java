package SDE;

public class pascaltriangle2 {
    public static void main(String[] args) {
        int n = 6; 
        row(n);
    }


    // Function to print the nth row of Pascal's Triangle
    public static void row(int n) {
        int ans = 1;
        System.out.print(ans + " "); 
        for(int i = 1; i < n; i++) {
            ans = (ans * (n - i))/(i);
            System.out.print(ans + " ");
        }
        System.out.println(); 
    }
}
//