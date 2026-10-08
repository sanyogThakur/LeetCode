//Observe Closely The Answer You Dont Have Find or Create You have To Find Correct Answer From String Like Triming The String

class Solution {
    public String longestCommonPrefix(String[] strs) {
        int n = strs.length;
        String prefix = strs[0];

        for(int i=1;i<n;i++){
            int j=0;
            String CurrString = strs[i];
            while(j < CurrString.length() && j < prefix.length()){
                char CurrChar = CurrString.charAt(j);
                if(prefix.charAt(j) != CurrChar){
                    break;
                }
                j++;
            }
            prefix = prefix.substring(0,j);
        }

        return prefix;
    }
}