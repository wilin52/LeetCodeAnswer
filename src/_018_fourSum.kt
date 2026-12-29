class Solution {
    fun fourSum(nums: IntArray, target: Int): List<List<Int>> {
        if (nums.size < 4) {
            return emptyList()
        }

        nums.sort()
        val list = arrayListOf<List<Int>>()
        for(i in 0 until nums.size - 3) {
            // 可以加快
             if (i > 0 && nums[i] == nums[i-1]) {
                 continue
             }
            for(j in i+1 until nums.size - 2) {
                var left = j + 1
                var right = nums.size - 1
                if (j > 1 && nums[j] == nums[j-1]) {
                    continue
                }
                while (left < right) {
                    val sum = nums[i] + nums[j] + nums[left] + nums[right]
                    if ( sum == target) {
                        val item = arrayListOf<Int>()
                        item.add(nums[i])
                        item.add( nums[j])
                        item.add(nums[left])
                        item.add(nums[right])
                        list.add(item)
                        left ++
                        right --
                    } else if(sum < target) {
                        left ++
                    } else {
                        right --
                    }
                }
            }
        }

        return list
    }
}