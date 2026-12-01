public class PalindromicSubstring {
    public static int lengthOfLongestPalindromicSubstring(String s){
        int resLen = 0;

        for(int i = 0 ; i < s.length(); i++){
            
            //odd length
            int l =i , r = i;
            while(l >= 0 && r < s.length() && s.charAt(l)==s.charAt(r)){
                if((r - l + 1) > resLen){
                    resLen = r - l + 1;
                }
                l -= 1;
                r += 1;
            }
            //Even length
            l = i; r = i+1;
            while(l >= 0 && r < s.length() && s.charAt(l)==s.charAt(r)){
                if((r - l + 1) > resLen){
                    resLen = r - l + 1;
                }
                l -= 1;
                r += 1;
            }
        }
        return resLen;
    }

    public static  String longestPalindromicSubstring(String s){
        String res = "";
        int resLen = 0;

        for(int i = 0 ; i < s.length(); i++){
            
            //odd length
            int l =i , r = i;
            while(l >= 0 && r < s.length() && s.charAt(l)==s.charAt(r)){
                if((r - l + 1) > resLen){
                    res = s.substring(l, r+1);
                    resLen = r - l + 1;
                }
                l -= 1;
                r += 1;
            }
            //Even length
            l = i; r = i+1;
            while(l >= 0 && r < s.length() && s.charAt(l)==s.charAt(r)){
                if((r - l + 1) > resLen){
                    res = s.substring(l, r+1);
                    resLen = r - l + 1;
                }
                l -= 1;
                r += 1;
            }
        }
        return res;
    }
    public static void main(String[] args) {
        String in = "babad";
        String out = longestPalindromicSubstring(in);

        System.out.println("Input : "+in+"\nOutput : "+out+"\t ( Longest Palindromic Substring )");

        String s2 = "cdceecdceb";
        System.out.println("\nInput : "+s2+"\nOutput : "+lengthOfLongestPalindromicSubstring(s2)+"\t( Lenght of Longest Palindromic Substring )");
    }
}
