import java.util.ArrayList;

public class PhoneNumberExtractor {
    public static void main(String[] args) {
        String s = "Rahul 9878654323 Sohail 7865433221 9123456789";

        ArrayList<String> res = getContacts(s);
        res.forEach(System.out::println);
    }
    public static ArrayList<String> getContacts(String s){
        
        StringBuilder temp = new StringBuilder();

        ArrayList<String> contacts = new ArrayList<>();

        if( s == null || s.length() < 10 ){
            return contacts;
        }
        for(int i = 0; i<s.length(); i++){
            char c = s.charAt(i);
            if(Character.isDigit(c)){
                   temp.append(c);
            }
            else{
                if(isValidMobile(temp)){
                    contacts.add(temp.toString());        
                }
               temp.setLength(0);
            }
        }
        if(isValidMobile(temp)){
            contacts.add(temp.toString());
            temp.setLength(0);
        }
        return contacts;
    }
    private static boolean isValidMobile(StringBuilder sb) {
        return sb.length() == 10 && sb.charAt(0) >= '6' && sb.charAt(0) <= '9';
    }
}
