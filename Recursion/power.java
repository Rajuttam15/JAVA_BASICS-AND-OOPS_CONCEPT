import java.util.*;
public class power {   //O(logn)
    public static int optimizedpower(int x,int n){
        if(n==0){
            return 1;
        }
        //n is even
        int halfpowersq=optimizedpower(x, n/2);
        int halfpower=halfpowersq*halfpowersq;
        //n is odd
        if(n%2!=0){
            halfpower*=x;
        }
        return halfpower;

    }
    public static void main(String[] args){
        int x=3;
        int n=10;
        System.out.println(optimizedpower(x, n));
    }
}
