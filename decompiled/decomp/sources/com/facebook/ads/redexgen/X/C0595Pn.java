package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0595Pn implements InterfaceC0590Ph {
    public final View A00;
    public final YA A01;

    public C0595Pn(YA ya, View view) {
        this.A01 = ya;
        this.A00 = view;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0590Ph
    public final double A8B() {
        C0610Qc result = C0609Qb.A0E(this.A00, 0, this.A01);
        return result.A00();
    }
}
