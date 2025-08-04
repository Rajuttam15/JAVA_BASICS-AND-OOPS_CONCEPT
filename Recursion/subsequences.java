import java.util.*;

public class subsequences {
    public static void main(String[] args) {
        int[] arr = {3, 1, 2};
        int n = arr.length;
        List<Integer> list = new ArrayList<>();
        subsequence(0, list, arr, n);
    }

    public static void subsequence(int index, List<Integer> list, int[] arr, int n) {
        // Base case: end of array reached
        if (index == n) {
            System.out.println(list); // This will print [] for empty subsequence too
            return;
        }

        // Take (pick) the current element
        list.add(arr[index]);
        subsequence(index + 1, list, arr, n);

        // Not take (backtrack)
        list.remove(list.size() - 1); // Important: remove the last added element
        subsequence(index + 1, list, arr, n);
    }
}