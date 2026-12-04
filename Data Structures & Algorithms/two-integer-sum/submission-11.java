class Solution {
    public int[] twoSum(int[] nums, int target) {
      //Brute Force
    //   for(int i=0;i<nums.length;i++){
    //     for(int j=i+1;j<nums.length;j++){
    //        if(nums[i]+nums[j]==target){
    //         return new int[]{i, j};
    //        }
    //     }
    //   }
    //   return new int[]{-1, -1};
    // T.c O(n^2) and S.C O(1)

    //optimized
    Map<Integer, Integer> map = new HashMap<>();
    for(int i=0; i<nums.length;i++){
        if(map.containsKey(target-nums[i])){
            int value = map.get(target-nums[i]);
            return new int[]{value, i};
        }
        map.put(nums[i], i);
    }
    return new int[]{-1, -1};
    }
}
