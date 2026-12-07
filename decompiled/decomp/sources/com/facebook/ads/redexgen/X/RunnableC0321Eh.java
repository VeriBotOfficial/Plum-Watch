package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Eh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC0321Eh implements Runnable {
    public final /* synthetic */ C0322Ej A00;
    public final /* synthetic */ C0324El A01;
    public final /* synthetic */ InterfaceC0325Em A02;

    public RunnableC0321Eh(C0322Ej c0322Ej, InterfaceC0325Em interfaceC0325Em, C0324El c0324El) {
        this.A00 = c0322Ej;
        this.A02 = interfaceC0325Em;
        this.A01 = c0324El;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (K0.A02(this)) {
            return;
        }
        try {
            this.A02.AB8(this.A00.A00, this.A00.A01, this.A01);
        } catch (Throwable th) {
            K0.A00(th, this);
        }
    }
}
