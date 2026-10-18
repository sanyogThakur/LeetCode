class Solution {
    public int[] searchRange(int[] nums, int target) {
        
        if(nums.length == 1 && nums[0] == target){
            return new int[]{0, 0};
        }
        int start = 0;
        int end = nums.length-1;
        int FP = Integer.MAX_VALUE;

        //Find First postion
        while(start <= end){

            int mid = (start+end)/2;

            if(nums[mid] == target){
                FP = Math.min(FP,mid);
                end = mid-1;
            }else if(nums[mid] > target){
                end = mid-1;
            }else{
                start = mid+1;
            }
        }
        
        //Find Last postion
        start = 0;
        end = nums.length-1;
        int SP = Integer.MIN_VALUE;
        while(start <= end){

            int mid = (start+end)/2;

            if(nums[mid] == target){
                SP = Math.max(FP,mid);
                start = mid+1;
            }else if(nums[mid] > target){
                end = mid-1;
            }else{
                start = mid+1;
            }
        }

        if(FP == Integer.MAX_VALUE || SP == Integer.MIN_VALUE){
            return new int[]{-1,-1};
        }

        return new int[]{FP, SP};
    }
}