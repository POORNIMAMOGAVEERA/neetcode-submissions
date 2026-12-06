class Solution {
    public int subarraySum(int[] nums, int k) {
        //Brute Force
        int result = 0;
        for(int i=0;i<nums.length;i++){
            int count = 0;
            for(int j = i; j<nums.length; j++){
               count += nums[j];
               if(count==k) result++;
            }
        }
        return result;
    }
}