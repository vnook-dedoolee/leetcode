// https://leetcode.com/problems/guess-number-higher-or-lower/description/?envType=study-plan-v2&envId=leetcode-75

package leetcode_75.easy.guess_number_higher_or_lower.kotlin

open class GuessGame {
    var pick: Int = 0

    fun guess(num: Int): Int = when {
        num > pick -> -1
        num < pick -> 1
        else -> 0
    }

    open fun guessNumber(n: Int): Int = 0
}

class Solution : GuessGame() {
    override fun guessNumber(n: Int): Int {
        var low = 1
        var high = n

        while (low <= high) {
            val mid = low + (high - low) / 2

            when (guess(mid)) {
                -1 -> high = mid - 1
                1 -> low = mid + 1
                0 -> return mid
            }
        }
        return -1
    }
}
