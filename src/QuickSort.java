public class QuickSort {

    private long jumlahPerbandingan;
    private long jumlahPertukaran;

    public void sort(int[] a) {
        jumlahPerbandingan = 0;
        jumlahPertukaran = 0;
        if (a == null || a.length < 2) {
            return;
        }
        quickSort(a, 0, a.length - 1);
    }

    public int[] sortSalinan(int[] a) {
        int[] salinan = a.clone();
        sort(salinan);
        return salinan;
    }

    private void quickSort(int[] a, int low, int high) {
        if (high <= low) {
            return;                         // base case
        }

        int pivotIdx = low;                
        int pivot = a[pivotIdx];
        swap(a, pivotIdx, high);            
        int i = low, j = high - 1;
        while (i <= j) {
            while (i < high && a[i] < pivot) {
                jumlahPerbandingan++;
                i++;
            }
            while (j > low && a[j] >= pivot) {
                jumlahPerbandingan++;
                j--;
            }
            if (i < j) {
                swap(a, i, j);
            } else {
                break;                      
            }
        }

        swap(a, i, high);                  
        quickSort(a, low, i - 1);          
        quickSort(a, i + 1, high);          
    }

    private void swap(int[] a, int x, int y) {
        if (x == y) {
            return;
        }
        int temp = a[x];
        a[x] = a[y];
        a[y] = temp;
        jumlahPertukaran++;
    }

    public long getJumlahPerbandingan() {
        return jumlahPerbandingan;
    }

    public long getJumlahPertukaran() {
        return jumlahPertukaran;
    }
}