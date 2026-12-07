package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class ZD implements InterfaceC00974a {
    public static byte[] A04;
    public static String[] A05 = {"yYJ6SOT3uDFyj2TBTti7WWfRsn28EaA0", "ibfMp1J9gSZsYrxVf4NvaZx8D9JO1QBg", "rjgnGVcZwB7yGoiyculy9B4zYqmoHpCR", "", "BFeMqfRovMahqpkErO60kJAdny9RRdno", "ZwvbtEc0kmFFJCTTqnK3GQ6ySyfI7Whf", "3RaP0tr92GxZHPCEm9", "lHI5DV8"};
    public int A00;
    public int A01;
    public int A02;
    public int[] A03;

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 83);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{-87, -66, -42, -52, -46, -47, 125, -51, -52, -48, -58, -47, -58, -52, -53, -48, 125, -54, -46, -48, -47, 125, -65, -62, 125, -53, -52, -53, -118, -53, -62, -60, -66, -47, -58, -45, -62, -60, -35, -20, -39, -32, -108, -40, -35, -25, -24, -43, -30, -41, -39, -108, -31, -23, -25, -24, -108, -42, -39, -108, -30, -29, -30, -95, -30, -39, -37, -43, -24, -35, -22, -39};
    }

    static {
        A01();
    }

    public final void A02() {
        int[] r4 = this.A03;
        if (r4 != null) {
            if (A05[7].length() != 7) {
                throw new RuntimeException();
            }
            A05[7] = "V5jR13F";
            Arrays.fill(r4, -1);
        }
        this.A00 = 0;
    }

    public final void A03(int r1, int r2) {
        this.A01 = r1;
        this.A02 = r2;
    }

    public final void A04(ED ed, boolean z) {
        this.A00 = 0;
        int[] r1 = this.A03;
        if (r1 != null) {
            Arrays.fill(r1, -1);
        }
        AbstractC00994c abstractC00994c = ed.A06;
        if (ed.A04 != null && abstractC00994c != null && abstractC00994c.A1Y()) {
            if (z) {
                boolean zA0J = ed.A00.A0J();
                String[] strArr = A05;
                if (strArr[0].charAt(30) != strArr[5].charAt(30)) {
                    A05[7] = "b5aEeD0";
                    if (!zA0J) {
                        abstractC00994c.A1v(ed.A04.A0D(), this);
                    }
                }
                throw new RuntimeException();
            }
            if (!ed.A1u()) {
                abstractC00994c.A1u(this.A01, this.A02, ed.A0s, this);
            }
            int r5 = this.A00;
            int r4 = abstractC00994c.A00;
            String[] strArr2 = A05;
            if (strArr2[3].length() != strArr2[6].length()) {
                A05[7] = "TjVTm35";
                if (r5 > r4) {
                    abstractC00994c.A00 = this.A00;
                    abstractC00994c.A08 = z;
                    ed.A0r.A0O();
                    return;
                }
                return;
            }
            throw new RuntimeException();
        }
    }

    public final boolean A05(int r5) {
        if (this.A03 != null) {
            int r2 = this.A00 * 2;
            for (int i = 0; i < r2; i += 2) {
                int count = this.A03[i];
                if (count == r5) {
                    String[] strArr = A05;
                    String str = strArr[0];
                    String str2 = strArr[5];
                    int i2 = str.charAt(30);
                    int count2 = str2.charAt(30);
                    if (i2 == count2) {
                        throw new RuntimeException();
                    }
                    A05[2] = "SVfMGWcG5IEJEA83X9P3956xbutBXkdM";
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00974a
    public final void A3O(int r6, int r7) {
        if (r6 >= 0) {
            if (r7 >= 0) {
                int r4 = this.A00 * 2;
                int[] r0 = this.A03;
                if (r0 == null) {
                    int[] r1 = new int[4];
                    this.A03 = r1;
                    Arrays.fill(r1, -1);
                } else {
                    int storagePosition = r0.length;
                    if (r4 >= storagePosition) {
                        int[] r3 = this.A03;
                        int storagePosition2 = r4 * 2;
                        int[] r2 = new int[storagePosition2];
                        this.A03 = r2;
                        System.arraycopy(r3, 0, r2, 0, r3.length);
                    }
                }
                int[] r5 = this.A03;
                r5[r4] = r6;
                int storagePosition3 = r4 + 1;
                r5[storagePosition3] = r7;
                int storagePosition4 = this.A00;
                this.A00 = storagePosition4 + 1;
                return;
            }
            throw new IllegalArgumentException(A00(37, 35, 33));
        }
        throw new IllegalArgumentException(A00(0, 37, 10));
    }
}
