package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.util.process.ProcessUtils;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2H, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2H {
    public static C2G A00;
    public static byte[] A01;

    static {
        A02();
    }

    public static String A01(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 45);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{58, 54, 52, 119, 63, 56, 58, 60, 59, 54, 54, 50, 119, 56, 61, 42, 119, 24, 29, 6, 11, 28, 9, 22, 11, 13, 16, 23, 30, 6, 26, 22, 23, 31, 16, 30};
    }

    public static C2G A00(Y9 y9) {
        if (A00 == null) {
            synchronized (C2G.class) {
                if (A00 == null) {
                    A00 = new C2G(new C0832Zc(y9.getSharedPreferences(ProcessUtils.getProcessSpecificName(A01(0, 36, 116), y9), 0)));
                }
            }
        }
        return A00;
    }
}
