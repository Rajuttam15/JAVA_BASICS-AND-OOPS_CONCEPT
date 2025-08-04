import java.util.*;


public class compression {
    public static String compression1(String str){
        StringBuilder sb=new StringBuilder("");
        sb.append(str.charAt(0));
        for(int i=0;i<str.length();i++){
            Integer count=0;
            while(i<str.length()-1 && str.charAt(i)==str.charAt(i+1)){
                count++;
                i++;
            }
            sb.append(str.charAt(i));
            if(count>1){
                sb.append(count);

            }

            
        }
        return sb.toString();

    }
    public static void main(String args[]){
         String str="aaabbbbcccddd";
         System.out.println(compression1(str));
    }
    
}
