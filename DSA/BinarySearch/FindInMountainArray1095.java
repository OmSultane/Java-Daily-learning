/**
 * // This is MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface MountainArray {
 *     public int get(int index) {}
 *     public int length() {}
 * }
 */
 
class Solution {
    public int findInMountainArray(int target, MountainArray mountainArr) {
        int length = mountainArr.length();
        
        // 1. Find the peak index
        int peak = findPeak(mountainArr, 0, length - 1);

        // 2. Search the ascending left side
        int inAsc = orderAgnosticSearch(mountainArr, target, 0, peak, true);
        if (inAsc != -1) {
            return inAsc;
        }

        // 3. Search the descending right side
        return orderAgnosticSearch(mountainArr, target, peak + 1, length - 1, false);
    }

    private int findPeak(MountainArray arr, int start, int end) {
        while (start < end) {
            int mid = start + (end - start) / 2;
            
            if (arr.get(mid) < arr.get(mid + 1)) {
                start = mid + 1;
            } else {
                end = mid;
            }
        }
        return start;
    }

    private int orderAgnosticSearch(MountainArray arr, int target, int first, int last, boolean isAsc) {
        while (first <= last) {
            int mid = first + (last - first) / 2;
            int midVal = arr.get(mid); // Store in variable to avoid redundant API calls

            if (target == midVal) {
                return mid;
            }

            if (isAsc) {
                if (target > midVal) {
                    first = mid + 1;
                } else {
                    last = mid - 1;
                }
            } else {
                if (target < midVal) {
                    first = mid + 1;
                } else {
                    last = mid - 1;
                }
            }
        }
        return -1;
    }
}