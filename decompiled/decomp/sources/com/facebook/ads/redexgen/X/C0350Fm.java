package com.facebook.ads.redexgen.X;

import android.util.SparseArray;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0350Fm {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final SparseArray<C0351Fn> A09;
    public final boolean A0A;

    public C0350Fm(int r1, boolean z, int r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10, SparseArray<C0351Fn> sparseArray) {
        this.A03 = r1;
        this.A0A = z;
        this.A08 = r3;
        this.A02 = r4;
        this.A04 = r5;
        this.A01 = r6;
        this.A00 = r7;
        this.A07 = r8;
        this.A06 = r9;
        this.A05 = r10;
        this.A09 = sparseArray;
    }

    public final void A00(C0350Fm c0350Fm) {
        if (c0350Fm == null) {
            return;
        }
        SparseArray<C0351Fn> sparseArray = c0350Fm.A09;
        for (int r3 = 0; r3 < sparseArray.size(); r3++) {
            SparseArray<C0351Fn> sparseArray2 = this.A09;
            int i = sparseArray.keyAt(r3);
            sparseArray2.put(i, sparseArray.valueAt(r3));
        }
    }
}
