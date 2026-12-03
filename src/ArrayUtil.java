public class ArrayUtil {
    public static final int BATAS_TAMPIL = 50;

    public static int[] generateRandom(int jumlah, int min, int max) {
        int[] arr = new int[jumlah];
        for (int i = 0; i < jumlah; i++) {
            arr[i] = (int) (Math.random() * (max - min + 1)) + min;
        }
        return arr;
    }

    public static boolean isSorted(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return false;
            }
        }
        return true;
    }

    public static String toString(int[] arr) {
        StringBuilder sb = new StringBuilder("[");
        int tampil = Math.min(arr.length, BATAS_TAMPIL);
        for (int i = 0; i < tampil; i++) {
            if (i > 0) sb.append(", ");
            sb.append(arr[i]);
        }
        if (arr.length > BATAS_TAMPIL) {
            sb.append(", ... (").append(arr.length - BATAS_TAMPIL).append(" data lagi)");
        }
        return sb.append("]").toString();
    }
}
