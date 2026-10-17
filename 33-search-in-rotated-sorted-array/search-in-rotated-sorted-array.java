class Solution {
    public int search(int[] nums, int target) {
        int start = 0;
        int end = nums.length-1;

        while(start <= end){
            //why <= ? run this Tc [3,1] with only <
            int mid = (start+end)/2;

            if(nums[mid] == target){
                return mid;
            }

            if(nums[start] <= nums[mid]){
                if(nums[start] <= target && target < nums[mid]){
                    //why not target <= nums[mid] - because if its equal to target then its first condition 
                    //nums[mid] == target
                    end = mid-1;
                }else{
                    start = mid+1;
                }    
            }else{
                if(nums[mid] < target && target <= nums[end]){
                    start = mid+1;
                }else{
                    end = mid-1;
                }
            }
        }


        return -1;
    }
}

// Find which half of the array is sorted.
// Check whether the target lies within that sorted half.
// If it does, search in that half; otherwise, search in the other half.
// Repeat until the target is found or the search range becomes empty.