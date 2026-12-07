package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0821Yr extends AbstractRunnableC0455Jv {
    public final /* synthetic */ C0817Yn A00;
    public final /* synthetic */ JG A01;

    public C0821Yr(C0817Yn c0817Yn, JG jg) {
        this.A00 = c0817Yn;
        this.A01 = jg;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0455Jv
    public final void A01() {
        if (this.A00.A01.A06() != null) {
            this.A00.A01.A06().onError(this.A00.A01.A07(), C0465Kf.A00(this.A01));
        }
    }
}
