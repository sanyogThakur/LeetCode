class Solution {
    public char nextGreatestLetter(char[] letters, char target){
        int Start = 0;
        int End = letters.length-1;

        while(Start<=End){
            int Mid = (Start+End)/2;

            if(letters[Mid] <= target){
                Start = Mid + 1;
            }else{
                End = Mid - 1;
            }
            
        }

        //Special Case - When Element not found plus cant return start because its arr max length return arr[0].
        if(Start == letters.length){
            return letters[0];
        }
        return letters[Start];
    }
}