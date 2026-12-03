public class BubbleSort {
    private long jumlahPerbandingan;
    private long jumlahPertukaran;
    private int jumlahPass;

    public void sort(int[] arr, boolean tampilkanPass) {
        jumlahPerbandingan = 0;
        jumlahPertukaran = 0;
        jumlahPass = 0;

        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean adaPertukaran = false;
            jumlahPass++;

            for (int j = 0; j < n - 1 - i; j++) {
                jumlahPerbandingan++;
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    jumlahPertukaran++;
                    adaPertukaran = true;
                }
            }

            if (tampilkanPass) {
                System.out.println("  Pass " + jumlahPass + ": " + ArrayUtil.toString(arr));
            }

            if (!adaPertukaran) {
                break;
            }
        }
    }

    public void sort(int[] arr) {
        sort(arr, false);
    }

    public long getJumlahPerbandingan() {
        return jumlahPerbandingan;
    }

    public long getJumlahPertukaran() {
        return jumlahPertukaran;
    }

    public int getJumlahPass() {
        return jumlahPass;
    }
}
