import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

/**
 * Problem: Group Strings by First Character
 *
 * Given an array of strings, group them such that all strings
 * beginning with the same character belong to the same group.
 *
 * Return a list of groups, where each group contains strings
 * sharing the same first character.
 *
 * The grouping is based solely on the first character of each
 * string, not on its length or remaining characters.
 * 
 */
public class GroupByFirstCharecter {

    public List<List<String>> groupByFirstCharecter(String[] strs){
        Map<Character , List<String>> m = new HashMap<>();
        for (String s : strs) {
            char key = s.charAt(0);
            List<String> l = m.getOrDefault(key, new ArrayList<>());
            l.add(s);
            m.put(key,l);
        }
        return new ArrayList<>(m.values());
    }
    public static void main(String[] args) {
        GroupByFirstCharecter grp = new GroupByFirstCharecter();
        String[] strs = {"bat", "apple","eat","drink", "boll", "egg","ants"};
        List<List<String>> res = grp.groupByFirstCharecter(strs);

        res.forEach(System.out::println);
    }
}
