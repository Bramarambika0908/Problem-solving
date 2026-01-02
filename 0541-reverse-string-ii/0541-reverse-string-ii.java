class Solution {
    public void reverse (char[]set,int i,int j){
        while(i<=j){
            char temp=set[i];
            set[i]=set[j];
            set[j]=temp;
            i++;
            j--;
        }
    }
    public String reverseStr(String s, int k) {
        char [] set= s.toCharArray();
        int i=0;
        int n=set.length;
        while(i<n){
            int j=Math.min(i+k-1,n-1);
            reverse(set,i,j);
            i+=2*k;
        }
        
            return new String(set);
           
        
    }
}