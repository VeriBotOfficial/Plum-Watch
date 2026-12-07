package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC0942bY implements Runnable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C0941bX A01;

    public RunnableC0942bY(C0941bX c0941bX, int r2) {
        this.A01 = c0941bX;
        this.A00 = r2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (K0.A02(this)) {
            return;
        }
        try {
            if (this.A01.A01) {
                C0941bX c0941bX = this.A01;
                c0941bX.A04(c0941bX.A05.AAE());
                this.A01.A04.postDelayed(this.A01.A09, this.A00);
            }
        } catch (Throwable th) {
            K0.A00(th, this);
        }
    }
}
