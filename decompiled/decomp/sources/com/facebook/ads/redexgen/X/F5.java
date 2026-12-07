package com.facebook.ads.redexgen.X;

import android.net.Uri;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class F5 {
    public final int A00;
    public final int[] A01;
    public final long[] A02;
    public final Uri[] A03;

    public F5() {
        this(-1, new int[0], new Uri[0], new long[0]);
    }

    public F5(int r3, int[] r4, Uri[] uriArr, long[] jArr) {
        HI.A03(r4.length == uriArr.length);
        this.A00 = r3;
        this.A01 = r4;
        this.A03 = uriArr;
        this.A02 = jArr;
    }

    public final int A00() {
        return A01(-1);
    }

    public final int A01(int r4) {
        int r1;
        int r2 = r4 + 1;
        while (true) {
            int[] r3 = this.A01;
            int nextAdIndexToPlay = r3.length;
            if (r2 >= nextAdIndexToPlay || (r1 = r3[r2]) == 0 || r1 == 1) {
                break;
            }
            r2++;
        }
        return r2;
    }

    public final boolean A02() {
        return this.A00 == -1 || A00() < this.A00;
    }
}
