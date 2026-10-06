class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        //first task is to merge in right way
        int i = 0;
        int j = 0;
        int k = 0;
        int m = nums1.length;
        int n = nums2.length;

        int[] merge = new int[m+n];

        while(i < m && j < n){
            if(nums2[j] < nums1[i]){
                merge[k] = nums2[j];
                k++;
                j++;
            }else{
                merge[k] = nums1[i];
                k++;
                i++;
            }
        }

        while(i < m){
            merge[k] = nums1[i];
            k++;
            i++;
        }

        while(j < n){
        merge[k] = nums2[j];
        k++;
        j++;
        }

        double median = 0;

        if(merge.length % 2 == 0){
            median = (merge[merge.length/2] + merge[(merge.length/2)-1]) / 2.0 ;
        }else{
            median = merge[merge.length/2];
        }

        return median;
    }
}