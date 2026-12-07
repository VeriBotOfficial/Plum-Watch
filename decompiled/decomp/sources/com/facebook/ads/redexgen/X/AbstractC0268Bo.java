package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC0268Bo {
    public final InterfaceC0267Bm A00;

    public abstract void A0B(C0394Hh c0394Hh, long j) throws C02129d;

    public abstract boolean A0C(C0394Hh c0394Hh) throws C02129d;

    public AbstractC0268Bo(InterfaceC0267Bm interfaceC0267Bm) {
        this.A00 = interfaceC0267Bm;
    }

    public final void A00(C0394Hh c0394Hh, long j) throws C02129d {
        if (A0C(c0394Hh)) {
            A0B(c0394Hh, j);
        }
    }
}
