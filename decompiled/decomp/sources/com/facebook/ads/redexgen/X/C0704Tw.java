package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0704Tw implements LB {
    public int A00;
    public final LB A01;

    public C0704Tw(LB lb, int r2) {
        this.A01 = lb;
        this.A00 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.LB
    public final void ADy(String str) {
        if (this.A00 > 0) {
            this.A01.ADy(str);
            this.A00--;
        }
    }

    @Override // com.facebook.ads.redexgen.X.LB
    public final void flush() {
        this.A01.flush();
    }
}
