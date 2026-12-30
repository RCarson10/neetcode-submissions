class Solution {
    fun twoSum(nums: IntArray, target: Int): IntArray {
        val seen = mutableMapOf<Int, Int>() // maps value -> index

        for (i in nums.indices) {
            val complement = target - nums[i]
            if (complement in seen) {
                return intArrayOf(seen[complement]!!, i)
            }
            seen[nums[i]] = i
        }
        return intArrayOf()
    }
}
