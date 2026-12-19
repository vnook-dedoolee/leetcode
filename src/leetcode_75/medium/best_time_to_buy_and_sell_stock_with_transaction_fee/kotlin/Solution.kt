// https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-transaction-fee/description/?envType=study-plan-v2&envId=leetcode-75

package leetcode_75.medium.best_time_to_buy_and_sell_stock_with_transaction_fee.kotlin

class Solution {
    fun maxProfit(prices: IntArray, fee: Int): Int {
        val n = prices.size
        var hold = -prices[0]
        var free = 0

        for (i in 1 until n) {
            val newHold = maxOf(hold, free - prices[i])
            val newFree = maxOf(free, hold + prices[i] - fee)
            hold = newHold
            free = newFree
        }

        return free
    }
}

fun main() {
    val prices = intArrayOf(1, 3, 2, 8, 4, 9)
    val fee = 2
    Solution().maxProfit(prices, fee)
}