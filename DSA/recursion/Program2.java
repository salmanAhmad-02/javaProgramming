public class Program2 {
    public static void main(String[] args){
		System.out.println("Main Starts");
		printNum(1);
		System.out.println("Main Ends");
	}
	public static void printNum(int n){
		if(n>10)
			return;		

		System.out.println("Number is: "+n);
		printNum(n+1);
		
	}
}
