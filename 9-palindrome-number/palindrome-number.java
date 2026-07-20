class Solution {
    public boolean isPalindrome(int x) {
        if(x<0){
            return false;
        }
        int original= x;
        long reverse = 0;
        while(x!=0){
            int res = x%10;
            reverse = reverse*10+res;
            x = x/ 10;
        }
        return original == reverse;
        
    }
}