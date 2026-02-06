class Solution {
    public String conquer (char wd1[],char wd2[]){
        int len1 =wd1.length;
        int len2= wd2.length;
        char[] temp= new char[len1+len2];
         int st= 0;
         int r= 0;
         int x=0;
         while(st< len1 || r< len2){
            if(st<len1){
            temp[x++]=wd1[st++];
            }
            if(r<len2){
                temp[x++]=wd2[r++];
            }
         }
        String str= String.valueOf(temp);
         return str;

    }

    public String mergeAlternately(String word1, String word2) {
        char[] wd1= word1.toCharArray();
      
        char[] wd2= word2.toCharArray();
        
        String result = conquer(wd1,wd2);
        return result;
    }
}