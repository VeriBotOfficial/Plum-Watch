package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ec, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC0316Ec implements Runnable {
    public final /* synthetic */ C0322Ej A00;
    public final /* synthetic */ C0323Ek A01;
    public final /* synthetic */ C0324El A02;
    public final /* synthetic */ InterfaceC0325Em A03;

    public RunnableC0316Ec(C0322Ej c0322Ej, InterfaceC0325Em interfaceC0325Em, C0323Ek c0323Ek, C0324El c0324El) {
        this.A00 = c0322Ej;
        this.A03 = interfaceC0325Em;
        this.A01 = c0323Ek;
        this.A02 = c0324El;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (K0.A02(this)) {
            return;
        }
        try {
            this.A03.ABq(this.A00.A00, this.A00.A01, this.A01, this.A02);
        } catch (Throwable th) {
            K0.A00(th, this);
        }
    }
}
