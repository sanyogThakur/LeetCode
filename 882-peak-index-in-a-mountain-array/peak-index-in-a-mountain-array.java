class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int start = 0;
        int end = arr.length-1;

        while(start != end){
            
            int mid = (start+end)/2;

            if(arr[mid] < arr[mid+1]){
                //We Have Check Mid + 1 Element Also That Why Mid + 1
                start = mid+1;
            }else{
                //If First Condition is False That Means We Are on Decreasing Slop. 
                end = mid;
            }
        }

        return start;
    }
}