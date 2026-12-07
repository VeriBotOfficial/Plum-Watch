package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0756Wb implements InterfaceC0264Bj {
    public final /* synthetic */ C0755Wa A00;

    public C0756Wb(C0755Wa c0755Wa) {
        this.A00 = c0755Wa;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0264Bj
    public final long A6k() {
        return this.A00.A0B.A03(this.A00.A07);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0264Bj
    public final Bi A7l(long granule) {
        if (granule != 0) {
            long jA04 = this.A00.A0B.A04(granule);
            C0755Wa c0755Wa = this.A00;
            return new Bi(new C0265Bk(granule, c0755Wa.A00(c0755Wa.A09, jA04, 30000L)));
        }
        return new Bi(new C0265Bk(0L, this.A00.A09));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0264Bj
    public final boolean A95() {
        return true;
    }
}
