class Solution {
    public int longestConsecutive(int[] nums) {
        // HashSet<Integer> set = new HashSet<>();
        // int maxCount = 0;
        // for(int i=0;i<nums.length;i++){
        //     set.add(nums[i]);
        // }

        // for(int num: nums){
        //     int count  = 0;
        //     int value = num;
        //     while(set.contains(value)){
        //         count++;
        //         value++;
        //     }
        //     maxCount = Math.max(count, maxCount);
        // }
        // return maxCount;
        //Brute force T.C O(n^2) s.c O(n)

        //Optimized
        HashSet<Integer> set = new HashSet<>();
        for(int i=0;i<nums.length;i++){
          set.add(nums[i]);
        }
        int maxLength = 0;
        for(int num: set){
            if(!set.contains(num-1)){
               int count=1;
               while(set.contains(++num)){
                 count++;
               }
               maxLength = Math.max(count, maxLength);
            }
        }
        return maxLength;
        //T.C O(n) and S.C O(n)
    }
}
