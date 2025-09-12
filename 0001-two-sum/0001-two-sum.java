class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap <Integer, Integer> hmap= new HashMap<>();
        
        for(int i=0;i<nums.length;i++){
            int b= target-nums[i];
            if(hmap.containsKey(b)){

                return new int[]{hmap.get(b),i};
            }

            hmap.put(nums[i],i);
        }
        
        
       
       
        return new int[]{};
         
    }
}