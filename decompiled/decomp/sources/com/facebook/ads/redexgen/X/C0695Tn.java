package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0695Tn implements N5 {
    public final /* synthetic */ InterfaceC0501Lt A00;
    public final /* synthetic */ C0693Tl A01;

    public C0695Tn(C0693Tl c0693Tl, InterfaceC0501Lt interfaceC0501Lt) {
        this.A01 = c0693Tl;
        this.A00 = interfaceC0501Lt;
    }

    @Override // com.facebook.ads.redexgen.X.N5
    public final void ACG(String str) {
        this.A01.A0A.setProgress(100);
        this.A01.A05 = false;
    }

    @Override // com.facebook.ads.redexgen.X.N5
    public final void ACI(String str) {
        this.A01.A05 = true;
        this.A01.A09.setUrl(str);
    }

    @Override // com.facebook.ads.redexgen.X.N5
    public final void ACa(int r2) {
        if (this.A01.A05) {
            this.A01.A0A.setProgress(r2);
        }
    }

    @Override // com.facebook.ads.redexgen.X.N5
    public final void ACf(String str) {
        this.A01.A09.setTitle(str);
    }

    @Override // com.facebook.ads.redexgen.X.N5
    public final void ACh() {
        this.A00.AAl(14);
    }
}
