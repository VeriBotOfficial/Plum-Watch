package com.facebook.ads.redexgen.X;

import android.util.Log;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0345Fg {
    public static byte[] A00;
    public static String[] A01 = {"UAa0Z", "y84zlLC7EVblAi9s6IjzDwtWlv", "hWSmc3nAoC6lO20JdXQ8UQAJh4", "HAxIJdFwG2BHjJ6kBVBijNmfixc4v4eM", "sMFPtSIIwmEBUNkX5nfAspCddytOxG7k", "XuEZcwrwjFPAmN9wFCdffjeuCf3K5K0k", "0bJFkLVdjL4ExnLkyIfxNw93FYOhEgu9", "GtmYUKm65Uny9K5bn1TkELKUpeSnjSJ3"};
    public static final int A02;
    public static final int A03;

    public static String A01(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 55);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{56, 30, 26, 46, 15, 18, 23, 37, 53, 38, 80, 40, 46, 86, 91, 108, 84, 86, 79, 79, 86, 81, 88, 31, 77, 90, 82, 94, 86, 81, 91, 90, 77, 31, 80, 89, 31, 82, 94, 83, 89, 80, 77, 82, 90, 91, 31, 108, 122, 118, 31, 113, 126, 115, 31, 74, 81, 86, 75, 17};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 21 out of bounds for length 17
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static void A03(long j, C0394Hh c0394Hh, InterfaceC0267Bm[] interfaceC0267BmArr) {
        while (c0394Hh.A04() > 1) {
            int r6 = A00(c0394Hh);
            int r5 = A00(c0394Hh);
            int r3 = c0394Hh.A06();
            if (A01[3].charAt(16) != 'B') {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[4] = "sJRWMhzWyXWsYNwcYdMxu9waYeZJW4nD";
            strArr[5] = "JDck5DNLGL8VXNpOftdo1S17ghv9bSuy";
            int r4 = r3 + r5;
            if (r5 == -1 || r5 > c0394Hh.A04()) {
                Log.w(A01(0, 7, 76), A01(15, 45, 8));
                r4 = c0394Hh.A07();
            } else if (r6 == 4 && r5 >= 8) {
                int r10 = c0394Hh.A0E();
                int r9 = c0394Hh.A0I();
                int r7 = r9 == 49 ? c0394Hh.A08() : 0;
                int r8 = c0394Hh.A0E();
                if (r9 == 47) {
                    c0394Hh.A0Z(1);
                }
                boolean z = r10 == 181 && (r9 == 49 || r9 == 47) && r8 == 3;
                if (r9 == 49) {
                    z &= r7 == A03 || r7 == A02;
                }
                if (z) {
                    int r0 = c0394Hh.A0E() & 31;
                    c0394Hh.A0Z(1);
                    int r11 = r0 * 3;
                    int r1 = c0394Hh.A06();
                    for (InterfaceC0267Bm interfaceC0267Bm : interfaceC0267BmArr) {
                        c0394Hh.A0Y(r1);
                        interfaceC0267Bm.AEr(c0394Hh, r11);
                        interfaceC0267Bm.AEs(j, 1, r11, 0, null);
                    }
                }
            }
            c0394Hh.A0Y(r4);
        }
    }

    static {
        A02();
        A03 = C0409Hx.A08(A01(11, 4, 88));
        A02 = C0409Hx.A08(A01(7, 4, 86));
    }

    public static int A00(C0394Hh c0394Hh) {
        int r2 = 0;
        while (value != 0) {
            int b = c0394Hh.A0E();
            r2 += b;
            if (b != 255) {
                return r2;
            }
        }
        if (A01[0].length() != 5) {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[2] = "XY7JbweA6fzPXsut6MPl2wkiFN";
        strArr[1] = "9Cope1RtGoIRUkWui2tRq11YR8";
        return -1;
    }
}
