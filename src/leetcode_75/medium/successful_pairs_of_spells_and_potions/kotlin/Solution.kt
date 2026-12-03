// https://leetcode.com/problems/successful-pairs-of-spells-and-potions/?envType=study-plan-v2&envId=leetcode-75

package leetcode_75.medium.successful_pairs_of_spells_and_potions.kotlin

class Solution {
    fun successfulPairs(spells: IntArray, potions: IntArray, success: Long): IntArray {
        potions.sort()
        val m = potions.size
        val result = IntArray(spells.size)

        for (i in spells.indices) {
            val spell = spells[i].toLong()

            var left = 0
            var right = m - 1
            var firstValid = m

            while (left <= right) {
                val mid = left + (right - left) / 2
                if (spell * potions[mid] >= success) {
                    firstValid = mid
                    right = mid - 1
                } else {
                    left = mid + 1
                }
            }

            result[i] = m - firstValid
        }

        return result
    }
}