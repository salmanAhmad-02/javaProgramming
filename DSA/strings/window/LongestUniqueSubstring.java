public class LongestUniqueSubstring{
    public static String uniqueSubstring(String s){
        int[] freq = new int[128];
        int left = 0, maxLength = 0, right = 0;
        String res = "";

        while(right < s.length()){
            char c = s.charAt(right);
            if(freq[c] == 0){
                freq[c]++;
            }
            else{
                if(right - left > maxLength){
                    res = s.substring(left, right);
                    maxLength = right - left;
                }
                while(freq[c] > 0){
                    freq[s.charAt(left)] = 0;
                    left++;
                }
                freq[c]++;
            }
            right++;
        }
        if(right - left > maxLength){
            res = s.substring(left, right);
            maxLength = right - left;
        }
        return res;
    }
    public static void main(String[] args) {
        String input = "abcdefbcdebcfg";
        String output = uniqueSubstring(input);

        System.out.println(output);
    }
}