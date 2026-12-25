class Solution {
    public boolean isArraySpecial(int[] nums) {
        for(int i=0; i<nums.length-1; i++){
            int pair=nums[i]+nums[i+1];
            if(pair%2==0) return false;
        }
        return true;
    }
}