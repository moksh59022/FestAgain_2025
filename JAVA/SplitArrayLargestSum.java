class Solution {
    public boolean canSplit(int[] nums, int k, int maxSumAllowed) {
        int subarrayCount = 1;
        int currentSum = 0;
        for (int num : nums) {
            if (currentSum + num > maxSumAllowed) {
                subarrayCount++;
                currentSum = num;
                if (subarrayCount > k) return false;
            } else {
                currentSum += num;
            }
        }
        return true;
    }

    public int splitArray(int[] nums, int k) {
        int lo = 0, hi = 0;
        for (int num : nums) {
            lo = Math.max(lo, num);
            hi += num;
        }

        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (canSplit(nums, k, mid)) {
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }

        return lo;
    }
}
