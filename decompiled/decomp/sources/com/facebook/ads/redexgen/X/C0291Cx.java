package com.facebook.ads.redexgen.X;

import android.util.Log;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Cx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0291Cx {
    public static byte[] A00;

    static {
        A02();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static W2 A00(InterfaceC0259Bb interfaceC0259Bb) throws InterruptedException, IOException {
        HI.A01(interfaceC0259Bb);
        C0394Hh c0394Hh = new C0394Hh(16);
        if (C0290Cw.A00(interfaceC0259Bb, c0394Hh).A00 != C0409Hx.A08(A01(111, 4, 112))) {
            return null;
        }
        int r8 = 0;
        interfaceC0259Bb.ADl(c0394Hh.A00, 0, 4);
        c0394Hh.A0Y(0);
        int r4 = c0394Hh.A08();
        int r3 = C0409Hx.A08(A01(195, 4, 13));
        String strA01 = A01(199, 15, 13);
        if (r4 != r3) {
            Log.e(strA01, A01(115, 25, 27) + r4);
            return null;
        }
        C0290Cw c0290CwA00 = C0290Cw.A00(interfaceC0259Bb, c0394Hh);
        while (c0290CwA00.A00 != C0409Hx.A08(A01(218, 4, 32))) {
            interfaceC0259Bb.A3S((int) c0290CwA00.A01);
            c0290CwA00 = C0290Cw.A00(interfaceC0259Bb, c0394Hh);
        }
        HI.A04(c0290CwA00.A01 >= 16);
        interfaceC0259Bb.ADl(c0394Hh.A00, 0, 16);
        c0394Hh.A0Y(0);
        int r6 = c0394Hh.A0C();
        int r14 = c0394Hh.A0C();
        int r15 = c0394Hh.A0B();
        int r16 = c0394Hh.A0B();
        int r5 = c0394Hh.A0C();
        int r7 = c0394Hh.A0C();
        int r9 = (r14 * r7) / 8;
        if (r5 != r9) {
            throw new C02129d(A01(57, 26, 48) + r9 + A01(10, 7, 62) + r5);
        }
        switch (r6) {
            case 1:
            case 65534:
                r8 = C0409Hx.A02(r7);
                break;
            case 3:
                if (r7 == 32) {
                    r8 = 4;
                }
                break;
            default:
                Log.e(strA01, A01(166, 29, 30) + r6);
                return null;
        }
        if (r8 == 0) {
            Log.e(strA01, A01(140, 26, 101) + r7 + A01(0, 10, 35) + r6);
            return null;
        }
        interfaceC0259Bb.A3S(((int) c0290CwA00.A01) - 16);
        return new W2(r14, r15, r16, r5, r7, r8);
    }

    public static String A01(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 36);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{39, 97, 104, 117, 39, 115, 126, 119, 98, 39, 33, 58, 125, 117, 110, 32, 58, 123, 80, 77, 86, 83, 24, 81, 75, 24, 76, 87, 87, 24, 84, 89, 74, 95, 93, 24, 16, 70, 10, 127, 122, 19, 17, 24, 76, 87, 24, 75, 83, 81, 72, 3, 24, 81, 92, 2, 24, 81, 108, 100, 113, 119, 96, 113, 112, 52, 118, 120, 123, 119, 127, 52, 117, 120, 125, 115, 122, 121, 113, 122, 96, 46, 52, 103, 73, 64, 65, 92, 71, 64, 73, 14, 91, 64, 69, 64, 65, 89, 64, 14, 121, 111, 120, 14, 77, 70, 91, 64, 69, 20, 14, 6, 29, 18, 18, 106, 81, 76, 74, 79, 79, 80, 77, 75, 90, 91, 31, 109, 118, 121, 121, 31, 89, 80, 77, 82, 94, 75, 5, 31, 20, 47, 50, 52, 49, 49, 46, 51, 53, 36, 37, 97, 22, 0, 23, 97, 35, 40, 53, 97, 37, 36, 49, 53, 41, 97, 111, 84, 73, 79, 74, 74, 85, 72, 78, 95, 94, 26, 109, 123, 108, 26, 92, 85, 72, 87, 91, 78, 26, 78, 67, 74, 95, 0, 26, 126, 104, 127, 108, 126, 72, 95, 97, 76, 72, 77, 76, 91, 123, 76, 72, 77, 76, 91, 10, 15, 26, 15, 98, 105, 112, 36};
    }

    public static void A03(InterfaceC0259Bb interfaceC0259Bb, W2 w2) throws InterruptedException, IOException {
        HI.A01(interfaceC0259Bb);
        HI.A01(w2);
        interfaceC0259Bb.AEm();
        C0394Hh c0394Hh = new C0394Hh(8);
        C0290Cw c0290CwA00 = C0290Cw.A00(interfaceC0259Bb, c0394Hh);
        while (c0290CwA00.A00 != C0409Hx.A08(A01(214, 4, 74))) {
            Log.w(A01(199, 15, 13), A01(83, 28, 10) + c0290CwA00.A00);
            long j = c0290CwA00.A01 + 8;
            if (c0290CwA00.A00 == C0409Hx.A08(A01(111, 4, 112))) {
                j = 12;
            }
            if (j <= 2147483647L) {
                interfaceC0259Bb.AFe((int) j);
                c0290CwA00 = C0290Cw.A00(interfaceC0259Bb, c0394Hh);
            } else {
                throw new C02129d(A01(17, 40, 28) + c0290CwA00.A00);
            }
        }
        interfaceC0259Bb.AFe(8);
        w2.A06(interfaceC0259Bb.A7a(), c0290CwA00.A01);
    }
}
