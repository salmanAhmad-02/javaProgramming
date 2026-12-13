public class ValidatePassword{
    public static void main(String[] args) {
        String pwd = IO.readln("Enter Your Password : ");

        if(validatePassword(pwd)){
            System.out.println("Valid Password ");
        }
        else{
            System.out.println("Invalid Password !");
        }
    }
    public static boolean validatePassword(String ps){
        if(ps == null)
            return false;

        //Password must be between 8 to 20 charecters 
        if(ps.length() < 8 || ps.length() > 20){
            return false;
        }
        //Password must contain a Upper Case Charecter , lowercase letters, a special symbol , and digits
        int uCase = 0,lCase = 0, sChar = 0, digits = 0;
        for(char c : ps.toCharArray()){
            if(c >='A' && c <= 'Z')
                uCase +=1;
            else if(c >= '0' && c <= '9')
                digits +=1;
            else if(c >='a' && c <= 'z')
                lCase +=1;
            else if(c == ' ')//Space are not allowed 
                return false;
            else
                sChar +=1;
        }
        return lCase > 0 && uCase > 0 && sChar > 0 && digits > 0;
    }
}