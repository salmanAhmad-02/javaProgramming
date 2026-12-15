//Multipe Inheritance by using interface 
//Java do not support multiple inheritance via class
public class Child implements A,B,C{
    int val;

    Child(int val){
        this.val = val;
    }
    public int getValue(){
        return val;
    }
}
