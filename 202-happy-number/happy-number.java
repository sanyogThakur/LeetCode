
class Solution {
    public boolean isHappy(int n) {

        // Calculate initial positions of slow and fast pointers
        int slow = square(n);
        int fast = square(square(n));

        //if Test case is 1 or 10 edge case.
        if(fast == 1){
            return true;
        }

        // Continue until both pointers meet
        while(fast != slow){

            // If fast reaches 1, the number is happy
            if(fast <= 1){
                return true;
            }

            // Fast pointer moves two steps
            fast = square(square(fast));

            // Slow pointer moves one step
            slow = square(slow);
        }

        // If pointers meet before reaching 1, a cycle exists
        return false;
    }

    public static int square(int n){
        int ans = 0;

        // Extract each digit and calculate the sum of squares
        while(n != 0){
            int current_digit = n % 10;
            ans += current_digit * current_digit;
            n /= 10;
        }

        return ans;
    }
}
