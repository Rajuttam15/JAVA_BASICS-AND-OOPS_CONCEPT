package patterns;

public class pattern2 {
    public static void pattern(int n){
        for(int i=1;i<=5;i++){
            for(int j=1;j<=n-i+1;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        pattern(5);
    }
}