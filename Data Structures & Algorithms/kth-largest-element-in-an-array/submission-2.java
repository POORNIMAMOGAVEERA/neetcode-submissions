class Solution {
    public int findKthLargest(int[] nums, int k) {
        // PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        // int i=0;
        // while(i<nums.length){
        //     minHeap.offer(nums[i]);
        //     if(minHeap.size()>k){
        //         minHeap.poll();
        //     }
        //     i++;
        // }
        // return minHeap.peek();

        //T.C O(Nlogk) and S.c O(K)

        //MaxHeap
        PriorityQueue<Integer> maxPq = new PriorityQueue<>(Collections.reverseOrder());

    for(int num: nums){
        maxPq.offer(num);
    }
    for(int i=0;i<k-1;i++){
        maxPq.poll();
    }

    return maxPq.peek();
    //T.C O(NlogN) and S.C O(N)
    }
}
