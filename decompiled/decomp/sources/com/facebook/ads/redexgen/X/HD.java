package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class HD {
    public static byte[] A00;

    static {
        A03();
    }

    public static String A02(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 99);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A00 = new byte[]{64, 93, 74, 122, 73, 64, 75, 10, 23, 0, 48, 29, 10, 11, 6, 29};
    }

    public static long A00(HC hc) {
        return hc.A5l(A02(0, 7, 70), -1L);
    }

    public static Uri A01(HC hc) {
        String strA5n = hc.A5n(A02(7, 9, 12), null);
        if (strA5n == null) {
            return null;
        }
        return Uri.parse(strA5n);
    }

    public static void A04(HE he) {
        he.A01(A02(7, 9, 12));
    }

    public static void A05(HE he, long j) {
        he.A02(A02(0, 7, 70), j);
    }

    public static void A06(HE he, Uri uri) {
        he.A03(A02(7, 9, 12), uri.toString());
    }
}
