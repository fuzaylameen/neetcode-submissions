class Solution {
    public int arraySign(int[] nums) {
        int prod=1;
        for(int num : nums){
            prod*=num;
            if(prod==0) return 0;
            else if(prod>0) prod=1;
            else prod=-1;
        }
        return prod;
        
    }
}