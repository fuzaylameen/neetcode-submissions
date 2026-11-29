class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        int n=nums.length;
        if(n<k) return 0;
        HashMap<Integer,Integer> map = new HashMap<>();

        int l=0;
        long sum=0 ,max=0;
        for(int r=0; r<n; r++){
            sum+=nums[r];
            map.put(nums[r],map.getOrDefault(nums[r],0)+1);
            if(r-l+1==k){
                if(map.size()==k) max=Math.max(max,sum);
                sum-=nums[l];
                map.put(nums[l],map.get(nums[l])-1);
                if(map.get(nums[l])==0) map.remove(nums[l]);
                l++;
            }
        }
        return max;
    }
}