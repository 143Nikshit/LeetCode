class Solution {
    public boolean isPalindrome(int x) {
        if (x < 0) {
            return false;
        }

        //================== Method 1 ==============================
        // int original = x;
        // int reverse = 0;

        // while (x > 0) {
        //     int digit = x % 10;
        //     reverse = reverse * 10 + digit;
        //     x = x / 10;
        // }

        // return original == reverse;

        //================== Method 2 ==============================
        // int r, s=0, c;
        // c = x;
        // while(x > 0){
        //     r = x % 10;
        //     s = (s*10) + r;
        //     x = x / 10;
        // }
        // return s == c;

        //================== Practice ==============================
        int original = x;
        int rev = 0;
        while(x > 0){
            int digit = x % 10;
            rev = rev * 10 + digit;
            x = x /10;
        }
        return original == rev;

    }
}
