class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> list = new ArrayList<>();
        int n= strs.length;
        HashMap<HashMap,Integer> omap= new HashMap<>();
        for(int i=0; i<n; i++){
            HashMap<Character,Integer> map= new HashMap<>();
            for(char c:strs[i].toCharArray()){
                map.put(c,map.getOrDefault(c,0)+1);
            }
            if(!omap.containsKey(map)){
                list.add(new ArrayList<>(Arrays.asList(strs[i])));
                omap.put(map,list.size()-1);
            }
            else{
                int index=omap.get(map);
                list.get(index).add(strs[i]);
            }
           
        }
        return list;
    }
}
