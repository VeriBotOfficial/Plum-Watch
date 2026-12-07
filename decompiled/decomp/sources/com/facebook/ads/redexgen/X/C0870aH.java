package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0870aH implements InterfaceC00361n {
    public final /* synthetic */ C00291f A00;

    public C0870aH(C00291f c00291f) {
        this.A00 = c00291f;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00361n
    public final void ACM(AdError adError) {
        this.A00.A04.AAP(AdError.CACHE_ERROR);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00361n
    public final void ACN() {
        this.A00.A04.AAQ();
    }
}
