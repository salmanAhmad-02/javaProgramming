
class MergeSort{

    public static void main(String[] args) {
        int[] a = {12, 32, 5, 56,23,67,24};
        divide(a,0, a.length-1);

        for (int n : a) {
            System.out.print(n+" ");
        }  

    }
    public static void divide(int[] a, int start, int end){
        if(start<end){
			int mid=start+(end-start)/2;
			divide(a, start, mid);
			divide(a, mid+1, end);
			merge(a, start, mid, end);
		}
    }
    private static void merge(int[] a,int start, int mid, int end){
        int[] merged = new int[end-start+1];
        int idx1=start, idx2 = mid+1 , idx3 =0;

        while(idx1<= mid && idx2<= end){
            if(a[idx1]<=a[idx2])
                merged[idx3++] = a[idx1++];
            else
                merged[idx3++] = a[idx2++];
        }
	while(idx1<= mid)
		merged[idx3++] = a[idx1++];
	while(idx2 <= end)
		merged[idx3++] = a[idx2++];

	for(int i = start, j = 0 ; j < merged.length; i++, j++)
		a[i]=merged[j];
    }
}