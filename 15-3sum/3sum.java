class Solution {
    /*Main Idea:
     1. Sort the array first.
     2. Fix one element using the outer loop.
     3. Use two pointers for the remaining two elements:
         LP = i + 1
         RP = n - 1 */

    public List<List<Integer>> threeSum(int[] nums) {
        //The Answer Should be return in List<List<Integer>> 
        List<List<Integer>> list = new ArrayList<>();

        //Why sort? -> It makes the two-pointer approach possible. Smaller values are on the left and larger values are on the right. Equal values become adjacent, so duplicates can be skipped easily
        Arrays.sort(nums);

        for(int i=0;i<nums.length;i++){
            //fixing one element
            int current = i;

            //Why Lp = i+1 -> because it should not take same values again if we define Lp=0 always for every itr^ duplicates values can generate. or the element at i is already being used as the first element of the triplet. We need two different indices for the other two elements.
            int LP = i+1;
            int RP = nums.length-1;

            //This if Condition skip Continous Adjacent element Ex[....,2,2,...] and current process first 2 and found one triplet if we run again loop for second 2 we will duplicate thats why skip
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

                    //suppose if you found one triplet you store then both LP and RP moves but LP & RP Next have same Value like Ex [...,-1(Lp prev),-1(Lp next),...,2(Rp next),2(Rp prev),...] can generate again duplicate this two while loop helps to skip those elements.
                    while(LP<RP && nums[LP] == nums[LP-1]){
                        LP++;
                    }

                    while(LP<RP && nums[RP] == nums[RP+1]){
                        RP--;
                    }
                }//if my total sum is less then 0 then Lp++ because we want higher element to reach 0. Vice versa for else Condition
                else if(sum < 0){
                    LP++;
                }else{
                    RP--;
                }

            }
        }
        return list;
    }
}
