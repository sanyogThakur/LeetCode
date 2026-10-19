class Solution {
    public int[] plusOne(int[] digits) {

        for(int i=digits.length-1;i>=0;i--){
            if(digits[i] < 9){
                digits[i]++;
                return digits;
            }
            digits[i] = 0;
        }

        //All are's 9999
        int[] digit = new int[digits.length+1];
        digit[0] = 1;
        return digit;
    }
}