class Solution {
    public int findLeastNumOfUniqueInts(int[] arr, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int num: arr){
            map.put(num,map.getOrDefault(num,0)+1);
        }

        int res=0 ,i=0;
        int arr2[]= new int[map.size()];
        for(Map.Entry<Integer,Integer> entry : map.entrySet()){
            arr2[i++]=entry.getValue();
        }

        Arrays.sort(arr2);
        for(int num: arr2){
            if(num<=k) k-=num;
            else res++;
        }
        return res;
    }
}