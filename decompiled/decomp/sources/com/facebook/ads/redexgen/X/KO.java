package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class KO implements Runnable {
    public static byte[] A01;
    public final /* synthetic */ YA A00;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 118);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{97, 122, 125, 98, 97, 99, 104, 99, 116, 111, 101};
    }

    public KO(YA ya) {
        this.A00 = ya;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (K0.A02(this)) {
            return;
        }
        try {
            C01837y c01837y = new C01837y(A00(0, 4, 88));
            c01837y.A03(1);
            c01837y.A04(1);
            c01837y.A08(false);
            this.A00.A07().A9N(A00(4, 7, 112), C01827x.A1Y, c01837y);
        } catch (Throwable th) {
            K0.A00(th, this);
        }
    }
}
