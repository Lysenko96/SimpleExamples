package net.pack.leetcodestyle.alternatingsum;

public class Solution {

    public static void main(String[] args) {
        Solution s = new Solution();
        s.alternatingSum(new int[]{1,3,5,7});
        s.alternatingSum(new int[]{100});
        s.alternatingSum(new int[]{5,4,7,6});
    }

    public int alternatingSum(int[] nums) {
        int result = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i % 2 == 0) {
                result += nums[i];
            } else {
                result -= nums[i];
            }
        }
        return result;
    }
}
