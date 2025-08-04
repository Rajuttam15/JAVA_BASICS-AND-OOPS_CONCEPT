public class Naturalsum {
    public static int natural_sum(int num){
        if(num==1){
            return 1;
        }
        int sum=natural_sum(num-1);
        int total_sum=num+sum;
        return total_sum;
    }
    public static void main(String[] args){
        int num=10;
        System.out.println(natural_sum(num));

    }
}
