class Solution {
    public String largestOddNumber(String num) {
        int n=num.length();
        int x=-1;
        for(int i=n-1; i>=0; i--){
            int y=num.charAt(i)-'0';
            if(y%2!=0){
                x=i;
                break;
            }
        }
        if(x==-1) return "";
        return num.substring(0,x+1);

    }
}
