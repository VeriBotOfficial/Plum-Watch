package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdErrorType;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.a7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0860a7 extends K8 {
    public final /* synthetic */ C0898aj A00;
    public final /* synthetic */ C00411s A01;
    public final /* synthetic */ C0335Ew A02;

    public C0860a7(C0335Ew c0335Ew, C00411s c00411s, C0898aj c0898aj) {
        this.A02 = c0335Ew;
        this.A01 = c00411s;
        this.A00 = c0898aj;
    }

    @Override // com.facebook.ads.redexgen.X.K8
    public final void A06() {
        this.A02.A0P(this.A01);
        this.A02.A0M(this.A00);
        this.A02.A00 = null;
        JG jgA00 = JG.A00(AdErrorType.INTERSTITIAL_AD_TIMEOUT);
        this.A02.A0B.A0E().A4p(jgA00.A03().getErrorCode(), jgA00.A04());
        this.A02.A06.A0G(jgA00);
    }
}
