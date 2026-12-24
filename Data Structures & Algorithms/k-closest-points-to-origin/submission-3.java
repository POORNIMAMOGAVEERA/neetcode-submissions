class Solution {
    public int[][] kClosest(int[][] points, int k) {
        // PriorityQueue<int[]> heap = new PriorityQueue<>((a,b)-> Double.compare(Math.sqrt(Math.pow(a[0]-0,2)+Math.pow(a[1]-0,2)), Math.sqrt(Math.pow(b[0]-0,2)+Math.pow(b[1]-0,2))));/

        PriorityQueue<int[]> heap = new PriorityQueue<>((a,b)-> Integer.compare(a[0]*a[0]+a[1]*a[1], b[0]*b[0]+b[1]*b[1]));

        for(int i=0;i<points.length;i++){
            double distance = Math.sqrt(Math.pow(points[i][0]-0, 2) + Math.pow(points[i][1]-0, 2));
            heap.offer(new int[]{points[i][0], points[i][1]});
        }
        int i=0;
        int[][] result = new int[k][2];
        while(k>0){
            result[i++]=heap.poll();
            k--;
        }
        return result;
    }
}
