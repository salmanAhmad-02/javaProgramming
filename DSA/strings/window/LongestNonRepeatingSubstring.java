/*
3. Longest Substring Without Repeating Characters

    Given a string s, find the length of the longest substring without duplicate characters.

Example 1:

    Input: s = "abcabcbb"
    Output: 3
    Explanation: The answer is "abc", with the length of 3. Note that "bca" and "cab" are also correct answers.

Example 2:

    Input: s = "bbbbb"
    Output: 1
    Explanation: The answer is "b", with the length of 1.

Example 3:

    Input: s = "pwwkew"
    Output: 3
    Explanation: The answer is "wke", with the length of 3.
    Notice that the answer must be a substring, "pwke" is a subsequence and not a substring.
 

Constraints:

    0 <= s.length <= 105
    s consists of English letters, digits, symbols and spaces. 
*/
public class LongestNonRepeatingSubstring{
    public static int lengthOfLongestSubstring(String s){
        int[] freq = new int[128];
        int left = 0, maxLength = 0;

        for(int right = 0; right < s.length(); right++){
            char c = s.charAt(right);
            if(freq[c] == 0){
                freq[c]++;
            }
            else{
                maxLength = Math.max(maxLength, right - left);
                while(freq[c] > 0){
                    freq[s.charAt(left)] = 0;
                    left++;
                }
                freq[c]++;
            }
        }
        maxLength = Math.max(maxLength, s.length() - left);
        return maxLength;
    }
    public static void main(String[] args) {
        String s1 = "bcadbcahdbcea";
        int length = lengthOfLongestSubstring(s1);

        System.out.println("Lenght of Longest Unique Substring is : "+length);
    }
}