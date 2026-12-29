class Solution {
    fun threeSumClosest(nums: IntArray, target: Int): Int {
        nums.sort()
        var closet = nums[0] + nums[1] + nums[2]
        for (i in 0 until nums.size - 2) {
            var left = i + 1
            var right = nums.size - 1
            while (left < right) {
                var count = nums[i] + nums[left] + nums[right]

                if (count == target)  {
                    closet = target
                    break
                }

                if (abs(target - count) <= target) {
                    closet = count
                }

                when {
                    count < target -> left++
                    count > target -> right--
                    else -> return count
                }
            }
        }

        return closet
    }
}