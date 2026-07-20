class Solution {
    public int reverse(int x) {
        long reverse = 0;
        int n  =x;
        while(n!=0){
            int res = n%10;
             reverse = reverse * 10 + res;
               n = n/10;
        }
        if(reverse> Integer.MAX_VALUE || reverse<Integer.MIN_VALUE){
            return 0;

        }
        return (int) reverse;
        
    }
}