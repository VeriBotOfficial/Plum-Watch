package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Er, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0330Er {
    public C0330Er A00;
    public GT A01;
    public boolean A02;
    public final long A03;
    public final long A04;

    public C0330Er(long j, int r5) {
        this.A04 = j;
        this.A03 = ((long) r5) + j;
    }

    public final int A00(long j) {
        return ((int) (j - this.A04)) + this.A01.A00;
    }

    public final C0330Er A01() {
        this.A01 = null;
        C0330Er c0330Er = this.A00;
        this.A00 = null;
        return c0330Er;
    }

    public final void A02(GT gt, C0330Er c0330Er) {
        this.A01 = gt;
        this.A00 = c0330Er;
        this.A02 = true;
    }
}
