class Solution {
    public int maxProfit(int[] prices) {

    int min_price = Integer.MAX_VALUE;
    int maxprof = 0;

    for(int i:prices) {

        if(i< min_price){
            min_price= i;
        }
        else{
            maxprof = Math.max(maxprof, i - min_price);
        }
    }

    return maxprof;
    }
}