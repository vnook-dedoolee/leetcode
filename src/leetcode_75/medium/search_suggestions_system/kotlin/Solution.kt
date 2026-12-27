// https://leetcode.com/problems/search-suggestions-system/?envType=study-plan-v2&envId=leetcode-75

package leetcode_75.medium.search_suggestions_system.kotlin

class Solution {
    fun suggestedProducts(products: Array<String>, searchWord: String): List<List<String>> {
        val result = mutableListOf<List<String>>()
        var conc = ""
        val sort = products.sorted()
        for (i in searchWord.indices) {
            conc += searchWord[i]
            val filter = sort.filter { f -> f.startsWith(conc) }.take(3)

            result.add(filter)
        }

        return result
    }
}