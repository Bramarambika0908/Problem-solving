class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxlen=0;
        int low=0;

        HashSet<Character> charset= new HashSet<>();

        for(int r=0;r<s.length();r++){

            while(charset.contains(s.charAt(r))){
                charset.remove(s.charAt(low));
                low++;
            }

            charset.add(s.charAt(r));
            maxlen= Math.max(maxlen, r-low+1);
        }
        return maxlen;
    }
}