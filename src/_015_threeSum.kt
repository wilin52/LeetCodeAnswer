class Solution {
    fun threeSum(nums: IntArray): List<List<Int>> {
        nums.sort()
        val listCollection = arrayListOf<List<Int>>()
        for(i in 0 until nums.size - 2) {
            var num = nums[i]
            if (num > 0) {
                break
            }

            var m = i + 1
            var n = nums.size - 1
            if (nums[n] < 0) {
                break
            }

            if (i > 0 && nums[i] == nums[i - 1]){
                continue
            }

            while (n > m) {
                if (nums[n] + nums[m] == 0 - num) {
                    val list = arrayListOf<Int>()
                    list.add(nums[i])
                    list.add(nums[m])
                    list.add(nums[n])
                    listCollection.add(list)
                    n--
                    m++
                    while (n > m && nums[m] == nums[m - 1]) {
                        m ++
                    }

                    while (n > m && nums[n] == nums[n + 1]) {
                        n --
                    }
                } else if (nums[n] + nums[m] > 0) {
                    n--
                } else {
                    m++
                }
            }
        }
        return listCollection
    }
}