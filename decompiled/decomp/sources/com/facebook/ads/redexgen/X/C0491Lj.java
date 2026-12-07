package com.facebook.ads.redexgen.X;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Lj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0491Lj {
    public static C0491Lj A02;
    public final C0697Tp A00;
    public final C0493Ll A01;

    public C0491Lj(YA ya, Executor executor, C8F c8f) {
        this.A01 = new C0493Ll(ya);
        this.A00 = new C0697Tp(executor, c8f, ya);
    }

    private void A00() {
        this.A01.A03(this.A00);
    }

    public static void A01(YA ya, Executor executor, C8F c8f) {
        if (!IP.A1D(ya)) {
            return;
        }
        C0491Lj c0491Lj = A02;
        if (c0491Lj == null) {
            C0491Lj c0491Lj2 = new C0491Lj(ya, executor, c8f);
            A02 = c0491Lj2;
            c0491Lj2.A00();
            return;
        }
        c0491Lj.A02(c8f);
    }

    private void A02(C8F c8f) {
        this.A00.A07(c8f);
    }
}
