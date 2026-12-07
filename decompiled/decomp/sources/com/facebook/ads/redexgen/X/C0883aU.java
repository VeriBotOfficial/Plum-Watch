package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0883aU implements NK {
    public final /* synthetic */ int A00;
    public final /* synthetic */ AbstractC0882aT A01;
    public final /* synthetic */ UJ A02;

    public C0883aU(AbstractC0882aT abstractC0882aT, int r2, UJ uj) {
        this.A01 = abstractC0882aT;
        this.A00 = r2;
        this.A02 = uj;
    }

    @Override // com.facebook.ads.redexgen.X.NK
    public final void ABX(boolean z) {
        if (this.A00 == 0) {
            this.A02.A1Z(this.A01.A04);
        }
        this.A02.A1c(z, true);
    }
}
