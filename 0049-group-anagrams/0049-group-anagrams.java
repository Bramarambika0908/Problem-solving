class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        if(strs==null||strs.length==0){
            return new ArrayList<>();
        }

        Map<String,List<String>> freqMap= new HashMap<>();
        for(String str:strs){
            String freqstr = getfreqstr(str);

            if(freqMap.containsKey(freqstr)){
                freqMap.get(freqstr).add(str);
            }else{
                List<String> strlist=new ArrayList<>();
                strlist.add(str);
                freqMap.put(freqstr,strlist);
            }
        }
        return  new ArrayList<>(freqMap.values());

    }

    private String getfreqstr(String str){
        int[] freq= new int[26];

        for(char c : str.toCharArray()){
            freq[c-'a']++;
        }

        StringBuilder freqStr= new StringBuilder("");
        char c='a';

        for(int i:freq){
            freqStr.append(c);
            freqStr.append(i);
            c++;
        }
        return freqStr.toString();
    }
}