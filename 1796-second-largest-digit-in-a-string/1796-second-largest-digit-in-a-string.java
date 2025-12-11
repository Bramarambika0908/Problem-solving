class Solution {
    public int secondHighest(String s) {
        char[]str= s.toCharArray();
        ArrayList<Integer> list= new  ArrayList<>();
        for(char i:str){
            if(Character.isDigit(i)){
                list.add(Character.getNumericValue(i));
            }
        }
        if(list.size()<2){return -1;}
        Collections.sort(list,Collections.reverseOrder());
        for(int k=0;k<list.size();k++){
            if(list.get(k)!=list.get(0)){
            return list.get(k);
            }

        }

        
        return -1;
    }
}