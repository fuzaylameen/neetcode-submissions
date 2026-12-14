class Solution {
    public int[] resultsArray(int[] nums, int k) {
        int n= nums.length;
        if (k==1) return nums;
        
        int size=n-k+1;
        int results[] = new int[size];
        
        int l=0;
        int check=-1;
        for(int r=1; r<n; r++){
            if(nums[r]!=nums[r-1]+1) check=r-1;

            if(r-l+1>k){
                if(check==l) check=-1;
                l++;
            }

            if(r-l+1==k){
                if(check==-1) results[l]=nums[r];
                else results[l]=-1;
            }
        }

        return results;
    }
}