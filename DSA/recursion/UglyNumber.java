class UglyNumber{

	public static boolean isUgly(int n){
        	if(n<=0)
            		return false;
        	if(n == 1)
            		return true;
        	if(n%2 == 0) 
            		return isUgly(n/2);
        	if(n%3 == 0)  
            		return isUgly(n/3);
        	if(n%5 == 0)  
            		return isUgly(n/5); 
   
		return false;
	}
	public static void main(String[] args){
		int n = Integer.parseInt(IO.readln("Enter A Number : "));
		if(isUgly(n))
			System.out.println(n+" is a Ugly Number ");
		else
			System.out.println(n+" is Not a Ugly Number ");
	
	}
}