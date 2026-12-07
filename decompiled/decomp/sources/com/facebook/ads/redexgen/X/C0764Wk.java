package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0764Wk extends C1 {
    public static byte[] A03;
    public final long A00;
    public final List<C0764Wk> A01;
    public final List<C0763Wj> A02;

    static {
        A05();
    }

    public static String A04(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 42);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A03 = new byte[]{12, 79, 67, 66, 88, 77, 69, 66, 73, 94, 95, 22, 12, 79, 3, 10, 14, 25, 10, 28, 85, 79};
    }

    public C0764Wk(int r2, long j) {
        super(r2);
        this.A00 = j;
        this.A02 = new ArrayList();
        this.A01 = new ArrayList();
    }

    public final C0764Wk A06(int r5) {
        int size = this.A01.size();
        for (int r2 = 0; r2 < size; r2++) {
            C0764Wk c0764Wk = this.A01.get(r2);
            int childrenSize = ((C1) c0764Wk).A00;
            if (childrenSize == r5) {
                return c0764Wk;
            }
        }
        return null;
    }

    public final C0763Wj A07(int r5) {
        int size = this.A02.size();
        for (int r2 = 0; r2 < size; r2++) {
            C0763Wj c0763Wj = this.A02.get(r2);
            int childrenSize = ((C1) c0763Wj).A00;
            if (childrenSize == r5) {
                return c0763Wj;
            }
        }
        return null;
    }

    public final void A08(C0764Wk c0764Wk) {
        this.A01.add(c0764Wk);
    }

    public final void A09(C0763Wj c0763Wj) {
        this.A02.add(c0763Wj);
    }

    @Override // com.facebook.ads.redexgen.X.C1
    public final String toString() {
        return C1.A02(super.A00) + A04(13, 9, 69) + Arrays.toString(this.A02.toArray()) + A04(0, 13, 6) + Arrays.toString(this.A01.toArray());
    }
}
