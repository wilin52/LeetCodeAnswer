class Solution {
    fun generateParenthesis(n: Int): List<String> {
        val list = arrayListOf<String>()
        val stringBuilder = StringBuilder()
        backtrace(stringBuilder, 0,0,n,list)
        return list
    }

    private fun backtrace(path: StringBuilder, left: Int , right: Int, n: Int, list: ArrayList<String>) {
        if (path.length == 2 * n) {
            list.add(path.toString())
        }

        if (left < n) {
            path.append('(')
            backtrace(path, left + 1, right, n, list)
            path.deleteAt(path.length - 1)
        }

        if (right < left) {
            path.append(')')
            backtrace(path, left, right + 1, n, list)
            path.deleteAt(path.length - 1)
        }
    }
}