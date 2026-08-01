class Solution {
    public boolean isIsomorphic(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }

        HashMap<Character,Character> CharM = new HashMap<>();

        for(int i=0;i<s.length();i++){

            char org=s.charAt(i);
            char repl= t.charAt(i);

            if(!CharM.containsKey(org)){
                if(!CharM.containsValue(repl)){
                    CharM.put(org,repl);
                }else{
                    return false;
                }
            }else{
                if(CharM.get(org)!=repl){
                    return false;
                }

            }
        }
        return true;
    }
}