class Solution {
    public int kthSmallest(int[][] matrix, int k) {
     
     PriorityQueue<Integer> minHeap = new PriorityQueue<>((a,b)->Integer.compare(b,a));

    for(int i=0;i<matrix.length;i++){
        for(int j=0;j<matrix[0].length;j++){
            minHeap.offer(matrix[i][j]);
            if(minHeap.size()>k){
                minHeap.poll();
            }
        }
    }
    return minHeap.peek();
    }
}
