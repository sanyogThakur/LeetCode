/*class Solution {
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
*/

//Approach of kunal 
class Solution {

    public static int pivot(int[] arr){
        int start = 0;
        int end = arr.length-1;

        while(start <= end){
            int mid = start + (end - start)/2;

            //Four Case's 

            //First 
            if(mid+1 != arr.length && arr[mid] > arr[mid+1]){
                return mid;
            }
            //second
            else if(mid-1 != -1 && arr[mid] < arr[mid-1]){
                return mid-1;
            }
            //Third
            else if(arr[mid] > arr[start]){
                start = mid+1;
            }
            //Fourth
            else{
                end = mid-1;
            }
        }
        return -1;
    }

    public int Binary(int target, int[] arr, int start, int end) {

        while(start <= end){

            int mid = (start + end) / 2;

            if(arr[mid] == target){
                return mid;
            }
            else if(arr[mid] > target){
                end = mid - 1;
            } 
            else{
                start = mid + 1;
            }

        }

        return -1;
    }

    public int search(int[] nums, int target) {
        int rotatedPoint = pivot(nums);

        if(rotatedPoint == -1){
            return Binary(target, nums, 0, nums.length-1);
        }

        int left = Binary(target, nums, 0, rotatedPoint);

        if(left != -1){
            return left;
        }

        return Binary(target, nums, rotatedPoint+1, nums.length-1);
    }
}