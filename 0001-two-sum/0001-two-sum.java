class Solution {
    public int[] twoSum(int[] nums, int target) {
        ArrayList <Integer> arr= new ArrayList<>();
        for(int n:nums){
            arr.add(n);
        }
        ArrayList <Integer> ar1= new ArrayList<>();
        int a=0;
        int b= 0;
        for(int i=0;i<arr.size();i++){
            a= arr.get(i);
            b= target-a;
           if(arr.contains(b) && arr.indexOf(b)!=i){
            
                ar1.add(i);
                ar1.add(arr.indexOf(b));
                break;
           }
        }
        
        int[] arr2=new int [ar1.size()];
        for(int i=0;i<ar1.size();i++){
            arr2[i]=ar1.get(i);
        } 
       
        return arr2;
         
    }
}