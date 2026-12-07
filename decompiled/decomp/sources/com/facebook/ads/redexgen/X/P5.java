package com.facebook.ads.redexgen.X;

import android.util.SparseArray;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class P5 {
    public final SparseArray<int[]> A00 = new SparseArray<>();

    public final void A00(int r2, int[] r3) {
        this.A00.put(r2, r3);
    }

    public final boolean A01(int r2) {
        return this.A00.indexOfKey(r2) >= 0;
    }

    public final int[] A02(int r2) {
        return this.A00.get(r2);
    }
}
