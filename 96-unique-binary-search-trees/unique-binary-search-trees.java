class Solution{
    public int numTrees(int n){
        if(n <= 1){
            return 1;
        }
        int allPairs = 0;

        for(int i=1; i<=n; i++){
            allPairs += helper(i , n);
        }

        return allPairs;
    }

    public int helper(int i, int n){

        int left = numTrees(i-1);
        int right = numTrees(n-i);

        return left*right;
    }
}