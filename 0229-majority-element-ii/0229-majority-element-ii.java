class Solution
{
    public List<Integer> majorityElement(int[] nums) {
       int cut1 =0 ,cut2=0;
       int el1= Integer.MIN_VALUE;
       int el2= Integer.MIN_VALUE;

       for(int i=0;i<nums.length;i++){
        if(cut1==0 && el2!=nums[i]){
            cut1=1;
            el1=nums[i];
        }
        else if(cut2==0&& el1!=nums[i]){
            cut2=1;
            el2=nums[i];
        }
        else if(el1==nums[i]){
            cut1++;
        }
        else if(el2==nums[i]){
            cut2++;
        }
        else{
            cut1--;
            cut2--;
        }
       }
       List<Integer> ls= new ArrayList<>();
       int cot1=0, cot2=0;
       for(int k: nums){
        if(el1==k){
            cot1++;
        }
        if(el2==k){
            cot2++;
        }
       }
       int minmax= (nums.length/3)+1;
       if(cot1>=minmax){
        ls.add(el1);
       }
       if(cot2>=minmax){
        ls.add(el2);
       }
    Collections.sort(ls);
    return ls;
    }
}