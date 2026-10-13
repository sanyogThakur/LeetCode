class Solution {
    public int searchInsert(int[] nums, int target) {
        int start = 0;
        int end = nums.length-1;

        while(start<=end){
            int Mid = (start+end)/2;

            if(nums[Mid] == target){
                return Mid;
            }

            if(nums[Mid] < target){
                start = Mid+1;
            }else{
                end = Mid-1;
            }
        }
        return start;
    }
}