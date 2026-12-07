package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class ID implements Runnable {
    public final /* synthetic */ C0252Au A00;
    public final /* synthetic */ IK A01;

    public ID(IK r1, C0252Au c0252Au) {
        this.A01 = r1;
        this.A00 = c0252Au;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (K0.A02(this)) {
            return;
        }
        try {
            this.A01.A01.ADM(this.A00);
        } catch (Throwable th) {
            K0.A00(th, this);
        }
    }
}
