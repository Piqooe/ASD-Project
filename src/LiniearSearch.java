public class LiniearSearch {
    private int jumlahPerbandingan;

    public LiniearSearch() {
        this.jumlahPerbandingan = 0;
    }

    public static int search (int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public int getJumlahPerbandingan() {
        return jumlahPerbandingan;
    }
}
