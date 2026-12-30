class Solution {
    fun hasDuplicate(nums: IntArray): Boolean {
        var set = nums.toSet()

        return set.size != nums.size
    }
}
