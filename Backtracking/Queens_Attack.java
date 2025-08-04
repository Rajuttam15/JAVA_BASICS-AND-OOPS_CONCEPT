package Backtracking;

import java.util.HashSet;
import java.util.Scanner;

public class Queens_Attack {
    public static int queensAttack(int n, int k, int row, int col, int[][] obstacles) {
        int left = col - 1;
        int right = n - col;
        int up = n - row;
        int down = row - 1;
        int topLeft = Math.min(up, left);
        int topRight = Math.min(up, right);
        int bottomLeft = Math.min(down, left);
        int bottomRight = Math.min(down, right);

        HashSet<String> obs = new HashSet<>();
        for (int[] obstacle : obstacles) {  
            obs.add(obstacle[0] + "," + obstacle[1]);  
        }

        for (int i = 1; i <= n; i++) {  
            if (obs.contains((row - i) + "," + col)) {  
                up = i - 1;  
                break;  
            }  
            if (obs.contains((row + i) + "," + col)) {  
                down = i - 1;  
                break;  
            }  
            if (obs.contains(row + "," + (col - i))) {  
                left = i - 1;  
                break;  
            }  
            if (obs.contains(row + "," + (col + i))) {  
                right = i - 1;  
                break;  
            }  
            if (obs.contains((row - i) + "," + (col - i))) {  
                topLeft = i - 1;  
                break;  
            }  
            if (obs.contains((row - i) + "," + (col + i))) {  
                topRight = i - 1;  
                break;  
            }  
            if (obs.contains((row + i) + "," + (col - i))) {  
                bottomLeft = i - 1;  
                break;  
            }  
            if (obs.contains((row + i) + "," + (col + i))) {  
                bottomRight = i - 1;  
                break;  
            }  
        }

        return left + right + up + down + topLeft + topRight + bottomLeft + bottomRight;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int row = sc.nextInt();
        int col = sc.nextInt();
        
        int[][] obstacles = new int[k][2];
        for (int i = 0; i < k; i++) {
            obstacles[i][0] = sc.nextInt();
            obstacles[i][1] = sc.nextInt();
        }
        
        System.out.println(queensAttack(n, k, row, col, obstacles));
    }
}