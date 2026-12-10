class Merge{
	public static void main(String[] args){
		int[] a={12, 20, 30, 35, 38, 40, 50};
		int[] b={10, 22, 50, 70, 75, 80};
		int[] merged=merge(a, b);
		for(int n:merged)
			System.out.print(n+" ");
		
	}
	public static int[]   merge(int[] a, int[] b){
		int[] merged=new int[a.length+b.length];
		int indx1=0, indx2=0, indx3=0;
		while(indx1<a.length && indx2<b.length){
			if(a[indx1]<=b[indx2])
				merged[indx3++]=a[indx1++];
			else
				merged[indx3++]=b[indx2++];
		}
		while(indx1<a.length)
			merged[indx3++]=a[indx1++];
		while(indx2<b.length)
			merged[indx3++]=b[indx2++];
		return merged;
	}
}