class Solution {
    public int[] luckyNumbers(int[][] matrix) {
        List<Integer> list = new ArrayList<>();
        int row= matrix.length;
        int col= matrix[0].length;

        HashSet<Integer> rowMin= new HashSet<>();
        HashSet<Integer> colMax= new HashSet<>();

        for(int i=0; i<row; i++){
            int min=matrix[i][0];
            for(int j=1; j<col; j++){
                min=(min>matrix[i][j])?matrix[i][j]:min;
            }
            rowMin.add(min);
        }

        for(int j=0; j<col; j++){
            int max=matrix[0][j];
            for(int i=1; i<row; i++){
                max=(max<matrix[i][j])?matrix[i][j]:max;
            }
            colMax.add(max);
        }

        for(int num: rowMin){
            if(colMax.contains(num)) list.add(num);
        }

        int res[] = new int[list.size()];
        for(int i=0; i<list.size(); i++){
            res[i]=list.get(i);
        }
        return res;

    }
}



