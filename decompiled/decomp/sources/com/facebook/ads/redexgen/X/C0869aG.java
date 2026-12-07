package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0869aG implements InterfaceC01355p {
    public final /* synthetic */ C00291f A00;

    public C0869aG(C00291f c00291f) {
        this.A00 = c00291f;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01355p
    public final void AAW() {
        this.A00.A04.AAQ();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01355p
    public final void AAX() {
        this.A00.A04.AAP(AdError.CACHE_ERROR);
    }
}
