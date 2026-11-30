class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row=matrix.length;
        int col=matrix[0].length;
        int up=0, down =row-1;
        int mid=-1;
        while(up<=down){
            mid=(up+down)/2;
            if(matrix[mid][0]==target) return true;
            else if(matrix[mid][0]>target) down=mid-1;
            else up=mid+1;
        }
        mid=down;
        if (mid < 0) return false;
        int l=0,r=col-1;
        int rmid=0;
        while(l<=r){
            rmid=(l+r)/2;
            if(matrix[mid][rmid]==target) return true;
            else if(matrix[mid][rmid]<target) l=rmid+1;
            else r=rmid-1;
        }
        return false;
    }
}
