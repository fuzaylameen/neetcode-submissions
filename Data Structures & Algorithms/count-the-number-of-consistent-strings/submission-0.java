class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
        HashSet<Character> set= new HashSet<>();
        for(int i=0; i<allowed.length(); i++){
            set.add(allowed.charAt(i));
        }
        
        int count =0;
        for(String s: words){
            boolean flag=true;
            for(char c: s.toCharArray()){
                if(!set.contains(c)){
                    flag=false;
                    break;
                }
            }
            if(flag) count++;
        }

        return count;
    }
}