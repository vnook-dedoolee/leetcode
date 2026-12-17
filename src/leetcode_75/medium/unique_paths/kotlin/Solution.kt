// https://leetcode.com/problems/unique-paths/description/?envType=study-plan-v2&envId=leetcode-75

package leetcode_75.medium.unique_paths.kotlin

class Solution {
    fun uniquePaths(m: Int, n: Int): Int {
        val dp = Array(m) { IntArray(n) }
        for (i in 0 until m) dp[i][0] = 1
        for (j in 0 until n) dp[0][j] = 1

        for (row in 1 until m) {
            for (col in 1 until n) {
                dp[row][col] = dp[row - 1][col] + dp[row][col - 1]
            }
        }

        return dp[m - 1][n - 1]
    }
}

fun main() {
    val m = 3
    val n = 7
    Solution().uniquePaths(m, n)
}