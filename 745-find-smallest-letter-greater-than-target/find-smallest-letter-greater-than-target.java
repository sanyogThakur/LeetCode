class Solution {
    public char nextGreatestLetter(char[] letters, char target){
        int Ans = 0;
        int Start = 0;
        int End = letters.length-1;

        while(Start<=End){
            int Mid = (Start+End)/2;

            if(letters[Mid] <= target){
                Start = Mid + 1;
            }else{
                Ans = Mid;
                End = Mid - 1;
            }
            
        }

        if(Start == letters.length){
            return letters[0];
        }
        return letters[Ans];
    }
}