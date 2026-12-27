// O(n) & O(1)
// Find the leaders in an array. An element is defined as a leader if it is strictly greater than all the elements that appear to its right.
// Ensure that the leader array maintains the order of the elements from original array

import java.util.*;
class Main {
    public List<Integer> leaders(int[] nums) {
        int n = nums.length;
        int rmax = nums[n-1];
        List<Integer> ret = new ArrayList<Integer>();
        ret.add(rmax);
        for (int i = n-2; i>=0; i--){
            if (nums[i] > rmax){
                ret.add(nums[i]);
                rmax = nums[i];
            }
        }
        Collections.reverse(ret);
        return ret;
    }
    public static void main(String[] args) {
        System.out.println("Try clicking the Run button.");
        int[] nums = {-3,4,5,1,-4,-5};
        System.out.println(new Main().leaders(nums));
    }
}
