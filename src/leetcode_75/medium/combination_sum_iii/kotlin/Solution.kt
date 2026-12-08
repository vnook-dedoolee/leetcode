// https://leetcode.com/problems/combination-sum-iii/description/?envType=study-plan-v2&envId=leetcode-75

package leetcode_75.medium.combination_sum_iii.kotlin

class Solution {

    fun combinationSum3(k: Int, n: Int): List<List<Int>> {

        val result = mutableListOf<List<Int>>()
        val path = mutableListOf<Int>()

        fun backtrack(start: Int, remaining: Int) {
            if (path.size > k || remaining < 0) return
            if (path.size == k && remaining == 0) {
                result.add(path.toList())
                return
            }

            for (v in start..9) {
                if (v > remaining) break
                path.add(v)
                backtrack(v + 1, remaining - v)
                path.removeAt(path.size - 1)
            }
        }

        backtrack(1, n)
        return result
    }
}
