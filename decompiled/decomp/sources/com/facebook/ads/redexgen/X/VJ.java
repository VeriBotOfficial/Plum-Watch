package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class VJ implements GU {
    public static byte[] A08;
    public int A00;
    public int A01;
    public int A02;
    public GT[] A03;
    public final int A04;
    public final boolean A05;
    public final byte[] A06;
    public final GT[] A07;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 19);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A08 = new byte[]{100, 104, 40, 19, 24, 5, 13, 24, 30, 9, 24, 25, 93, 28, 17, 17, 18, 30, 28, 9, 20, 18, 19, 71, 93};
    }

    public VJ(boolean z, int r3) {
        this(z, r3, 0);
    }

    public VJ(boolean z, int r8, int r9) {
        HI.A03(r8 > 0);
        HI.A03(r9 >= 0);
        this.A05 = z;
        this.A04 = r8;
        this.A01 = r9;
        this.A03 = new GT[r9 + 100];
        if (r9 > 0) {
            this.A06 = new byte[r9 * r8];
            for (int r4 = 0; r4 < r9; r4++) {
                this.A03[r4] = new GT(this.A06, r4 * r8);
            }
        } else {
            this.A06 = null;
        }
        this.A07 = new GT[1];
    }

    public final synchronized int A02() {
        return this.A00 * this.A04;
    }

    public final synchronized void A03() {
        if (this.A05) {
            A04(0);
        }
    }

    public final synchronized void A04(int r2) {
        boolean targetBufferSizeReduced = r2 < this.A02;
        this.A02 = r2;
        if (targetBufferSizeReduced) {
            AFy();
        }
    }

    @Override // com.facebook.ads.redexgen.X.GU
    public final synchronized GT A3T() {
        GT gt;
        this.A00++;
        int r0 = this.A01;
        if (r0 > 0) {
            GT[] gtArr = this.A03;
            int r2 = r0 - 1;
            this.A01 = r2;
            gt = gtArr[r2];
            gtArr[r2] = null;
        } else {
            gt = new GT(new byte[this.A04], 0);
        }
        return gt;
    }

    @Override // com.facebook.ads.redexgen.X.GU
    public final int A76() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.X.GU
    public final synchronized void AEP(GT gt) {
        GT[] gtArr = this.A07;
        gtArr[0] = gt;
        AEQ(gtArr);
    }

    @Override // com.facebook.ads.redexgen.X.GU
    public final synchronized void AEQ(GT[] gtArr) {
        int r3 = this.A01;
        int length = gtArr.length + r3;
        GT[] gtArr2 = this.A03;
        if (length >= gtArr2.length) {
            this.A03 = (GT[]) Arrays.copyOf(gtArr2, Math.max(gtArr2.length * 2, r3 + gtArr.length));
        }
        for (GT gt : gtArr) {
            if (gt.A01 == this.A06 || gt.A01.length == this.A04) {
                GT[] gtArr3 = this.A03;
                int r1 = this.A01;
                this.A01 = r1 + 1;
                gtArr3[r1] = gt;
            } else {
                throw new IllegalArgumentException(A00(2, 23, 110) + System.identityHashCode(gt.A01) + A00(0, 2, 91) + System.identityHashCode(this.A06) + A00(0, 2, 91) + gt.A01.length + A00(0, 2, 91) + this.A04);
            }
        }
        this.A00 -= gtArr.length;
        notifyAll();
    }

    @Override // com.facebook.ads.redexgen.X.GU
    public final synchronized void AFy() {
        int r1 = C0409Hx.A04(this.A02, this.A04);
        int targetAllocationCount = this.A00;
        int highIndex = Math.max(0, r1 - targetAllocationCount);
        int targetAvailableCount = this.A01;
        if (highIndex >= targetAvailableCount) {
            return;
        }
        if (this.A06 != null) {
            int lowIndex = 0;
            int r6 = targetAvailableCount - 1;
            while (lowIndex <= r6) {
                GT highAllocation = this.A03[lowIndex];
                if (highAllocation.A01 == this.A06) {
                    lowIndex++;
                } else {
                    GT lowAllocation = this.A03[r6];
                    if (lowAllocation.A01 != this.A06) {
                        r6--;
                    } else {
                        GT[] gtArr = this.A03;
                        gtArr[lowIndex] = lowAllocation;
                        int targetAllocationCount2 = r6 - 1;
                        gtArr[r6] = highAllocation;
                        r6 = targetAllocationCount2;
                        lowIndex++;
                    }
                }
            }
            highIndex = Math.max(highIndex, lowIndex);
            int targetAllocationCount3 = this.A01;
            if (highIndex >= targetAllocationCount3) {
                return;
            }
        }
        Arrays.fill(this.A03, highIndex, this.A01, (Object) null);
        this.A01 = highIndex;
    }
}
