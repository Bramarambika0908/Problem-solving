class Solution {
    public String sortSentence(String s) {
        String [] str= s.split(" ");
        String[]list=new String[str.length];
        for(String ch:str){
          
            int len= ch.length()-1;
            int idx=ch.charAt(len)-'0';
            list[idx-1]=ch.substring(0,len);
        }
        String res=String.join(" ",list);
       
        return res;

    }
} 