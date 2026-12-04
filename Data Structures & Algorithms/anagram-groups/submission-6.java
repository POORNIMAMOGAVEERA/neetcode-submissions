class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
       Map<String, List<String>> map = new HashMap<>();
       for(String str: strs){
         char[] charArray = str.toCharArray();
         Arrays.sort(charArray);
         String sortedString  = new String(charArray);
         if(map.containsKey(sortedString)){
           List<String> val = map.get(sortedString);
           val.add(str); 
           map.put(sortedString, val);
         }else{
            map.put(sortedString, new ArrayList<>(List.of(str)));
         }
       }
       List<List<String>> result = new ArrayList<>();
       for(List<String> value: map.values()){
          result.add(value);
       }
       return result;
    }
}
