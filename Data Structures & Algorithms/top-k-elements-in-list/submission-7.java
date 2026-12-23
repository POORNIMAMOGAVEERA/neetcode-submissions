class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();

        for(int num: nums){
            map.put(num, map.getOrDefault(num, 0)+1);
        }

        PriorityQueue<Map.Entry<Integer,Integer>> maxHeap = new PriorityQueue<>((a,b) ->(b.getValue() - a.getValue()));
       
       for(Map.Entry<Integer, Integer> ele: map.entrySet()){
        maxHeap.offer(ele);
       }

       int[] result = new int[k];

       for(int i=0;i<result.length;i++){
        result[i] = maxHeap.poll().getKey();
       }
       return result;

    }
}
