class Solution {
    public void reverse(int nums[],int strt,int end){
        // Swap elements until start meets end
        while (strt < end) {
            int temp = nums[strt];
            nums[strt] = nums[end];
            nums[end] = temp;
            strt++;
            end--;
        }
    }
    public void rotate(int[] nums, int k) {
        int n= nums.length;
        int temp=nums[0];

        k = k % n;
        reverse(nums, 0, n - 1);

        reverse(nums, 0, k - 1);

        reverse(nums, k, n - 1);

        
    }
    
}