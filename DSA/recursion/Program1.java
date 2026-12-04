public class Program1{
	public static void main(String[] args){
		System.out.println("Main Starts");
		test();
	}

	public static void test(){
		System.out.println("Test Method");
		test();
	}
}