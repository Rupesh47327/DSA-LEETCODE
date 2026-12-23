class Solution {
    public boolean isPalindrome(int x) {
        if(x<0) return false;
        else{
            int original=x;
            int reversed=0;
            for(int temp=x;temp!=0;temp/=10){
                reversed=reversed*10+temp%10;
            }
            if(original==reversed) return true;
            else return false;
        }
        
    }
}