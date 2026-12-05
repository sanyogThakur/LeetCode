
class Solution {

    public int peakIndexInMountainArray(MountainArray mountainArr) {
        int start = 0;
        int end = mountainArr.length() - 1;

        while (start != end) {

            int mid = (start + end) / 2;

            if (mountainArr.get(mid) < mountainArr.get(mid + 1)) {
                start = mid + 1;
            } else {
                end = mid;
            }
        }

        return start;
    }

    public int Binary(int target, MountainArray mountainArr, int start, int end, Boolean Order) {

        while (start <= end) {
            int mid = (start + end) / 2;

            if (Order) {
                if (mountainArr.get(mid) == target) {
                    return mid;
                } else if (mountainArr.get(mid) > target) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            } else {
                if (mountainArr.get(mid) == target) {
                    return mid;
                } else if (mountainArr.get(mid) > target) {
                    start = mid + 1;
                } else {
                    end = mid - 1;
                }
            }
        }

        return -1;
    }

    public int findInMountainArray(int target, MountainArray mountainArr) {

        int idx = peakIndexInMountainArray(mountainArr);
        int start = 0;
        int end = mountainArr.length() - 1;

        // Search in the left (ascending) portion first
        int left = Binary(target, mountainArr, start, idx, true);

        if (left != -1) {
            return left;
        }

        // Search in the right (descending) portion
        return Binary(target, mountainArr, idx + 1, end, false);
    }
}
