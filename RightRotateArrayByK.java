// O(n-k) + O(k) + O(n) = O(2n) = O(n) & O(1)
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
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        if (n<=1){
            return;
        }
        k = k%n;
        if (k == 0){
            return;
        }
        reverseArray(nums, 0, n-k-1);
        reverseArray(nums, n-k, n-1);
        reverseArray(nums, 0, n-1);
    }
}
