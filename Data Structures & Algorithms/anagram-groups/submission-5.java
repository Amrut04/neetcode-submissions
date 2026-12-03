class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> maps = new HashMap<>();
        
        for(int i=0;i<strs.length;i++){
            String a = strs[i];
            char[] b = a.toCharArray();
            Arrays.sort(b);
            String c = new String(b);

            maps.putIfAbsent(c,new ArrayList<>());
            maps.get(c).add(a); 
        }
        return new ArrayList<>(maps.values());
    }
}
