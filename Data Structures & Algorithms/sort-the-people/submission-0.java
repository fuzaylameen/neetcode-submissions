class Solution {
    public String[] sortPeople(String[] names, int[] heights) {
        int n=heights.length;
        String[] sorted= new String[n];
        HashMap<Integer,String> map= new HashMap<>();

        for(int i=0; i<n; i++) map.put(heights[i],names[i]);
        Arrays.sort(heights); int j=0;
        for(int i=n-1; i>=0; i--){
            sorted[j++]=map.get(heights[i]);
        }

        return sorted;
    }
}