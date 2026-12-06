class Solution {
    public int lengthOfLongestSubstring(String s) {
        // int maxLength = 0;
        // for(int i=0;i<s.length();i++){
        //     Set<Character> set = new HashSet<>();
        //     for(int j=i;j<s.length();j++){
        //         if(set.contains(s.charAt(j))){
        //           break;
        //         }
        //         set.add(s.charAt(j));
        //         maxLength = set.size()>maxLength? set.size():maxLength;
        //     }
        // }
        // return maxLength;
        // //T.c O(n^2) S.C O(min(N, set character size))
    
    //Optimized Slidingwindow + HashSet
    int left = 0, right =0, maxLength=0;
    Set<Character> set = new HashSet<>();
    for(Character ele: s.toCharArray()){
       while(set.contains(ele)){
         set.remove(s.charAt(left));
         left++;
       }
       set.add(ele);
       maxLength = set.size()> maxLength? set.size(): maxLength;
    }
return maxLength;
    }
}
