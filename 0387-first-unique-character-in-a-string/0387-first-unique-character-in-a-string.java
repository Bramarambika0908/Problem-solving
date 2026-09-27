class Solution {
    public int firstUniqChar(String s) {
        int indx=-1;
        HashMap<Character,Integer> charfreqMap= new HashMap<>();

        for(int i=0;i<s.length();i++){
            char c= s.charAt(i);

            charfreqMap.put(c,charfreqMap.getOrDefault(c,0)+1);
        }

        for(int i=0;i<s.length();i++){
            if(charfreqMap.get(s.charAt(i))==1){
                indx=i;
                break;
            }
        }
        return indx;
    }
}