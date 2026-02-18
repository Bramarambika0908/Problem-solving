class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        
        ArrayList<Integer> arr= new ArrayList <>();
        HashSet<Integer> set1= new HashSet<>();
        HashSet<Integer> set2= new HashSet<>();
         for(int n: nums1){
            set1.add(n);
         }

         for(int n: nums2){
            set2.add(n);
         }

        for(int i: set1){
            if(set2.contains(i)){
                arr.add(i);
            }
        }
       int[] res= new int [arr.size()];
       int i=0;
       for(int k:arr){
        res[i++]=k;
       }
        return res;
    }
}