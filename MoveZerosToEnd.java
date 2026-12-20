// Given an array, move all the zeros to the end, while maintaining the order of other elements
// O(n) & O(1)
class Solution {
    public void moveZeroes(int[] nums) {
        int current = 0;
        int find = 0;
        while (find < nums.length) {
            if (nums[find] != 0) {
                nums[current] = nums[find];
                current++;
            }
            find++;
        }
        while (current < nums.length) {
            nums[current] = 0;
            current++;
        }
    }
}

// Cleaner soln
// O(n) & O(1)
class Solution {
    public void moveZeroes(int[] nums) {
        int rep = 0;
        int curr = 0;
        while (curr<nums.length){
            if (nums[curr] != 0){
                int temp = nums[curr];
                nums[curr] = 0;
                nums[rep] = temp;
                rep++;
            }
            curr++;
        }
    }
}
