class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // using maxheap
    //     Map<Integer, Integer> map = new HashMap<>();

    //     for(int num: nums){
    //         map.put(num, map.getOrDefault(num, 0)+1);
    //     }

    //     PriorityQueue<Map.Entry<Integer,Integer>> maxHeap = new PriorityQueue<>((a,b) ->(b.getValue() - a.getValue()));
       
    //    for(Map.Entry<Integer, Integer> ele: map.entrySet()){
    //     maxHeap.offer(ele);
    //    }

    //    int[] result = new int[k];

    //    for(int i=0;i<result.length;i++){
    //     result[i] = maxHeap.poll().getKey();
    //    }
    //    return result;
        // m - unique elements
       //T.C O(N+ mlogm)  S.C O(m)

    //using minheap
    // Map<Integer, Integer> map = new HashMap<>();

    // for(int num: nums){
    //     map.put(num, map.getOrDefault(num, 0)+1);
    // }

    // PriorityQueue<Map.Entry<Integer, Integer>> minHeap = new PriorityQueue<>((a,b)-> (a.getValue() - b.getValue()));
    
    // for(Map.Entry<Integer, Integer> ele: map.entrySet()){
    //     minHeap.offer(ele);

    //     if(minHeap.size()>k){
    //         minHeap.poll();
    //     }
    // }

    // int[] result = new int[k];

    // for(int i=0;i<result.length;i++){
    //     result[i] = minHeap.poll().getKey();
    // }
    // return result;

    //T.C O(N+ MlogK) and S.C O(M+K)
    //M - UniqueElement

    Map<Integer, Integer> map = new HashMap<>();

    for(int num: nums){
        map.put(num, map.getOrDefault(num, 0)+1);
    }
   
    List<Integer>[] buckets = new List[nums.length+1];

    for(Map.Entry<Integer, Integer> ele: map.entrySet()){
        int number = ele.getKey();
        int frequency = ele.getValue();

        if(buckets[frequency] == null){
            buckets[frequency] = new ArrayList<>();
        }

        buckets[frequency].add(number);
    }

    int i = 0;
    int[] result = new int[k];
    for(int freq = buckets.length-1; freq>=0 && i<k ;freq--){
        if(buckets[freq] != null){
            List<Integer> list = buckets[freq];
            int l = 0;
            while(l<list.size()){
                result[i++] = list.get(l++);
                if(i==k){
                    break;
                } 
            }
        }
    }
    return result;
    }
}
