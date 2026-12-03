class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> maps = new HashMap<>();

        for(int i=0;i<strs.length;i++){
            String a = strs[i];
            char[] aArray = a.toCharArray();
            Arrays.sort(aArray);
            String key = new String(aArray);
            maps.putIfAbsent(key,new ArrayList<>());
            maps.get(key).add(a);
        }
        return new ArrayList<>(maps.values());
    }
}
