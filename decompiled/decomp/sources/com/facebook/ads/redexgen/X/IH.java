package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class IH implements Runnable {
    public final /* synthetic */ float A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ int A03;
    public final /* synthetic */ IK A04;

    public IH(IK r1, int r2, int r3, int r4, float f) {
        this.A04 = r1;
        this.A03 = r2;
        this.A01 = r3;
        this.A02 = r4;
        this.A00 = f;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (K0.A02(this)) {
            return;
        }
        try {
            this.A04.A01.ADV(this.A03, this.A01, this.A02, this.A00);
        } catch (Throwable th) {
            K0.A00(th, this);
        }
    }
}
