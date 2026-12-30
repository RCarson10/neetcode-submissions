class Solution {
    fun isAnagram(s: String, t: String): Boolean {
        if (t.length != s.length) {
            return false 
        }
        return s.toCharArray().sorted() == t.toCharArray().sorted()
    }
}
