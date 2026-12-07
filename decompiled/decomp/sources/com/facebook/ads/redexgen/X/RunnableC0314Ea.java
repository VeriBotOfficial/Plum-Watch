package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ea, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC0314Ea implements Runnable {
    public final /* synthetic */ C0322Ej A00;
    public final /* synthetic */ InterfaceC0325Em A01;

    public RunnableC0314Ea(C0322Ej c0322Ej, InterfaceC0325Em interfaceC0325Em) {
        this.A00 = c0322Ej;
        this.A01 = interfaceC0325Em;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (K0.A02(this)) {
            return;
        }
        try {
            this.A01.AC5(this.A00.A00, this.A00.A01);
        } catch (Throwable th) {
            K0.A00(th, this);
        }
    }
}
