package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdErrorType;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ap, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0904ap implements InterfaceC01355p {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C0899ak A01;
    public final /* synthetic */ C0899ak A02;
    public final /* synthetic */ C8G A03;

    public C0904ap(C0899ak c0899ak, int r2, C8G c8g, C0899ak c0899ak2) {
        this.A01 = c0899ak;
        this.A00 = r2;
        this.A03 = c8g;
        this.A02 = c0899ak2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01355p
    public final void AAW() {
        this.A01.A0B(this.A00, this.A03);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01355p
    public final void AAX() {
        this.A01.A00.ABm(this.A02, JG.A00(AdErrorType.NO_FILL));
    }
}
