internal class Solution {
    fun searchRange(nums: IntArray, target: Int): IntArray? {
        val left = lowerBound(nums, target)
        if (left == nums.size || nums[left] != target) {
            return intArrayOf(-1, -1)
        }
        val right = upperBound(nums, target) - 1
        return intArrayOf(left, right)
    }

    // 第一个 >= target 的位置
    private fun lowerBound(nums: IntArray, target: Int): Int {
        var lo = 0
        var hi = nums.size
        while (lo < hi) {
            val mid = lo + (hi - lo) / 2
            if (nums[mid] < target) {
                lo = mid + 1
            } else {
                hi = mid
            }
        }
        return lo
    }

    // 第一个 > target 的位置
    private fun upperBound(nums: IntArray, target: Int): Int {
        var lo = 0
        var hi = nums.size
        while (lo < hi) {
            val mid = lo + (hi - lo) / 2
            if (nums[mid] <= target) {
                lo = mid + 1
            } else {
                hi = mid
            }
        }
        return lo
    }
}