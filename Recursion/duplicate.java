import java.util.*;
public class duplicate{
    public static void removeduplicates(String str, int idx, StringBuilder sb, boolean map[]){
        if(idx==str.length()){
            System.out.println(sb);
            return;
        }
        char currchar=str.charAt(idx);
        if(map[currchar-'a']==true){
            removeduplicates(str, idx+1, sb, map);
        }
        else{
            map[currchar-'a']=true;
            sb.append(currchar);
            removeduplicates(str,idx+1,sb,map);
        }

    }
     public static void main(String[] args){
        String str="aappnnallggee";
        removeduplicates(str,0,new StringBuilder(""),new boolean[26]);
    }
}
