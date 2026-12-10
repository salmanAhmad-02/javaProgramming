class HeapSort{
    public static void main(String[] args) {
        int[] a = {21, 12, 23, 345,54,2,46};

        heapSort(a);

        for (int i : a) {
            System.out.print(i+" ");
        }
    }
    public static void heapSort(int[] a){
        int n = a.length;
        for(int i = n/2 -1 ; i >= 0; i--){
            heapify(a, i, n);
        }
        for(int i = n - 1; i >= 0; i--){
            swap(a, 0, i);
            heapify(a, 0, i);
        }
    }
    private static void heapify(int[] a, int i,int n){
        int max = i;
        int left = 2*i + 1;
        int right = 2*i + 2;

        if(left < n && a[left] > a[max]){
                max = left;
        }
        if(right < n && a[right] > a[max]){
                max = right;
        }
        if(max != i){
            swap(a, i, max);
            heapify(a, max, n);
        }
    }
    private static void swap(int[] a, int i, int j){
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }
}