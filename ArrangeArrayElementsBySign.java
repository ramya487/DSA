// Given an array consisting of equal number of positive and negative integers, array them in the pattern pos, neg, pos, neg.. and so on.
// While preserving the relative order of the elements within their category
// Return the resulting array
// O(n) & O(1)
class Solution {
    public int[] rearrangeArray(int[] nums) {
        int currpidx = 0;
        int currnidx = 1;
        int n = nums.length;
        int[] result = new int[n];
        for (int i = 0; i<n; i++){
            int currele = nums[i];
            if (currele>0){
                result[currpidx] = currele;
                currpidx+=2;
            }else if (currele<0){
                result[currnidx] = currele;
                currnidx+=2;
            }
        }
        return result;
    }
}
