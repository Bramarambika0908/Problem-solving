class Solution {
    public String reverseWords(String s) {
        ArrayList <String>list=new ArrayList<>();
        String []str= s.trim().split("\\s+");
        
        for(String word:str){
            
           
            list.add(word);

        }
        Collections.reverse(list);

        return String.join(" ",list);
    }
}