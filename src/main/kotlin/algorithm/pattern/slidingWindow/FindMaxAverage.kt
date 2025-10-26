package algorithm.pattern.slidingWindow

/**
 * You are given an integer array nums consisting of n elements, and an integer k.
 *
 * Find a contiguous subarray whose length is equal to k that has the maximum average value and return this value.
 * Any answer with a calculation error less than 10-5 will be accepted.
 *
 *
 *
 * Example 1:
 *
 * Input: nums = [1,12,-5,-6,50,3], k = 4
 * Output: 12.75000
 * Explanation: Maximum average is (12 - 5 - 6 + 50) / 4 = 51 / 4 = 12.75
 * Example 2:
 *
 * Input: nums = [5], k = 1
 * Output: 5.00000
 *
 *
 * Constraints:
 *
 * n == nums.length
 * 1 <= k <= n <= 105
 * -104 <= nums[i] <= 104
 */


/**
 * ## Solution Approach: Sliding Window
 *
 * We use the **sliding window** technique to efficiently find the maximum average subarray of length `k`:
 *
 * 1. Calculate the sum of the first window of size `k`.
 * 2. Slide the window by one element at a time, updating the sum by subtracting the element that leaves the window and adding the new element that enters.
 * 3. Track the maximum sum seen so far.
 * 4. Return the maximum average by dividing the maximum sum by `k`.
 *
 * ### Time Complexity
 * - O(n), where n is the length of the array. Each element is visited once.
 *
 * ### Space Complexity
 * - O(1), as we use only a few variables for calculation.
 *
 * ---
 *
 * #### Example:
 *
 * Input: nums = [1,12,-5,-6,50,3], k = 4
 * Output: 12.75
 *
 * Calculation:
 * - Window 1: [1, 12, -5, -6] → sum = 2
 * - Window 2: [12, -5, -6, 50] → sum = 51 (max)
 * - Window 3: [-5, -6, 50, 3] → sum = 42
 * - Maximum average = 51 / 4 = 12.75
 */

fun findMaxAverage(nums: IntArray, k: Int): Double {
    require(k <= nums.size) { "Invalid size of the sub array" }
    var sum = nums.take(k).sum()
    var max = sum
    for (i in k until nums.size) {
        sum += nums[i] - nums[i - k]
        max = max.coerceAtLeast(sum)
    }
    return max.toDouble() / k
}


fun main() {
    val nums = intArrayOf(1, 12, -5, -6, 50, 3)
    val k = 4
    print("max average of the array is ${findMaxAverage(nums, k)}")
}
