class Solution {
    public String reverseVowels(String s) {
        int n=s.length();
        ArrayList<Character> vowel= new ArrayList<>();

        for(int i=0;i<n;i++){
            char c= s.charAt(i);
            if(isvowels(c)){
                vowel.add(c);
            }
        }

        Collections.reverse(vowel);
        StringBuilder res= new StringBuilder(s);
        int ind=0;
        for(int i=0;i<n;i++){
            char c= s.charAt(i);
            if(isvowels(c)){
                res.setCharAt(i,vowel.get(ind++));
            }
        }
        return String.valueOf(res);
        
    }
    private boolean isvowels(char c){
        String a="a";
        String e="e";
        String i ="i";
        String o ="o";
        String u="u";

        return String.valueOf(c).equalsIgnoreCase(a)||String.valueOf(c).equalsIgnoreCase(e)||String.valueOf(c).equalsIgnoreCase(i)||String.valueOf(c).equalsIgnoreCase(o)||String.valueOf(c).equalsIgnoreCase(u);
    }
}