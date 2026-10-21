class Solution {
    public int lengthOfLastWord(String s) {
        int idx = s.length()-1;
        int actual_length = s.length();

        //Removing Staring Space 
        while(s.charAt(idx) == ' '){
            idx--;
            actual_length--;
        }

        //Now Checking Actual Length Of Last Word
        while(idx != 0 && s.charAt(idx-1) != ' '){
            idx--;
        }

        return actual_length - idx;
    }
}