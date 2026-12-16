import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 49. Group Anagrams
 * 
 *  Given an array of strings strs, group the anagrams together. You can return
 *  the answer in any order.
 * 
 * 
 * 
 *  Example 1:
 * 
 *      Input: strs = ["eat","tea","tan","ate","nat","bat"]
 *      Output: [["bat"],["nat","tan"],["ate","eat","tea"]]
 * 
 *  Explanation:
 * 
 *      There is no string in strs that can be rearranged to form "bat".
 *      The strings "nat" and "tan" are anagrams as they can be rearranged to form
 *      each other.
 *      The strings "ate", "eat", and "tea" are anagrams as they can be rearranged to
 *      form each other.
 * 
 *  Example 2:
 * 
 *      Input: strs = [""]
 *      Output: [[""]]
 * 
 *  Example 3:
 * 
 *      Input: strs = ["a"]
 *      Output: [["a"]]
 * 
 * 
 *  Constraints:
 * 
 *      1 <= strs.length <= 104
 *      0 <= strs[i].length <= 100
 *      strs[i] consists of lowercase English letters.
 * 
 * Link: https://leetcode.com/problems/group-anagrams/
 * 
 */

public class GroupAnagrams {
    public static List<List<String>> groupAnangrams(String[] strs) {

        Map<String, List<String>> map = new HashMap<>();

        for (String string : strs) {
            char[] c = string.toCharArray();
            Arrays.sort(c);
            String key = new String(c);
            List<String> list = map.getOrDefault(key, new ArrayList<>());
            list.add(string);
            map.put(key, list);
        }
        return new ArrayList<>(map.values());
    }

    public static void main(String[] args) {

        String[] strings = { "ate", "own", "tea", "now", "bad", "eat" };

        List<List<String>> resultList = groupAnangrams(strings);

        resultList.forEach(System.out::println);
    }
}
