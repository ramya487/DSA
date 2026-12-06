// Given an integer array, left rotate the array by k places
// Brute force - not recommended since quadratic time it takes
// O(n*k) O(1)

class Solution {
    public void rotateArray(int[] nums, int k) {
        if (nums.length<=1){
            return;
        }
        int first;
        k = k%nums.length;
        for (int i = 0; i<k; i++){
            first = nums[0];
            for (int j = 0; j<nums.length-1; j++){
                nums[j] = nums[j+1];
            }
            nums[nums.length-1] = first;
        }
    }
}


// Optimal approach - reversal of array in parts
// O(k) + O(n-k) + O(n) = O(2n) = O(n) & O(1)
class Solution {
    public void reverseArray(int[] nums, int left, int right){
        while (left<right){
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
    }
    public void rotateArray(int[] nums, int k) {
        int n = nums.length;
        if (n<=1){
            return;
        }
        k = k%n;
        if (k == 0){
            return;
        }
        reverseArray(nums, 0, k-1);
        reverseArray(nums, k, n-1);
        reverseArray(nums, 0, n-1);
    }
}
