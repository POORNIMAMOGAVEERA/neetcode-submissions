class Solution {
    public int subarraySum(int[] nums, int k) {
       //Brute Force approach
    //    int result = 0;
    //    for(int i=0;i<nums.length;i++){
    //     int sum = 0;
    //     for(int j=i;j<nums.length;j++){
    //         sum+=nums[j];
    //         if(sum == k){
    //          result++;
    //         }
    //     }
    //    }
    //    return result;
     //T.c O(n^2) and s.c O(1)

    // Optimized code
    Map<Integer, Integer> map = new HashMap<>();
    int prefix = 0, result = 0;
    for(int i=0;i<nums.length;i++){
        prefix+=nums[i];

        if(prefix==k){
          result++;
        }

        if(map.containsKey(prefix-k)){
            result += map.get(prefix-k);
        }
        map.put(prefix, map.getOrDefault(prefix, 0)+1);
    }
    return result;
    }

}