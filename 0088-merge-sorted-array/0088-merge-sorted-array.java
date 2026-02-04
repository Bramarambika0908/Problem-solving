class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int[] temp= new int[m+n];
        int i=0;
        int j=0;
        int x=0;
        while(i<=m-1 && j<=n-1){
            if(nums1[i] <=nums2[j]){
                temp[x++]=nums1[i++];

            }else{
                temp[x++]=nums2[j++];
            }
        }
        while(i <= m-1){
            temp[x++]=nums1[i++];
        }
        while(j <= n-1){
            temp[x++]=nums2[j++];
        }

        for(int k=0,y=0;k<temp.length;y++,k++){
            nums1[y]=temp[k];
        }
    }
}