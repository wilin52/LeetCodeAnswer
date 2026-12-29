class Solution {
    fun nextPermutation(nums: IntArray): Unit {
        for(i in nums.size -1 downTo  0) {
            var nextIndex = i
            var nextVal: Int? = null
            for (j in i+1 until nums.size) {
                if (nums[i] < nums[j] ) {
                    if (nextVal == null) {
                        nextIndex = j
                        nextVal = nums[j]
                    } else if (nums[i] < nums[j] && nums[j] < nextVal) {
                        nextIndex = j
                        nextVal = nums[j]
                    }

                }
            }

            if (nextIndex != i) {
                val tmp = nums[nextIndex]
                nums[nextIndex] = nums[i]
                nums[i] = tmp
                break
            }
        }
    }
}