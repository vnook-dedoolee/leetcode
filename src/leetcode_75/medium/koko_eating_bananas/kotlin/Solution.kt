// https://leetcode.com/problems/koko-eating-bananas/description/?envType=study-plan-v2&envId=leetcode-75

package leetcode_75.medium.koko_eating_bananas.kotlin

class Solution {
    fun minEatingSpeed(piles: IntArray, h: Int): Int {
        var left = 1
        var right = piles.max()

        fun canEat(speed: Int) : Boolean {
            var hours = 0L
            for (p in piles) {
                hours += (p + speed - 1) / speed
                if (hours > h) return false
            }
            return true
        }

        while (left < right) {
            val mid = left + (right - left) / 2
            if (canEat(mid)) {
                right = mid
            } else {
                left = mid + 1
            }
        }

        return left
    }
}