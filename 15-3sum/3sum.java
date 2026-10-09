class Solution {

    public List<List<Integer>> threeSum(int[] nums) {

        List<List<Integer>> list = new ArrayList<>();
        Arrays.sort(nums);

        for(int i=0;i<nums.length;i++){
            int current = i;
            int LP = i+1;
            int RP = nums.length-1;

            if( i != 0 && (nums[i-1] == nums[current])){
                continue;
            }
            
            while(LP<RP){
                int sum = nums[current] + nums[LP] + nums[RP];
                if(sum == 0){
                    ArrayList<Integer> list2 = new ArrayList<>();
                    list2.add(nums[current]);
                    list2.add(nums[LP]);
                    list2.add(nums[RP]);
                    list.add(list2);
                    LP++;
                    RP--;

                    while(LP<RP && nums[LP] == nums[LP-1]){
                        LP++;
                    }

                    while(LP<RP && nums[RP] == nums[RP+1]){
                        RP--;
                    }
                }

                if((nums[current] + nums[LP] + nums[RP]) < 0){
                    LP++;
                }

                if((nums[current] + nums[LP] + nums[RP]) > 0){
                    RP--;
                }

            }
        }
        return list;
    }
}
