class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        // Brute Force
    //    Map<String, List<String>> map = new HashMap<>();
    //    for(String str: strs){
    //      char[] charArray = str.toCharArray();
    //      Arrays.sort(charArray);
    //      String sortedString  = new String(charArray);
    //      map.computeIfAbsent(sortedString, k -> new ArrayList<>()).add(str);
    //    }
      
    //    return new ArrayList<>(map.values());
       //T.C O(N * KlogK) S.C O(N * K)

       //Optimized
       Map<String, List<String>> map = new HashMap<>();

       for(String str: strs){
        int[] freq = new int[26];
        for(char ch: str.toCharArray()){
            freq[ch - 'a']++;
        }
        StringBuilder key = new StringBuilder();

        for(int count: freq){
            key.append("#").append(count);
        }
        map.computeIfAbsent(key.toString(), k -> new ArrayList<>()).add(str);
       }
       return new ArrayList<>(map.values());
    }

    //T.C O(N*K)  S.C O(N)
}
