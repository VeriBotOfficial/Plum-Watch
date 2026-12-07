package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ds, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC0306Ds implements Runnable {
    public final /* synthetic */ RunnableC0309Dv A00;

    public RunnableC0306Ds(RunnableC0309Dv runnableC0309Dv) {
        this.A00 = runnableC0309Dv;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (K0.A02(this)) {
            return;
        }
        try {
            this.A00.A0F(5, 3);
        } catch (Throwable th) {
            K0.A00(th, this);
        }
    }
}
