package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0932bO {
    public final C0943bZ A00;
    public final C0941bX A01;

    public C0932bO(AbstractC0948be abstractC0948be, C0941bX c0941bX, C0943bZ c0943bZ) {
        this.A00 = c0943bZ;
        this.A01 = c0941bX;
        abstractC0948be.A02(new C0339Fa(c0941bX));
    }

    public static C0932bO A00(AbstractC0948be abstractC0948be, InterfaceC0952bi interfaceC0952bi, InterfaceC0360Fw interfaceC0360Fw) {
        C0943bZ c0943bZ = new C0943bZ();
        C0941bX viewpointScanner = new C0941bX(interfaceC0952bi, new G2(), interfaceC0360Fw, c0943bZ, new Handler(Looper.getMainLooper()));
        return new C0932bO(abstractC0948be, viewpointScanner, c0943bZ);
    }

    public final void A01(View view) {
        this.A00.A01(view);
    }

    public final void A02(View view, C0950bg c0950bg) {
        this.A00.A02(view, c0950bg);
    }

    public final void A03(InterfaceC0947bd interfaceC0947bd) {
        this.A01.A09(interfaceC0947bd);
    }

    public final void A04(InterfaceC0945bb interfaceC0945bb) {
        this.A01.A0A(interfaceC0945bb);
    }
}
