class Solution {
    public int removeElement(int[] nums, int val) {
        int k=0;
        int FP =0;
        int SP = 0;

        while(SP < nums.length){
            if(nums[SP] != val){
               nums[FP] = nums[SP];
               FP++;
            }
            SP++;
        }
        k = FP;

        return k;
    }
}