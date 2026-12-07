package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class CP {
    public final int A00;
    public final int A01;
    public final long A02;
    public final CM A03;
    public final int[] A04;
    public final int[] A05;
    public final long[] A06;
    public final long[] A07;

    public CP(CM cm, long[] jArr, int[] r6, int r7, long[] jArr2, int[] r9, long j) {
        HI.A03(r6.length == jArr2.length);
        HI.A03(jArr.length == jArr2.length);
        HI.A03(r9.length == jArr2.length);
        this.A03 = cm;
        this.A06 = jArr;
        this.A05 = r6;
        this.A00 = r7;
        this.A07 = jArr2;
        this.A04 = r9;
        this.A02 = j;
        this.A01 = jArr.length;
    }

    public final int A00(long j) {
        for (int i = C0409Hx.A0B(this.A07, j, true, false); i >= 0; i--) {
            int startIndex = this.A04[i];
            if ((startIndex & 1) != 0) {
                return i;
            }
        }
        return -1;
    }

    public final int A01(long j) {
        for (int i = C0409Hx.A0A(this.A07, j, true, false); i < startIndex; i++) {
            int startIndex = this.A04[i];
            if ((startIndex & 1) != 0) {
                return i;
            }
        }
        return -1;
    }
}
