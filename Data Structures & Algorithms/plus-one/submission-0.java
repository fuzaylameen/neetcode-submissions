class Solution {
    public int[] plusOne(int[] digits) {
        int n= digits.length;
        int carry=0;
        for(int i=n-1; i>=0; i--){
            int sum=carry + digits[i];
            if(i==n-1) sum++;
            carry=sum/10;
            digits[i]=sum%10;
        }
        if(carry==0) return digits;
        return isCarry(digits,carry);
    }
    
    public int[] isCarry(int []digits,int carry){
        int n=digits.length+1;
        int res[]= new int[n];
        for(int i=n-1; i>=1;i--){
            res[i]=digits[i-1];
        }
        res[0]=carry;
        return res;
    }
}