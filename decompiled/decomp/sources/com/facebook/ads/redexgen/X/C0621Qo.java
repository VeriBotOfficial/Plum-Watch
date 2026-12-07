package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0621Qo {
    public static byte[] A07;
    public InterfaceC0613Qf A05;
    public int A04 = 60000;
    public int A03 = 100;
    public int A00 = 10000;
    public int A02 = 8000;
    public int A01 = 3;
    public Map<String, String> A06 = new HashMap();

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 68);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A07 = new byte[]{49, 29, 4, 21, 17, 9, 17, 92, 14, 25, 8, 14, 21, 25, 15, 92, 17, 9, 15, 8, 92, 30, 25, 92, 30, 25, 8, 11, 25, 25, 18, 92, 77, 92, 29, 18, 24, 92, 77, 68};
    }

    public final C0621Qo A02(int r1) {
        this.A00 = r1;
        return this;
    }

    public final C0621Qo A03(int r4) {
        if (r4 >= 1 && r4 <= 18) {
            this.A01 = r4;
            return this;
        }
        throw new IllegalArgumentException(A00(0, 40, 56));
    }

    public final C0621Qo A04(int r1) {
        this.A02 = r1;
        return this;
    }

    public final C0621Qo A05(int r1) {
        this.A03 = r1;
        return this;
    }

    public final C0621Qo A06(int r1) {
        this.A04 = r1;
        return this;
    }

    public final C0621Qo A07(InterfaceC0613Qf interfaceC0613Qf) {
        this.A05 = interfaceC0613Qf;
        return this;
    }

    public final C0621Qo A08(Map<String, String> requestHeaders) {
        this.A06 = requestHeaders;
        return this;
    }

    public final C0622Qp A09() {
        return new C0622Qp(this.A04, this.A00, this.A02, this.A03, this.A01, this.A06, this.A05);
    }
}
