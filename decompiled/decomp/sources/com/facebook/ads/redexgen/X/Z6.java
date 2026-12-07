package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class Z6 implements InterfaceC00933w {
    public final /* synthetic */ ED A00;

    public Z6(ED ed) {
        this.A00 = ed;
    }

    private final void A00(C00943x c00943x) {
        switch (c00943x.A00) {
            case 1:
                this.A00.A06.A1Q(this.A00, c00943x.A02, c00943x.A01);
                break;
            case 2:
                this.A00.A06.A1R(this.A00, c00943x.A02, c00943x.A01);
                break;
            case 4:
                this.A00.A06.A1T(this.A00, c00943x.A02, c00943x.A01, c00943x.A03);
                break;
            case 8:
                this.A00.A06.A1S(this.A00, c00943x.A02, c00943x.A01, 1);
                break;
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00933w
    public final AbstractC01154u A5e(int r5) {
        AbstractC01154u abstractC01154uA1G = this.A00.A1G(r5, true);
        if (abstractC01154uA1G == null || this.A00.A01.A0K(abstractC01154uA1G.A0H)) {
            return null;
        }
        return abstractC01154uA1G;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00933w
    public final void A9z(int r3, int r4, Object obj) {
        this.A00.A1g(r3, r4, obj);
        this.A00.A0H = true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00933w
    public final void AAJ(int r3, int r4) {
        this.A00.A1d(r3, r4);
        this.A00.A0G = true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00933w
    public final void AAK(int r3, int r4) {
        this.A00.A1e(r3, r4);
        this.A00.A0G = true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00933w
    public final void AAL(int r3, int r4) {
        this.A00.A1h(r3, r4, true);
        this.A00.A0G = true;
        this.A00.A0s.A00 += r4;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00933w
    public final void AAM(int r3, int r4) {
        this.A00.A1h(r3, r4, false);
        this.A00.A0G = true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00933w
    public final void AB4(C00943x c00943x) {
        A00(c00943x);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00933w
    public final void AB6(C00943x c00943x) {
        A00(c00943x);
    }
}
