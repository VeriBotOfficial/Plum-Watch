package com.facebook.ads.redexgen.X;

import android.util.SparseArray;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0352Fo {
    public Fi A00;
    public C0348Fk A01;
    public final int A02;
    public final int A03;
    public final SparseArray<C0350Fm> A08 = new SparseArray<>();
    public final SparseArray<C0346Fh> A06 = new SparseArray<>();
    public final SparseArray<C0347Fj> A07 = new SparseArray<>();
    public final SparseArray<C0346Fh> A04 = new SparseArray<>();
    public final SparseArray<C0347Fj> A05 = new SparseArray<>();

    public C0352Fo(int r2, int r3) {
        this.A03 = r2;
        this.A02 = r3;
    }

    public final void A00() {
        this.A08.clear();
        this.A06.clear();
        this.A07.clear();
        this.A04.clear();
        this.A05.clear();
        this.A00 = null;
        this.A01 = null;
    }
}
