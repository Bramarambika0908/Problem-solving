class Solution {

    public boolean ispossible(int mid,int m ,int[] position,int n){
        int balls=1;
        int lastbpos=position[0];

        for(int i=1;i<n;i++)
        {
            if((position[i]-lastbpos)>=mid){
                balls++;
                lastbpos=position[i];
            }

            if(balls==m){
                return true;
            }
        }
        return false;
    }
    public int maxDistance(int[] position, int m) {
        Arrays.sort(position);
        int n = position.length;
        int st =1;
        int end= position[n-1]-position[0];
        int ans=-1;
        
         while(st<=end){
            int mid= st+(end-st)/2;
            
            if(ispossible(mid,m,position,n)){
                ans=mid;
                st=mid+1;
            }else{
                end=mid-1;
            }
        }
        return ans;
    }
}