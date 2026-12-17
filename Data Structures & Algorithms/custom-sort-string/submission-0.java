class Solution {
    public String customSortString(String order, String s) {
        HashMap<Character,Integer> map= new HashMap<>();
        for(char c: s.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }

        StringBuilder sb= new StringBuilder("");
        for(char c: order.toCharArray()){
            if(!map.containsKey(c)) continue;
            else{
                while(map.get(c)>0){
                    sb.append(c);
                    map.put(c,map.get(c)-1);
                }
                map.remove(c);
            }
        }

        for(char c: s.toCharArray()){
            if(map.containsKey(c)) sb.append(c);
        }

        return sb.toString();
    }
}