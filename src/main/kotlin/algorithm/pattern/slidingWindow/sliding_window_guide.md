# Sliding Window Technique - Complete Guide

## Table of Contents
1. [Introduction](#introduction)
2. [When to Use Sliding Window](#when-to-use)
3. [Types of Sliding Window](#types)
4. [Fixed Size Window](#fixed-size-window)
5. [Variable Size Window](#variable-size-window)
6. [Dynamic Sliding Window](#dynamic-sliding-window)
7. [Multi-Pointer Sliding Window](#multi-pointer-sliding-window)
8. [Time and Space Complexity](#complexity)
9. [Common Patterns and Tips](#patterns)

## Introduction

The **Sliding Window** technique is an algorithmic pattern used to perform operations on a specific window size of an array or string. Instead of using nested loops to process subarrays, the window "slides" over the data structure, optimizing the time complexity from O(n²) or O(n³) to O(n) in many cases.

### Core Concept
- Maintain a window (subarray/substring) that moves from left to right
- Update the result based on the window's contents
- Expand or shrink the window based on the problem constraints

---

## When to Use Sliding Window

Use sliding window when:
- ✅ Problem involves contiguous sequences (subarrays, substrings)
- ✅ You need to find/calculate something among all contiguous subarrays of a given size
- ✅ Problem asks for:
  - Maximum/minimum sum of subarray of size K
  - Longest/shortest substring with certain conditions
  - Finding anagrams or patterns in strings
  - Problems with words like "contiguous", "substring", "subarray"

Don't use when:
- ❌ Elements can be reordered
- ❌ Need to find non-contiguous subsequences
- ❌ Problem requires comparing all pairs

---

## Types of Sliding Window

### 1. Fixed Size Window
Window size remains constant throughout

### 2. Variable Size Window
Window size changes based on conditions

### 3. Dynamic Sliding Window
Window adjusts dynamically with multiple conditions

### 4. Multi-Pointer Sliding Window
Uses multiple pointers for complex scenarios

---

## Fixed Size Window

**When to use:** When the problem explicitly states a fixed window size K.

### Characteristics
- Window size is predetermined
- Both pointers move together maintaining the size
- Typically uses one loop

### Algorithm Pattern
```
1. Calculate result for the first window of size K
2. Slide the window by:
   - Remove the leftmost element from the window
   - Add the new rightmost element to the window
   - Update the result
3. Repeat until the end of the array
```

### Example 1: Maximum Sum Subarray of Size K

**Problem:** Given an array of integers and a number K, find the maximum sum of any contiguous subarray of size K.

```kotlin
/**
 * Finds the maximum sum of any subarray of size k
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */
fun maxSumSubarray(arr: IntArray, k: Int): Int {
    if (arr.size < k) {
        throw IllegalArgumentException("Array size must be at least k")
    }
    
    // Step 1: Calculate sum of first window
    var windowSum = 0
    for (i in 0 until k) {
        windowSum += arr[i]
    }
    
    var maxSum = windowSum
    
    // Step 2: Slide the window
    for (i in k until arr.size) {
        // Remove leftmost element of previous window
        windowSum -= arr[i - k]
        // Add new element to current window
        windowSum += arr[i]
        // Update max
        maxSum = maxOf(maxSum, windowSum)
    }
    
    return maxSum
}

// Example usage
fun main() {
    val arr = intArrayOf(2, 1, 5, 1, 3, 2)
    val k = 3
    println("Maximum sum of subarray of size $k: ${maxSumSubarray(arr, k)}")
    // Output: Maximum sum of subarray of size 3: 9 (5+1+3)
}
```

**Explanation:**
1. First, we calculate the sum of the initial window [2, 1, 5] = 8
2. Then we slide: remove 2, add 1 → [1, 5, 1] = 7
3. Continue: remove 1, add 3 → [5, 1, 3] = 9 (max)
4. Continue: remove 5, add 2 → [1, 3, 2] = 6

### Example 2: Average of Subarrays of Size K

```kotlin
/**
 * Finds the average of all contiguous subarrays of size k
 * Time Complexity: O(n)
 * Space Complexity: O(n-k+1) for result array
 */
fun findAverages(arr: IntArray, k: Int): DoubleArray {
    val result = DoubleArray(arr.size - k + 1)
    var windowSum = 0.0
    var windowStart = 0
    
    for (windowEnd in arr.indices) {
        windowSum += arr[windowEnd] // Add next element
        
        // Slide the window when we hit size k
        if (windowEnd >= k - 1) {
            result[windowStart] = windowSum / k // Calculate average
            windowSum -= arr[windowStart] // Subtract element going out
            windowStart++ // Slide window ahead
        }
    }
    
    return result
}

// Example usage
fun main() {
    val arr = intArrayOf(1, 3, 2, 6, -1, 4, 1, 8, 2)
    val k = 5
    val averages = findAverages(arr, k)
    println("Averages of subarrays of size $k: ${averages.contentToString()}")
    // Output: [2.2, 2.8, 2.4, 3.6, 2.8]
}
```

---

## Variable Size Window

**When to use:** When you need to find the longest/shortest subarray that satisfies a condition.

### Characteristics
- Window size is not predetermined
- Expand window by moving right pointer
- Shrink window by moving left pointer when condition is violated
- Track the best result while sliding

### Algorithm Pattern
```
1. Initialize left = 0, right = 0
2. Expand window by moving right pointer
3. While condition is violated:
   - Shrink window from left
4. Update result (max/min length)
5. Repeat until right reaches end
```

### Example 1: Smallest Subarray with Sum ≥ S

**Problem:** Find the length of the smallest contiguous subarray whose sum is greater than or equal to S.

```kotlin
/**
 * Finds the length of smallest subarray with sum >= targetSum
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */
fun minSubarrayLen(targetSum: Int, arr: IntArray): Int {
    var minLength = Int.MAX_VALUE
    var windowSum = 0
    var windowStart = 0
    
    for (windowEnd in arr.indices) {
        windowSum += arr[windowEnd] // Add current element
        
        // Shrink window while sum is >= targetSum
        while (windowSum >= targetSum) {
            minLength = minOf(minLength, windowEnd - windowStart + 1)
            windowSum -= arr[windowStart] // Remove left element
            windowStart++ // Shrink from left
        }
    }
    
    return if (minLength == Int.MAX_VALUE) 0 else minLength
}

// Example usage
fun main() {
    val arr = intArrayOf(2, 1, 5, 2, 3, 2)
    val s = 7
    println("Smallest subarray length with sum >= $s: ${minSubarrayLen(s, arr)}")
    // Output: Smallest subarray length with sum >= 7: 2 (5+2)
}
```

**Step-by-step explanation:**
- Start: windowStart=0, windowEnd=0, [2], sum=2 < 7
- Add: [2,1], sum=3 < 7
- Add: [2,1,5], sum=8 >= 7, length=3, shrink → [1,5], sum=6 < 7
- Add: [1,5,2], sum=8 >= 7, length=3, shrink → [5,2], sum=7 >= 7, length=2
- This continues finding the minimum length of 2

### Example 2: Longest Substring with K Distinct Characters

**Problem:** Find the length of the longest substring with at most K distinct characters.

```kotlin
/**
 * Finds the length of longest substring with at most k distinct characters
 * Time Complexity: O(n)
 * Space Complexity: O(k) for the frequency map
 */
fun longestSubstringKDistinct(s: String, k: Int): Int {
    if (k == 0) return 0
    
    var maxLength = 0
    var windowStart = 0
    val charFrequency = mutableMapOf<Char, Int>()
    
    for (windowEnd in s.indices) {
        val rightChar = s[windowEnd]
        charFrequency[rightChar] = charFrequency.getOrDefault(rightChar, 0) + 1
        
        // Shrink window until we have k distinct characters
        while (charFrequency.size > k) {
            val leftChar = s[windowStart]
            charFrequency[leftChar] = charFrequency[leftChar]!! - 1
            if (charFrequency[leftChar] == 0) {
                charFrequency.remove(leftChar)
            }
            windowStart++
        }
        
        maxLength = maxOf(maxLength, windowEnd - windowStart + 1)
    }
    
    return maxLength
}

// Example usage
fun main() {
    val str = "araaci"
    val k = 2
    println("Longest substring with at most $k distinct chars: ${longestSubstringKDistinct(str, k)}")
    // Output: Longest substring with at most 2 distinct chars: 4 (araa)
}
```

**Explanation:**
- "a" → 1 distinct, length=1
- "ar" → 2 distinct, length=2
- "ara" → 2 distinct, length=3
- "araa" → 2 distinct, length=4
- "araac" → 3 distinct (exceeds k), shrink to "raac" → 3 distinct, shrink to "aac" → 2 distinct, length=3
- Best: 4

---

## Dynamic Sliding Window

**When to use:** Complex conditions with multiple constraints.

### Example: Longest Substring Without Repeating Characters

**Problem:** Find the length of the longest substring without repeating characters.

```kotlin
/**
 * Finds the length of longest substring without repeating characters
 * Time Complexity: O(n)
 * Space Complexity: O(min(n, m)) where m is charset size
 */
fun lengthOfLongestSubstring(s: String): Int {
    var maxLength = 0
    var windowStart = 0
    val charIndexMap = mutableMapOf<Char, Int>()
    
    for (windowEnd in s.indices) {
        val rightChar = s[windowEnd]
        
        // If character is already in window, move windowStart
        if (charIndexMap.containsKey(rightChar)) {
            // Move windowStart to the right of the duplicate character
            windowStart = maxOf(windowStart, charIndexMap[rightChar]!! + 1)
        }
        
        charIndexMap[rightChar] = windowEnd
        maxLength = maxOf(maxLength, windowEnd - windowStart + 1)
    }
    
    return maxLength
}

// Example usage
fun main() {
    val str = "abcabcbb"
    println("Length of longest substring without repeating: ${lengthOfLongestSubstring(str)}")
    // Output: Length of longest substring without repeating: 3 (abc)
    
    val str2 = "bbbbb"
    println("Length for '$str2': ${lengthOfLongestSubstring(str2)}")
    // Output: Length for 'bbbbb': 1 (b)
}
```

**Detailed walkthrough for "abcabcbb":**
- Index 0: 'a', window="a", length=1
- Index 1: 'b', window="ab", length=2
- Index 2: 'c', window="abc", length=3
- Index 3: 'a', duplicate found! Move start to index 1, window="bca", length=3
- Index 4: 'b', duplicate found! Move start to index 2, window="cab", length=3
- Index 5: 'c', duplicate found! Move start to index 3, window="abc", length=3
- Continue... maximum remains 3

---

## Multi-Pointer Sliding Window

**When to use:** Problems requiring tracking multiple windows or comparing different positions.

### Example: Find All Anagrams in a String

**Problem:** Find all start indices of anagrams of a pattern in a string.

```kotlin
/**
 * Finds all starting indices of pattern's anagrams in the string
 * Time Complexity: O(n + m) where n is string length, m is pattern length
 * Space Complexity: O(1) - fixed size of 26 for lowercase letters
 */
fun findAnagrams(s: String, pattern: String): List<Int> {
    val result = mutableListOf<Int>()
    if (s.length < pattern.length) return result
    
    val patternFreq = IntArray(26)
    val windowFreq = IntArray(26)
    
    // Build frequency map for pattern
    for (char in pattern) {
        patternFreq[char - 'a']++
    }
    
    var windowStart = 0
    
    for (windowEnd in s.indices) {
        // Add character to window
        windowFreq[s[windowEnd] - 'a']++
        
        // When window size equals pattern size
        if (windowEnd >= pattern.length - 1) {
            // Check if window is an anagram
            if (patternFreq.contentEquals(windowFreq)) {
                result.add(windowStart)
            }
            
            // Slide window: remove leftmost character
            windowFreq[s[windowStart] - 'a']--
            windowStart++
        }
    }
    
    return result
}

// Example usage
fun main() {
    val s = "cbaebabacd"
    val pattern = "abc"
    println("Anagram indices of '$pattern' in '$s': ${findAnagrams(s, pattern)}")
    // Output: Anagram indices of 'abc' in 'cbaebabacd': [0, 6]
    // Explanation: "cba" at index 0 and "bac" at index 6
}
```

**Explanation:**
- Pattern "abc" has frequency: a=1, b=1, c=1
- Check window [0,2]: "cba" → a=1, b=1, c=1 ✓ Match!
- Check window [1,3]: "bae" → a=1, b=1, e=1 ✗
- Continue sliding...
- Check window [6,8]: "bac" → a=1, b=1, c=1 ✓ Match!

---

## Time and Space Complexity

### Time Complexity Analysis

| Technique | Time Complexity | Reason |
|-----------|-----------------|--------|
| Fixed Window | O(n) | Single pass through array |
| Variable Window | O(n) | Each element visited at most twice (once by right, once by left pointer) |
| Dynamic Window | O(n) | Amortized O(n) as each element enters and leaves window once |

**Why not O(n²)?**
Even though we have nested loops (outer for + inner while), each element is processed at most twice: once when it enters the window and once when it leaves. This gives us O(2n) = O(n).

### Space Complexity

- **O(1)**: When using only variables (counters, sums)
- **O(k)**: When using HashMap with at most k distinct elements
- **O(n)**: When storing all results or using additional arrays

---

## Common Patterns and Tips

### Pattern Recognition Checklist

1. **Keywords to look for:**
   - "contiguous", "subarray", "substring"
   - "maximum/minimum of size K"
   - "longest/shortest satisfying condition"
   - "contains exactly/at most K distinct"

2. **Fixed vs Variable Window Decision Tree:**
   ```
   Does problem specify exact window size?
   ├─ Yes → Use Fixed Window
   └─ No → Is there a condition to satisfy?
       ├─ Find maximum/longest → Use Variable Window (expand first)
       └─ Find minimum/shortest → Use Variable Window (contract when valid)
   ```

### Common Variations

#### 1. Maximum/Minimum in Window
```kotlin
fun maxInWindow(arr: IntArray, k: Int): IntArray {
    val result = IntArray(arr.size - k + 1)
    val deque = ArrayDeque<Int>() // Store indices
    
    for (i in arr.indices) {
        // Remove elements outside window
        while (deque.isNotEmpty() && deque.first() <= i - k) {
            deque.removeFirst()
        }
        
        // Remove smaller elements (not useful)
        while (deque.isNotEmpty() && arr[deque.last()] < arr[i]) {
            deque.removeLast()
        }
        
        deque.addLast(i)
        
        // Add to result when window is complete
        if (i >= k - 1) {
            result[i - k + 1] = arr[deque.first()]
        }
    }
    
    return result
}
```

#### 2. String Permutation
```kotlin
fun checkInclusion(pattern: String, s: String): Boolean {
    if (pattern.length > s.length) return false
    
    val patternFreq = IntArray(26)
    val windowFreq = IntArray(26)
    
    for (char in pattern) {
        patternFreq[char - 'a']++
    }
    
    for (i in s.indices) {
        windowFreq[s[i] - 'a']++
        
        if (i >= pattern.length) {
            windowFreq[s[i - pattern.length] - 'a']--
        }
        
        if (patternFreq.contentEquals(windowFreq)) {
            return true
        }
    }
    
    return false
}
```

### Debugging Tips

1. **Print window state:** Track windowStart, windowEnd, and current result
2. **Check boundary conditions:** Empty arrays, k > array size, k = 0
3. **Verify pointer movement:** Ensure left pointer never goes past right pointer
4. **Test with simple cases:** Use small inputs like [1,2,3] with k=2

### Common Mistakes to Avoid

1. ❌ **Not handling edge cases:** Check for null, empty arrays, k=0
2. ❌ **Off-by-one errors:** Be careful with window size calculation (windowEnd - windowStart + 1)
3. ❌ **Not updating result at the right time:** Update after valid window is found
4. ❌ **Forgetting to shrink window:** In variable window, always check condition after expanding
5. ❌ **Using wrong data structure:** Use HashMap for frequency counting, not ArrayList

### Optimization Techniques

1. **Use frequency array instead of HashMap** when dealing with limited character set (a-z)
2. **Track matched count** instead of comparing entire frequency maps
3. **Use Deque** for problems requiring max/min in window
4. **Early termination** when result cannot improve

---

## Practice Problems

### Easy
1. Maximum sum subarray of size K
2. Average of all subarrays of size K
3. Maximum of all subarrays of size K

### Medium
1. Longest substring with K distinct characters
2. Fruits into baskets
3. Longest substring without repeating characters
4. Permutation in string
5. Find all anagrams in a string

### Hard
1. Minimum window substring
2. Substring with concatenation of all words
3. Longest substring with same letters after replacement

---

## Conclusion

The sliding window technique is a powerful optimization tool that transforms brute-force O(n²) solutions into efficient O(n) algorithms. The key is recognizing when a problem involves contiguous sequences and choosing the appropriate window type (fixed vs variable) based on the constraints.

**Key Takeaways:**
- Use **Fixed Window** when size is predetermined
- Use **Variable Window** for longest/shortest with conditions
- Always consider the expand/shrink strategy
- Practice identifying patterns in problem statements
- Master HashMap usage for frequency tracking

With practice, you'll quickly recognize sliding window problems and apply the appropriate pattern efficiently!