package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ew, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0335Ew extends AbstractC0862a9 {
    public C0335Ew(YA ya, C00401r c00401r) {
        super(ya, c00401r);
    }

    private C0859a6 A00(Runnable runnable) {
        return new C0859a6(this, runnable);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0862a9
    public final C1C A0F() {
        C0898aj successfullyLoadedAdapter = (C0898aj) this.A01;
        if (successfullyLoadedAdapter != null) {
            return successfullyLoadedAdapter.A09();
        }
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0862a9
    public final void A0L() {
        C0898aj interstitialAdapter = (C0898aj) this.A01;
        interstitialAdapter.A0B();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0862a9
    public final void A0N(InterfaceC00120o interfaceC00120o, C8F c8f, C8D c8d, C00411s c00411s) {
        C0898aj c0898aj = (C0898aj) interfaceC00120o;
        C0860a7 c0860a7 = new C0860a7(this, c00411s, c0898aj);
        A0E().postDelayed(c0860a7, c8f.A05().A05());
        c0898aj.A0A(this.A0B, A00(c0860a7), c00411s, this.A07.A0A, this.A07.A04, this.A07.A05, this.A07.A02);
    }
}
