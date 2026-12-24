class Solution {
    public boolean isPalindrome(int n) {

        if (n < 0) {
            return false;
        }
//simple reverse code
        int temp = n;
        int rev = 0;

        while (n != 0) {
            int d = n % 10;
            rev = rev * 10 + d;
            n /= 10;
        }
//checking temporary is equal to the reversed number
//instead of checking the if else condition 
//return it for faster result
        return temp == rev;
    }
}