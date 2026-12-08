// https://leetcode.com/problems/letter-combinations-of-a-phone-number/description/?envType=study-plan-v2&envId=leetcode-75

package leetcode_75.medium.letter_combinations_of_a_phone_number.kotlin

class Solution {

    private val phone = arrayOf(
        "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"
    )

    fun letterCombinations(digits: String): List<String> {

        if (digits.isEmpty()) return emptyList()

        val result = mutableListOf<String>()
        val path = mutableListOf<String>()

        fun backtrack(idx: Int) {
            if (idx == digits.length) {
                result.add(path.joinToString(""))
                return
            }

            val letters = phone[digits[idx] - '0']

            for (chr in letters) {
                path.add(chr.toString())
                backtrack(idx + 1)
                path.removeAt(path.size - 1)
            }
        }

        backtrack(0)
        return result
    }
}
