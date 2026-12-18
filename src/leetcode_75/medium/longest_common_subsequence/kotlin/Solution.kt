// https://leetcode.com/problems/longest-common-subsequence/?envType=study-plan-v2&envId=leetcode-75

package leetcode_75.medium.longest_common_subsequence.kotlin

class Solution {
    fun longestCommonSubsequence(text1: String, text2: String): Int {
        val rows = text1.length
        val cols = text2.length
        val dp = Array (rows + 1) { IntArray(cols + 1) }
        for (row in 1..rows) {
            for (col in 1..cols) {
                dp[row][col] = if (text1[row - 1] == text2[col - 1]) {
                    dp[row - 1][col - 1] + 1
                } else {
                    maxOf(dp[row - 1][col], dp[row][col - 1])
                }
            }
        }
        return dp[rows][cols]
    }
}

fun main() {
    val text1 = "ezupkr"
    val text2 = "ubmrapg"
    Solution().longestCommonSubsequence(text1, text2)
}