

public class incnum { 
    public static void increasing(int n){
          if(n==1){
            System.out.println("false");
            return;
          }
          increasing(n-1);
    }
    public static void main(String args[]){
        int n=10;
        increasing(n);
    }
}
