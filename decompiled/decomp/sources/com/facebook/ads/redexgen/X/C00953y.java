package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3y, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C00953y {
    public static byte[] A02;
    public static String[] A03 = {"bULQ32o9JJN83aCucFVWf9xMaMFfdsau", "BEVDZxUetTHXZyMQk8onv0fPj1ZBZ1Qa", "0vYpub5LBkfCpAgXclsnPo1", "vVWBcEJQjEsfNalmzVe1r7miASaPIW1B", "LFkzDQh", "g5RhG8eWHWtWI7ENz9qYtKd", "50dEOoYhOQRa91fvkd77j3svvS12NHRj", "eQbNRdF"};
    public long A00 = 0;
    public C00953y A01;

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 5);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{-34, -34};
    }

    static {
        A02();
    }

    private void A01() {
        if (this.A01 == null) {
            this.A01 = new C00953y();
        }
    }

    public final int A03(int r7) {
        C00953y c00953y = this.A01;
        if (c00953y == null) {
            if (r7 >= 64) {
                return Long.bitCount(this.A00);
            }
            return Long.bitCount(this.A00 & ((1 << r7) - 1));
        }
        if (r7 < 64) {
            return Long.bitCount(this.A00 & ((1 << r7) - 1));
        }
        return c00953y.A03(r7 - 64) + Long.bitCount(this.A00);
    }

    public final void A04() {
        this.A00 = 0L;
        C00953y c00953y = this.A01;
        if (c00953y != null) {
            c00953y.A04();
        }
    }

    public final void A05(int r7) {
        if (r7 >= 64) {
            C00953y c00953y = this.A01;
            if (c00953y != null) {
                c00953y.A05(r7 - 64);
                return;
            }
            return;
        }
        long j = this.A00 & ((1 << r7) ^ (-1));
        if (A03[1].charAt(31) != 'a') {
            throw new RuntimeException();
        }
        String[] strArr = A03;
        strArr[6] = "FQtQPqX5zshXn4VmNwTVsnzPJS3Krcw4";
        strArr[3] = "mEVd87EgPvtBoIzzDeJnjIPIOSUL2jIs";
        this.A00 = j;
    }

    public final void A06(int r5) {
        if (r5 >= 64) {
            A01();
            this.A01.A06(r5 - 64);
        } else {
            this.A00 |= 1 << r5;
        }
    }

    public final void A07(int r12, boolean z) {
        if (r12 >= 64) {
            A01();
            this.A01.A07(r12 - 64, z);
            return;
        }
        long j = this.A00;
        boolean z2 = (Long.MIN_VALUE & j) != 0;
        long j2 = (1 << r12) - 1;
        this.A00 = (j & j2) | ((j & ((-1) ^ j2)) << 1);
        if (z) {
            A06(r12);
        } else {
            A05(r12);
        }
        if (!z2 && this.A01 == null) {
            return;
        }
        A01();
        this.A01.A07(0, z2);
    }

    public final boolean A08(int r6) {
        if (r6 < 64) {
            return (this.A00 & (1 << r6)) != 0;
        }
        A01();
        return this.A01.A08(r6 - 64);
    }

    public final boolean A09(int r16) {
        if (r16 >= 64) {
            A01();
            return this.A01.A09(r16 - 64);
        }
        long j = 1 << r16;
        long j2 = this.A00;
        boolean z = (j2 & j) != 0;
        long j3 = j2 & (j ^ (-1));
        this.A00 = j3;
        long j4 = j - 1;
        long mask = j3 & j4;
        long before = Long.rotateRight(j3 & ((-1) ^ j4), 1);
        this.A00 = mask | before;
        C00953y c00953y = this.A01;
        if (c00953y != null) {
            if (c00953y.A08(0)) {
                A06(63);
            }
            this.A01.A09(0);
        }
        return z;
    }

    public final String toString() {
        if (this.A01 != null) {
            return this.A01.toString() + A00(0, 2, 97) + Long.toBinaryString(this.A00);
        }
        long j = this.A00;
        if (A03[1].charAt(31) != 'a') {
            throw new RuntimeException();
        }
        String[] strArr = A03;
        strArr[2] = "hJ9KUEYMHtIt6rT1Ez0KfdL";
        strArr[5] = "B6CHA8tZa8vt0H5l4hWvu9Y";
        return Long.toBinaryString(j);
    }
}
