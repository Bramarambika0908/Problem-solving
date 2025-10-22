class Solution {
    public int addDigits(int num) {
        if(num<10){
            return num;
        }
        int sum=0;
        int temp=num%10;
        num=num/10;
        sum=temp+num;
        if(sum<10){
            return sum;
        }
        return addDigits(sum);
    }
}