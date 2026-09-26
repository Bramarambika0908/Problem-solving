class Solution {
    public String reverseWords(String s) {
        String [] wrd= s.split("\\s+");

         StringBuilder res= new StringBuilder();

        for(int k=0;k<wrd.length;k++){
            String w= wrd[k];
            char[]ch= w.toCharArray();
            
            int end=w.length()-1;

            for(int i=end;i>=0;i-- ){
                res.append(String.valueOf(ch[i]));
                
            }
            if(k!=wrd.length-1){
                    res.append(" ");
                }
        }

        return String.valueOf(res);
    }
}