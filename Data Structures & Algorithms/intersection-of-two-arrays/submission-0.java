class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> set1= new HashSet<>();
        List<Integer> list= new ArrayList<>();

        for(int num: nums1) set1.add(num);
        for(int num: nums2){
            if(set1.contains(num)) {
                list.add(num);
                set1.remove(num);
            }
        }

        int res[]= new int[list.size()]; int i=0;
        for(int num: list) res[i++]=num;
        return res;
    }
}