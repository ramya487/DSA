// O(n) & O(1)
import java.util.ArrayList;
class Solution {
    public int[] intersectionArray(int[] nums1, int[] nums2) {
        ArrayList<Integer> lst = new ArrayList<>();
        int left = 0;
        int right = 0;
        while (left<nums1.length && right<nums2.length){
            if (nums1[left] == nums2[right]){
                lst.add(nums1[left]);
                left++;
                right++;
            }else if(nums1[left]<nums2[right]){
                left++;
            }else{
                right++;
            }
        }
        int[] ret = new int[lst.size()];
        for (int i = 0; i<lst.size(); i++){
            ret[i] = lst.get(i);
        }
        return ret;
    }
}
