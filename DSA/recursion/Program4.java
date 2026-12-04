public class Program4 {
    public static void main(String[] args){
		int[] a={12, 10, 20, 40, 25};
		printForward(a, 0);
	}

	public static void printForward(int[] a, int i){	
		if(i==a.length)
			return;
		System.out.print(a[i]+" ");
		printForward(a, i+1);
	}
}
