class Solution {
    public boolean isHappy(int n) {
        int slow = square(n);
        int fast = square(square(n));

        if(fast == 1){
            return true;
        }

        while(fast != slow){
            if(fast <= 1){
                return true;
            }

            fast = square(square(fast));
            slow = square(slow);
        }

        return false;
    }

    public static int square(int n){
        int ans = 0;

        while(n != 0){
            int current_digit = n%10;
            ans += current_digit * current_digit;
            n /= 10;
        }

        return ans;
    }
}