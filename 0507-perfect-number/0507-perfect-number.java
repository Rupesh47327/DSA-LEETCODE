class Solution {
    public boolean checkPerfectNumber(int num) {
        int org=num;
        int sum=0;
        if(num<=1) return false;
        for(int i=1;i<num;i++){
            if(num%i==0){
                sum=sum+i;
            }
        }
        if(org==sum) return true;
        else return false;
    }
}