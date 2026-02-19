class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        ArrayList<Integer> lt= new ArrayList<>();
        int i=0,j=0;
        int n1= nums1.length;
        int n2= nums2.length;
        while(i<n1 && j<n2){
            if(nums1[i]==nums2[j]){
                lt.add(nums1[i]);
                i++;
                j++;
            }else if(nums1[i]<nums2[j]){
                i++;
            }else{
                j++;
            }
        }// if one arr length ids over then no chance of intersection 
        int[] res= new int[lt.size()];
        int k=0;
        for(int num:lt){
            res[k++]=num;
        }
         return res;

    }
}