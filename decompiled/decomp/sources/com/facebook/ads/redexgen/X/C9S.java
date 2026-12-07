package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9S, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9S {
    public int A00;
    public int A01;
    public C02139e A02;
    public boolean A03;

    public C9S() {
    }

    public final void A03(int r2) {
        this.A01 += r2;
    }

    public final void A04(int r4) {
        if (this.A03 && this.A00 != 4) {
            HI.A03(r4 == 4);
        } else {
            this.A03 = true;
            this.A00 = r4;
        }
    }

    public final void A05(C02139e c02139e) {
        this.A02 = c02139e;
        this.A01 = 0;
        this.A03 = false;
    }

    public final boolean A06(C02139e c02139e) {
        return c02139e != this.A02 || this.A01 > 0 || this.A03;
    }
}
