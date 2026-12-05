class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxLength = 0;
        if(s.length()==1) return 1;
        for(int i=0;i<s.length();i++){
            Set<Character> set = new HashSet<>();
            for(int j=i;j<s.length();j++){
                if(set.contains(s.charAt(j))){
                  break;
                }
                set.add(s.charAt(j));
                maxLength = set.size()>maxLength? set.size():maxLength;
            }
        }
        return maxLength;
    }
}
