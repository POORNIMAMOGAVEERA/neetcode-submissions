class Solution {
    public int[][] merge(int[][] intervals) {
      Arrays.sort(intervals, ((a, b)-> a[0] - b[0]));

    List<int[]> result = new ArrayList<>();
    int k=0;
    result.add(intervals[0]);
    for(int i=1; i<intervals.length;i++){
        int[] interval = intervals[i];
        int start = interval[0];
        int end = interval[1];
        if(start<= result.get(k)[1]){
          result.get(k)[0] = Math.min(start,result.get(k)[0]);
          result.get(k)[1] = Math.max(end, result.get(k)[1]);
        }else{
            result.add(new int[]{start, end});
            k++;
        }
    }
    return result.toArray(new int[result.size()][]);    
    }
}
