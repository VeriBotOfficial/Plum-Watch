package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Cw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0290Cw {
    public final int A00;
    public final long A01;

    public C0290Cw(int r1, long j) {
        this.A00 = r1;
        this.A01 = j;
    }

    public static C0290Cw A00(InterfaceC0259Bb interfaceC0259Bb, C0394Hh c0394Hh) throws InterruptedException, IOException {
        interfaceC0259Bb.ADl(c0394Hh.A00, 0, 8);
        c0394Hh.A0Y(0);
        int r3 = c0394Hh.A08();
        long size = c0394Hh.A0K();
        return new C0290Cw(r3, size);
    }
}
