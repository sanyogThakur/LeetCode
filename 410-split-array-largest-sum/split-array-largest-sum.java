
class Solution {
    public int splitArray(int[] nums, int k) {
        int Max = 0;
        int Min = 0;

        // Find Minimum and Maximum boundaries
        for(int i = 0; i < nums.length; i++){
            Min = Math.max(Min, nums[i]);
            Max += nums[i];
        }

        int start = Min;
        int end = Max;

        // Binary Search on Answer
        while(start < end){
            int mid = start + (end - start) / 2;

            int sum = 0;
            int Piece = 1;

            // Count required subarrays
            for(int x : nums){
                if(sum + x > mid){
                    sum = x;
                    Piece++;
                }else{
                    sum += x;
                }
            }

            if(Piece > k){
                start = mid + 1;
            }else{
                end = mid;
            }
        }

        return end;
    }
}
