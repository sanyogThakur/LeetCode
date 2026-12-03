class Solution {
    public int[] searchRange(int[] nums, int target) {
        int[] ans = {-1, -1};

        if(nums.length == 1 && nums[0] == target){
            return new int[]{0, 0};
        }

        //Find First Postion
        int start = search(nums, target, true);
        int end = search(nums, target, false);

        ans[0] = start;
        ans[1] = end;
        
        return ans;
    }

    int search(int[] nums, int target, Boolean StartPostion){
        int ans = -1;

        int start = 0;
        int end = nums.length-1;

        while(start<=end){

            int mid = (start+end)/2;

            if(nums[mid] > target){
                end = mid - 1;
            }else if(nums[mid] < target){
                start = mid + 1;
            }else{
                ans = mid;
                if(StartPostion){
                    end = mid - 1;
                }else{
                    start = mid + 1;
                }
            }
        }

        return ans;
    }
}