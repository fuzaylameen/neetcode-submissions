class Solution {
    public void sortColors(int[] nums) {
        int l=0;
        for(int r=0; r<nums.length; r++){
            if(nums[r]==0){
                nums[r]=nums[l];
                nums[l]=0;
                l++;
            }
        }
        for(int r=0; r<nums.length; r++){
            if(nums[r]==1){
                nums[r]=nums[l];
                nums[l]=1;
                l++;
            }
        }

    }
}