package SDE;

import java.util.ArrayList;

public class permutation {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3};
        permutation perm = new permutation();
        ArrayList<ArrayList<Integer>> result = perm.permute(nums);
        System.out.println(result);

    }
    // This function generates all permutations of the input array `nums`.

    public ArrayList<ArrayList<Integer>>permute(int[] nums) {
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();
        boolean[] visited = new boolean[nums.length];
        ArrayList<Integer> current = new ArrayList<>();
        backtrack(nums, visited, current, result);
        return result;
    }
    // This is a helper function that uses backtracking to generate permutations.
    // It explores all possible arrangements of the elements in `nums`.
    private void backtrack(int[] nums, boolean[] visited, ArrayList<Integer>current, ArrayList<ArrayList<Integer>> result) {
        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (!visited[i]) {
                visited[i] = true;
                current.add(nums[i]);
                backtrack(nums, visited, current, result);
                current.remove(current.size() - 1);
                visited[i] = false;
            }
        }
    }
}
