class Solution {
    public int removeDuplicates(int[] nums) {
        int FP = 0;
        int SP = FP+1;

        for(int i=0;i<nums.length-1;i++){
            if(nums[FP] != nums[SP]){
                FP++;
                nums[FP] = nums[SP];
            }
            SP++;
        }

        return FP+1;

    }
}