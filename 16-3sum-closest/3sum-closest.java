class Solution {
    public int threeSumClosest(int[] nums, int target){
        /*sort helps to arrage same elements in array side by side then we can skip 
        because pivk same element again and trying to find pair it would give same 
        thats why skip it*/
        Arrays.sort(nums);

        /* cloSum can be +infi but while calculating distance from traget it would overflow
        thats why random first three numbers nums */
        int cloSum = nums[0]+nums[1]+nums[2];

        for(int i=0;i<nums.length;i++){
            int LP = i+1;
            int RP = nums.length-1;
            
            //To skip same element
            if(i != 0 && nums[i] == nums[i-1]){
                continue;
            }

            while(LP < RP){
                //calculating current sum for current pair
                int currSum = nums[i] + nums[LP] + nums[RP];

                //If current sum is same to target then its closest pair sum 
                if(currSum == target){
                    return currSum;
                }

                /* If Current sum is not target then we have to calculate distances
                from target to check whether its closest sum pair or not */
                int dis = Math.abs(currSum - target);

                /* checking previous closest with current closest who is more closest */
                if(dis < Math.abs(cloSum-target)){
                    cloSum = currSum;
                }

                /* If My current sum is less then target, then to be closest i have to add 
                bigger element and removing samll one's ELSE part is if my current sum greater then target then to be closest
                i need to minus or pick small element or removing bigger one's element */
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