package ArrayList;

import java.util.List;
import java.util.Arrays;

public class Solution {
    public static int maxCost(List<Integer> cost, List<String> labels, int dailyCount) {
        int totalCost = 0;  
        int count = 0;       
        int maxCost = 0;     

        for (int i = 0; i < cost.size(); i++) {
            totalCost += cost.get(i); 
            
            if (labels.get(i).equals("legal")) {  
                count++;
            }

            if (count == dailyCount) {  
                maxCost = Math.max(maxCost, totalCost);
                count = 0; 
                totalCost = 0;  
            }
        }

        return maxCost;  
    }

    public static void main(String[] args) {
        List<Integer> cost = Arrays.asList(2, 5, 3, 11, 1);
        List<String> labels = Arrays.asList("legal", "illegal", "legal", "legal", "illegal");
        int dailyCount = 2;

        System.out.println(maxCost(cost, labels, dailyCount));
    }
}