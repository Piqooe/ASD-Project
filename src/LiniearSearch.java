public class LiniearSearch {
    private static int jumlahPerbandingan;

    public static int search (int[] arr, int target) {
        jumlahPerbandingan = 0;
        for (int i = 0; i < arr.length; i++) {
            jumlahPerbandingan++;
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static int getJumlahPerbandingan() {
        return jumlahPerbandingan;
    }
}
