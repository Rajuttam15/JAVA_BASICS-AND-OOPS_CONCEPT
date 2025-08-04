public class Lastoccurance {
    public static int lastoccur(int n[],int key,int i){
        if(i==n.length){
            return -1;
        }
       int isFound= lastoccur(n,key,i+1);
       if(isFound==-1 && n[i]==key){
        return i;
       }
      return isFound;
       
       
    }
    public static void main(String[] args) {
        int a[]={2,4,5,5,6,7,4,8};
        System.out.println(lastoccur(a,6,1));
    }
}