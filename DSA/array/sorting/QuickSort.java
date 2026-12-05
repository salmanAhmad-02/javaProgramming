class QuickSort{
	public static void main(String[] args){
		int[] a={12, 20, 8, 20, 15, 5, 20, 25, 16};
		quickSort(a, 0, a.length-1);
		for(int n:a)
			System.out.print(n+" ");
		
	}
	public static void quickSort(int[] a, int start, int end){
		if(start<end){
			int pivotIndex=getPivotIndex(a, start, end);
			quickSort(a, start, pivotIndex-1);
			quickSort(a, pivotIndex+1, end);
		}
	}
	public static int getPivotIndex(int[] a, int start, int end){
		int mid=start+(end-start)/2;
		int pivot=a[mid];
		swap(a, mid, end);
		int i=start-1, j=start;
		while(j<end){
			if(a[j]<pivot){
				i+=1;
				swap(a, i, j);
			}
			j+=1;
		}
		swap(a, i+1, end);
		return i+1;
	}

	public static void swap(int[] a, int i, int j){
		int temp=a[i];
		a[i]=a[j];
		a[j]=temp;
	}
}