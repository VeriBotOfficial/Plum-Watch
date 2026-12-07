package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2f, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C00542f {
    public static final int[] A00 = new int[0];
    public static final long[] A01 = new long[0];
    public static final Object[] A02 = new Object[0];

    public static int A00(int r0) {
        return A01(r0 * 8) / 8;
    }

    public static int A01(int r3) {
        for (int r2 = 4; r2 < 32; r2++) {
            int i = 1 << r2;
            if (r3 <= i - 12) {
                int i2 = (1 << r2) - 12;
                return i2;
            }
        }
        return r3;
    }

    public static int A02(int[] r4, int r5, int r6) {
        int midVal = 0;
        int mid = r5 - 1;
        while (midVal <= mid) {
            int lo = midVal + mid;
            int hi = lo >>> 1;
            int lo2 = r4[hi];
            if (lo2 < r6) {
                midVal = hi + 1;
            } else if (lo2 > r6) {
                mid = hi - 1;
            } else {
                return hi;
            }
        }
        int lo3 = midVal ^ (-1);
        return lo3;
    }

    public static int A03(long[] jArr, int r7, long j) {
        int r5 = 0;
        int r4 = r7 - 1;
        while (r5 <= r4) {
            int lo = r5 + r4;
            int r3 = lo >>> 1;
            long j2 = jArr[r3];
            if (j2 < j) {
                r5 = r3 + 1;
            } else if (j2 > j) {
                r4 = r3 - 1;
            } else {
                return r3;
            }
        }
        int lo2 = r5 ^ (-1);
        return lo2;
    }

    public static boolean A04(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }
}
