class Solution {
    fun countAndSay(n: Int): String {
        var current = "1"

        for (round in 2..n) {
            val next = StringBuilder()
            var i = 0

            while (i < current.length) {
                var j = i
                while (j < current.length && current[j] == current[i]) {
                    j++
                }

                next.append(j - i)
                next.append(current[i])
                i = j
            }

            current = next.toString()
        }

        return current
    }
}