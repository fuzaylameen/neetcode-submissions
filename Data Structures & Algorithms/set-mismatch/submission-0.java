class Solution {
    public int[] findErrorNums(int[] nums) {
        int n=nums.length;
        int count[]= new int[n];
        int res[]= new int [2];

        for(int num: nums) count[num-1]++;
        for(int i=0 ; i<n; i++){
            if(count[i]==1) continue;
            if(count[i]==2) res[0]=i+1;
            if(count[i]==0) res[1]=i+1;
        }
        return res;
    }
}