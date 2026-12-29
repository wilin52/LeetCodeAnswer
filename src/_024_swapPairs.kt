/**
 * Example:
 * var li = ListNode(5)
 * var v = li.`val`
 * Definition for singly-linked list.
 * class ListNode(var `val`: Int) {
 *     var next: ListNode? = null
 * }
 */

class ListNode(var `val`: Int) {
    var next: ListNode? = null
}

class Solution {
    fun swapPairs(head: ListNode?): ListNode? {
        val newHead = ListNode(0)
        newHead.next = head
        var pre: ListNode? = newHead

        while (pre?.next != null && pre?.next?.next != null) {
            var first = pre?.next
            var second = pre?.next?.next
            first?.next = second?.next
            pre.next = second
            second?.next = first
            pre = first
        }

        return newHead.next
    }
}