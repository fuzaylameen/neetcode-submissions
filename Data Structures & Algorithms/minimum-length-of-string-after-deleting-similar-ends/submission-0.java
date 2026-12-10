class Solution {
    public int minimumLength(String s) {
        int n=s.length();
        int l=0,r=n-1;
        while(l<r){
            if(s.charAt(l)!=s.charAt(r)) break;
            while(s.charAt(l)==s.charAt(l+1) && l+1!=r) l++;
            while(s.charAt(r)==s.charAt(r-1) && l+1!=r) r--;
            l++;
            r--;
        }
        return r-l+1;
    }
}
