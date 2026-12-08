class Solution {
    public int minimumDifference(int[] nums, int k) {
        Arrays.sort(nums);
        int n=nums.length;
        int r=k,l=1;
        int min=nums[k-1]-nums[0];
        for(r=k;r<n;r++){
            int check=nums[r]-nums[l];
            min=(check<min)?check:min;
            l++;
        }
        return min;
    }
}