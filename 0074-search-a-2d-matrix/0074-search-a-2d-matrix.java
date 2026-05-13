class Solution {
    public boolean searchint(int [][]mat,int target,int row){
        int n=mat[0].length;
        int st=0,end=n-1;

        while(st<=end){
            int mid=st+(end-st)/2;
            if(target==mat[row][mid]){
                return true;
            }else if(target> mat[row][mid]){
                st=mid+1;
            }else{
                end=mid-1;
            }
        }
        return false;

    }
    public boolean searchMatrix(int[][] mat, int target) {
        int m=mat.length;
        int n=mat[0].length;

        int st=0,end=m-1;
        while(st<=end){
            int mid = st+(end-st)/2;

            if(target>= mat[mid][0] && target<=mat[mid][n-1]){
                return searchint(mat,target,mid);
            }
            else if(target>=mat[mid][n-1]){
                st=mid+1;
            }else{
                end=mid-1;
            }
        }
        return false;
    }
}