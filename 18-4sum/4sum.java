class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {

        HashSet<List<Integer>> set = new HashSet<>();
        ArrayList<List<Integer>> list = new ArrayList<>();
        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 3; i++) {
            for (int j = i + 1; j < nums.length - 2; j++) {

                int FP = j + 1;
                int SP = nums.length - 1;

                while (FP < SP) {
                    long a = nums[i];
                    long b = nums[j];
                    long c = nums[FP];
                    long d = nums[SP];

                    long sum = a + b + c + d;

                    if (sum == target) {
                        ArrayList<Integer> list2 = new ArrayList<>();
                        list2.add(nums[i]);
                        list2.add(nums[j]);
                        list2.add(nums[FP]);
                        list2.add(nums[SP]);

                        if (!set.contains(list2)) {
                            set.add(list2);
                            list.add(list2);
                        }

                        FP++;
                        SP--;
                    } else if (sum > target) {
                        SP--;
                    } else {
                        FP++;
                    }
                }
            }
        }

        return list;
    }
}