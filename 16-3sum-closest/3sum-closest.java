class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int cloSum = nums[0]+nums[1]+nums[2];

        for(int i=0;i<nums.length;i++){
            int LP = i+1;
            int RP = nums.length-1;
            
            if(i != 0 && nums[i] == nums[i-1]){
                continue;
            }

            while(LP < RP){
                int currSum = nums[i] + nums[LP] + nums[RP];

                if(currSum == target){
                    return currSum;
                }

                int dis = Math.abs(currSum - target);

                if(dis < Math.abs(cloSum-target)){
                    cloSum = currSum;
                }

                if(currSum < target){
                    LP++;
                }else{
                    RP--;
                }

            }
        }
        return cloSum;
    }
}