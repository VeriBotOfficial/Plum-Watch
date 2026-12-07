package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0820Yq extends AbstractRunnableC0455Jv {
    public final /* synthetic */ C0817Yn A00;

    public C0820Yq(C0817Yn c0817Yn) {
        this.A00 = c0817Yn;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0455Jv
    public final void A01() {
        if (this.A00.A01.A06() != null) {
            this.A00.A01.A06().onAdLoaded(this.A00.A01.A07());
        }
    }
}
