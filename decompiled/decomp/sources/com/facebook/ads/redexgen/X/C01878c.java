package com.facebook.ads.redexgen.X;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8c, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C01878c {
    public static byte[] A00;

    static {
        A03();
    }

    public static String A02(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 51);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A00 = new byte[]{-2, -15, -17, -5, -2, -16, -21, -16, -19, 0, -19, -18, -19, -1, -15};
    }

    public static InterfaceC01898e A00(Y9 y9) {
        try {
            return new C0780Xa(y9);
        } catch (IOException e) {
            y9.A07().A9M(A02(0, 15, 89), C01827x.A2J, new C01837y(e));
            return new C0783Xd();
        }
    }

    public static C0300Dm A01(Y9 y9) {
        return new C0300Dm(y9);
    }
}
