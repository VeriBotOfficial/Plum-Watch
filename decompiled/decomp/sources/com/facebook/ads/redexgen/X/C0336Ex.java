package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ex, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0336Ex extends AbstractC0862a9 {
    public View A00;
    public C0313Dz A01;

    public C0336Ex(C0313Dz c0313Dz, C00401r c00401r) {
        super(c0313Dz, c00401r);
        this.A01 = c0313Dz;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0862a9
    public final void A0L() {
        if (this.A00 != null) {
            this.A01.A0E().A3u();
            this.A06.A0E(this.A00);
        } else {
            this.A01.A0E().A3v();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0862a9
    public final void A0N(InterfaceC00120o interfaceC00120o, C8F c8f, C8D c8d, C00411s c00411s) {
        this.A01.A0E().A3o();
        C0899ak c0899ak = (C0899ak) interfaceC00120o;
        C0865aC c0865aC = new C0865aC(this, c00411s, c0899ak);
        A0E().postDelayed(c0865aC, c8f.A05().A05());
        c0899ak.A0I(this.A01, this.A08, this.A07.A07, new C0864aB(this, c0865aC), c00411s);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0862a9
    public final void A0Q(String str) {
        this.A01.A0E().A3t(str != null);
        super.A0Q(str);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0862a9
    public final void A0T(boolean z) {
        super.A0T(z);
        this.A00 = null;
    }
}
