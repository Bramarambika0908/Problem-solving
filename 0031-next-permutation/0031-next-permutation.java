class Solution {
    public void nextPermutation(int[] nums) {
        int indx=-1;
        int n= nums.length;

// break index point
        for(int i=n-2;i>=0;i--)
        {
            if(nums[i]<nums[i+1]){
                indx=i;
                break;
            }
        }

        if(indx==-1){
            reverse(nums,0,n-1);
            return;
        }

        for(int j=n-1;j>indx;j--){
            if(nums[j]>nums[indx]){
                swap(nums,j,indx);
                break;
            }    
        }

        reverse(nums,indx+1,n-1);


    }


    private void reverse(int[]arr,int strt,int end)
    {
        while(strt<end)
        {
            swap(arr,strt,end);
            strt++;
            end--;
        }
    }

    private void swap(int[] arr, int i, int j) 
        {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    
}