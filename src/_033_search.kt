class Solution {
    fun search(nums: IntArray, target: Int): Int {
        var left = 0
        var right = nums.size - 1
        while (left <= right) {
            val mid = left + (right - left) / 2
            if (nums[mid] == target) return mid

            // 左半部分有序
            if (nums[left] <= nums[mid]) {
                if (target >= nums[left] && target < nums[mid]) {
                    right = mid - 1          // target 在左半有序区
                } else {
                    left = mid + 1           // 去右半找
                }
            }
            // 右半部分有序
            else {
                if (target > nums[mid] && target <= nums[right]) {
                    left = mid + 1           // target 在右半有序区
                } else {
                    right = mid - 1          // 去左半找
                }
            }
        }
        return -1
    }
}