package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class T2 extends K8 {
    public final /* synthetic */ C0533Na A00;

    public T2(C0533Na c0533Na) {
        this.A00 = c0533Na;
    }

    @Override // com.facebook.ads.redexgen.X.K8
    public final void A06() {
        if (this.A00.isPressed()) {
            C0533Na c0533Na = this.A00;
            c0533Na.postDelayed(this, c0533Na.A07);
        } else {
            this.A00.setPressed(true);
            C0533Na c0533Na2 = this.A00;
            c0533Na2.postOnAnimationDelayed(c0533Na2.A09, 250L);
        }
    }
}
