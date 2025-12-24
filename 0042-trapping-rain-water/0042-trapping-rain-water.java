class Solution {
    public int trap(int[] height) {
        int n=height.length;
        if(n==0){
            return 0;
        }
        int [] LM=new int[n];
        int [] RM=new int[n];
        int storedWater = 0;
        // fill lM arr with max 
        LM[0]=height[0];
        for(int i=1; i<n;i++){
            LM[i]= Math.max(LM[i-1],height[i]);
        }

        RM[n-1]=height[n-1];
        for(int i=n-2;i>=0;i--){
            RM[i]=Math.max(RM[i+1],height[i]);
        }

        // calculate min - arg val
        for(int i=0;i<n;i++){
            int minHeight=Math.min(LM[i],RM[i]);
            storedWater+=minHeight-height[i];
        }
        return storedWater;
    }
}