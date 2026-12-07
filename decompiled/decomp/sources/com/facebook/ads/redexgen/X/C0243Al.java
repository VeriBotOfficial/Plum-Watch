package com.facebook.ads.redexgen.X;

import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdListener;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Al, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0243Al implements UI {
    public NativeAdBase A00;
    public NativeAdListener A01;

    public C0243Al(NativeAdListener nativeAdListener, NativeAdBase nativeAdBase) {
        this.A01 = nativeAdListener;
        this.A00 = nativeAdBase;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0431Iu
    public final void AAN() {
        C0459Jz.A00(new UE(this));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0431Iu
    public final void AAR() {
        C0459Jz.A00(new UF(this));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0431Iu
    public final void ABH(JG jg) {
        C0459Jz.A00(new UH(this, jg));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0431Iu
    public final void ABy() {
        C0459Jz.A00(new UD(this));
    }

    @Override // com.facebook.ads.redexgen.X.UI
    public final void AC3() {
        C0459Jz.A00(new UG(this));
    }
}
