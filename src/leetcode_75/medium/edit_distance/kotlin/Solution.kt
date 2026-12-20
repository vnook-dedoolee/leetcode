// https://leetcode.com/problems/edit-distance/description/?envType=study-plan-v2&envId=leetcode-75

package leetcode_75.medium.edit_distance.kotlin

class Solution {
    fun minDistance(word1: String, word2: String): Int {
        val rows = word1.length
        val cols = word2.length

        val dp = Array(rows + 1) { IntArray(cols + 1) }

        for (i in 1..cols) dp[0][i] = i
        for (j in 1..rows) dp[j][0] = j

        for (row in 1..rows) {
            for (col in 1..cols) {
                if (word1[row - 1] == word2[col - 1]) {
                    dp[row][col] = dp[row - 1][col - 1]
                } else {
                    dp[row][col] = 1 + minOf(dp[row - 1][col - 1], dp[row - 1][col], dp[row][col - 1])
                }
            }
        }

        return dp[rows][cols]
    }
}