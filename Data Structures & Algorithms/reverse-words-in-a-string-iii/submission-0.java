class Solution {
    public String reverseWords(String s) {
        String arr[] = s.split(" ");
        for(int i=0; i<arr.length; i++){
            String rev= new StringBuilder(arr[i]).reverse().toString();
            arr[i]=rev;
        }
        StringBuilder res= new StringBuilder("");
        for(int i=0; i<arr.length; i++){
            res.append(arr[i]);
            if(i!=arr.length-1) res.append(" ");
        }
        return res.toString();
    }
}
