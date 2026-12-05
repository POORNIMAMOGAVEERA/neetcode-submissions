class Solution {
    public int[] topKFrequent(int[] nums, int k) {
    //   Map<Integer, Integer> map = new HashMap<>();

    //   for(int i=0;i<nums.length;i++){
    //     map.put(nums[i], map.getOrDefault(nums[i], 0)+1);
    //   }

    //   List<Map.Entry<Integer, Integer>> entries = new ArrayList<>(map.entrySet());
    //   entries.sort(Map.Entry.comparingByValue(Comparator.reverseOrder()));

    //   int[] result = new int[k];
    //   for(int i=0;i<k;i++){
    //      result[i]=entries.get(i).getKey();
    //   }
    //   return result;
    // T.C O(N + MLogM)  S.C O(M)

    // Optimized Bucket sort
    Map<Integer, Integer> map = new HashMap<>();
    for(int num: nums){
       map.put(num, map.getOrDefault(num, 0)+1);
    }
    List<Integer>[] bucket = new ArrayList[nums.length+1];
    
    for(Map.Entry<Integer, Integer> entrie : map.entrySet()){
        int freq = entrie.getValue();
        int key = entrie.getKey();
        if(bucket[freq] == null){
            bucket[freq] =new ArrayList<>();
        }
        bucket[freq].add(key);
    }
    int[] result = new int[k];
    int index=0;
    for(int freq=bucket.length-1; freq>=0  && index<k; freq--){
        if(bucket[freq]!=null){
           for(int num: bucket[freq]){
              result[index++]=num;
              if(index==k) break;
           }
        }
    }
    return result;
    }
}
