// O(n) & O(1)
// Boyer moore voting algo to find the majority element, the element that appears more than n/2 times, when the array is not sorted
class Solution {
    public int majorityElement(int[] nums) {
        int candidate = 0;
        int balance = 0;
        for (int i = 0; i<nums.length; i++){
            if (balance == 0){
                candidate = nums[i];
            }
            if (candidate == nums[i]) balance++;
            else if (candidate != nums[i]) balance--;
        }
        return candidate;
    }
}
