class Solution {
    public int removeElement(int[] nums, int val) {
        int k=0;
        int FP =0;
        int SP = 0;
        
        //we want to return a vaild set of array because we can't remove 3 elements from array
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