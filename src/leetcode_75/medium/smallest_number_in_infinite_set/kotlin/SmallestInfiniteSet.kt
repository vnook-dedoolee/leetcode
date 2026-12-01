// https://leetcode.com/problems/smallest-number-in-infinite-set/?envType=study-plan-v2&envId=leetcode-75

package leetcode_75.medium.smallest_number_in_infinite_set.kotlin

class SmallestInfiniteSet() {

    private var smallest = 1
    private val addedBack = TreeSet<Int>()

    fun popSmallest(): Int {
        val head = addedBack.firstOrNull()
        return if (head != null && head < smallest) addedBack.pollFirst() else smallest++
    }

    fun addBack(num: Int) {
        if (num < smallest) addedBack.add(num)
    }
}
