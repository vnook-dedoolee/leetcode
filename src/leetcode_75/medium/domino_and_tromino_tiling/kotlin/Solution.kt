// https://leetcode.com/problems/domino-and-tromino-tiling/description/?envType=study-plan-v2&envId=leetcode-75

package leetcode_75.medium.domino_and_tromino_tiling.kotlin

class Solution {
    fun numTilings(n: Int): Int {
        val MOD = 1_000_000_007L

        if (n == 1) return 1
        if (n == 2) return 2

        val dp = LongArray(n + 1)
        dp[0] = 1
        dp[1] = 1
        dp[2] = 2

        for (i in 3..n) {
            dp[i] = (2 * dp[i - 1] + dp[i - 3]) % MOD
        }

        return dp[n].toInt()
    }
}