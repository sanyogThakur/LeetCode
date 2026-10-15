class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        int FP = 0;
        int SP = n-1;
        /*making arr to store elements, Why 2D ? - so original idx i can 
        store then return after finding answer*/
        int[][] arr = new int[n][2];

        //puting nums element in arr
        for(int i=0;i<n;i++){
            arr[i][0] = nums[i];
            arr[i][1] = i;
        }

        Arrays.sort(arr , (a,b) -> Integer.compare(a[0],b[0]));

        while(FP < SP){
            if((arr[FP][0] + arr[SP][0]) == target){
                return new int[] {arr[FP][1], arr[SP][1]};
            }
            if((arr[FP][0] + arr[SP][0]) > target){
                SP--;
            }else{
                FP++;
            }
        }
        return new int[]{-1, -1};
    }
}

//We store indices in a 2D array because sorting nums directly changes the original indices of its elements. Since Two Sum requires returning the original indices, we store each number with its index so sorting doesn't lose that information.