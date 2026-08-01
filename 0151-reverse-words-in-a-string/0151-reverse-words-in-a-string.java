class Solution {
    public String reverseWords(String s) {
        //ArrayList <String>list=new ArrayList<>();
        String []str= s.trim().split("\\s+");
        
       
        Collections.reverse(Arrays.asList(str));

        return String.join(" ",str);
    }
}