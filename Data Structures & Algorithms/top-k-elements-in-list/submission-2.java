class Solution {
    public int[] topKFrequent(int[] nums, int k) {
      Map<Integer, Integer> map = new HashMap<>();

      for(int i=0;i<nums.length;i++){
        map.put(nums[i], map.getOrDefault(nums[i], 0)+1);
      }

      Map<Integer, Integer> sortedMap = map.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder())).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1,e2)->e1, LinkedHashMap::new));

      int[] result = new int[k];
      int j=0;
      for(int val: sortedMap.keySet()){
         if(j==k){
           break; 
         }
         result[j]=val;
         j++;
      }
      return result;
    }
}
