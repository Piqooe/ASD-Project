public class interpolationsearch {
    public static int interpolationSearch(int[] a, int x) {
        int lo = 0, hi = a.length - 1;

        while (lo <= hi && x >= a[lo] && x <= a[hi]) {
            if (a[lo] == a[hi])
                return a[lo] == x ? lo : -1;

            int pos = lo + (int) (((double) x - a[lo]) * (hi - lo)
                    / ((double) a[hi] - a[lo]));

            if (a[pos] == x)
                return pos;
            if (a[pos] < x)
                lo = pos + 1;
            else
                hi = pos - 1;
        }
        return -1;
    }
}