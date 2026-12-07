package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ee, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC0318Ee implements Runnable {
    public final /* synthetic */ C0322Ej A00;
    public final /* synthetic */ C0323Ek A01;
    public final /* synthetic */ C0324El A02;
    public final /* synthetic */ InterfaceC0325Em A03;
    public final /* synthetic */ IOException A04;
    public final /* synthetic */ boolean A05;

    public RunnableC0318Ee(C0322Ej c0322Ej, InterfaceC0325Em interfaceC0325Em, C0323Ek c0323Ek, C0324El c0324El, IOException iOException, boolean z) {
        this.A00 = c0322Ej;
        this.A03 = interfaceC0325Em;
        this.A01 = c0323Ek;
        this.A02 = c0324El;
        this.A04 = iOException;
        this.A05 = z;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (K0.A02(this)) {
            return;
        }
        try {
            this.A03.ABt(this.A00.A00, this.A00.A01, this.A01, this.A02, this.A04, this.A05);
        } catch (Throwable th) {
            K0.A00(th, this);
        }
    }
}
