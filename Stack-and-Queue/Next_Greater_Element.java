import java.util.ArrayList;
import java.util.Collections;
import java.util.Stack;

public class Next_Greater_Element {

    public int[] nextGreaterElement(int[] nums2) {
        ArrayList<Integer> list = new ArrayList<>();
        Stack<Integer> s = new Stack<>();

        for (int i = nums2.length - 1; i >= 0; i--) {
            if (s.isEmpty()) {
                list.add(-1);
            } else if (s.peek() > nums2[i]) {
                list.add(s.peek());
            } else {
                while (!s.isEmpty() && s.peek() <= nums2[i]) {
                    s.pop();
                }
                if (s.isEmpty()) {
                    list.add(-1);
                } else {
                    list.add(s.peek());
                }
            }
            s.push(nums2[i]);
        }

        // Reverse list since we built it backwards
        Collections.reverse(list);

        // Convert to array
        int[] res = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            res[i] = list.get(i);
        }

        return res;
    }

    // Driver code
    public static void main(String[] args) {
        Next_Greater_Element sol = new Next_Greater_Element();
        int[] nums2 = {1, 3, 4, 2};
        int[] result = sol.nextGreaterElement(nums2);

        for (int x : result) {
            System.out.print(x + " ");
        }
        // Output: [3, 4, -1, -1]
    }
}