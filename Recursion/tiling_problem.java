import java.util.*;
public class tiling_problem {
    public static int tiling(int n)//floor size is 2*n
    {
       //base case
       if(n==0 || n==1){
        return 1;
       }
       //for vertical ways
       int vertical_ways=tiling(n-1);
          //for horizontal ways
       int horizontal_ways=tiling(n-2);
          //for total ways
       int total_ways=vertical_ways + horizontal_ways;
       return total_ways;
    }
    public static void main(String[]args){
       System.out.println(tiling(4));
    }
}
