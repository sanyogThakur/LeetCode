class Solution {
    public int maxArea(int[] height) {
        int n = height.length;
        int MaxWater = 0;
        int LP = 0;
        int RP = n-1;

        while(LP < RP){
            int ht = Math.min(height[LP], height[RP]);
            int wt = RP - LP;
            int curr = ht * wt;
            MaxWater = Math.max(MaxWater, curr);

            if(height[LP] <= height[RP]){
                LP++;
            }else{
                RP--;
            }
        }

        return MaxWater;
    }
}