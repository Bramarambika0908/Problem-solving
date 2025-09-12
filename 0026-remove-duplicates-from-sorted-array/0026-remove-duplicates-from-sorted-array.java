class Solution {
    public int removeDuplicates(int[] nums) {
        HashSet <Integer> hset= new HashSet<>();
        for(int i=0;i<nums.length;i++){
            hset.add(nums[i]);
        }
        int i=0;
        for(int num:hset){
            nums[i++]=num;
        }
       Arrays.sort(nums,0,i);
        
        return i;
    }
}