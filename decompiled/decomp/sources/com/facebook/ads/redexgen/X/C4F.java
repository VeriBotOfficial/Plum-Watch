package com.facebook.ads.redexgen.X;

import android.view.View;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4F, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C4F {
    public static byte[] A05;
    public int A00;
    public int A01;
    public boolean A02;
    public boolean A03;
    public final /* synthetic */ ZC A04;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 124);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{13, 1, 76, 98, 78, 78, 83, 69, 72, 79, 64, 85, 68, 28, 111, 99, 46, 15, 34, 58, 44, 54, 55, 5, 49, 44, 46, 6, 45, 39, 126, 91, 87, 26, 33, 22, 27, 30, 19, 74, 116, 91, 86, 93, 90, 71, 124, 91, 83, 90, 78, 88, 101, 90, 70, 92, 65, 92, 90, 91, 8};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final void A05(View view) {
        int r2 = this.A04.A04.A05();
        if (r2 >= 0) {
            A04(view);
            return;
        }
        this.A01 = this.A04.A0p(view);
        if (this.A02) {
            int r3 = (this.A04.A04.A07() - r2) - this.A04.A04.A0C(view);
            this.A00 = this.A04.A04.A07() - r3;
            if (r3 > 0) {
                int r4 = this.A00 - this.A04.A04.A0D(view);
                int r1 = this.A04.A04.A0A();
                int r5 = r4 - (Math.min(this.A04.A04.A0F(view) - r1, 0) + r1);
                if (r5 < 0) {
                    this.A00 += Math.min(r3, -r5);
                    return;
                }
                return;
            }
            return;
        }
        int r6 = this.A04.A04.A0F(view);
        int r7 = r6 - this.A04.A04.A0A();
        this.A00 = r6;
        if (r7 > 0) {
            int r8 = (this.A04.A04.A07() - Math.min(0, (this.A04.A04.A07() - r2) - this.A04.A04.A0C(view))) - (this.A04.A04.A0D(view) + r6);
            if (r8 < 0) {
                this.A00 -= Math.min(r7, -r8);
            }
        }
    }

    public C4F(ZC zc) {
        this.A04 = zc;
        A03();
    }

    public final void A02() {
        int r0;
        if (this.A02) {
            r0 = this.A04.A04.A07();
        } else {
            r0 = this.A04.A04.A0A();
        }
        this.A00 = r0;
    }

    public final void A03() {
        this.A01 = -1;
        this.A00 = Integer.MIN_VALUE;
        this.A02 = false;
        this.A03 = false;
    }

    public final void A04(View view) {
        if (this.A02) {
            this.A00 = this.A04.A04.A0C(view) + this.A04.A04.A05();
        } else {
            this.A00 = this.A04.A04.A0F(view);
        }
        this.A01 = this.A04.A0p(view);
    }

    public final boolean A06(View view, C01124r c01124r) {
        C01004d c01004d = (C01004d) view.getLayoutParams();
        return !c01004d.A02() && c01004d.A00() >= 0 && c01004d.A00() < c01124r.A03();
    }

    public final String toString() {
        return A00(40, 21, 73) + this.A01 + A00(0, 14, 93) + this.A00 + A00(14, 17, 63) + this.A02 + A00(31, 9, 11) + this.A03 + '}';
    }
}
