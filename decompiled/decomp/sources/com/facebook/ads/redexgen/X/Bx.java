package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class Bx {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public boolean A04;
    public final byte[] A05 = new byte[10];

    public final void A00() {
        this.A04 = false;
    }

    public final void A01(InterfaceC0259Bb interfaceC0259Bb, int r5, int r6) throws InterruptedException, IOException {
        if (!this.A04) {
            interfaceC0259Bb.ADl(this.A05, 0, 10);
            interfaceC0259Bb.AEm();
            if (A8.A06(this.A05) == -1) {
                return;
            }
            this.A04 = true;
            this.A02 = 0;
        }
        if (this.A02 == 0) {
            this.A00 = r5;
            this.A01 = 0;
        }
        this.A01 += r6;
    }

    public final void A02(C0273Bw c0273Bw) {
        if (this.A04 && this.A02 > 0) {
            c0273Bw.A0W.AEs(this.A03, this.A00, this.A01, 0, c0273Bw.A0V);
            this.A02 = 0;
        }
    }

    public final void A03(C0273Bw c0273Bw, long j) {
        if (!this.A04) {
            return;
        }
        int r0 = this.A02;
        int r1 = r0 + 1;
        this.A02 = r1;
        if (r0 == 0) {
            this.A03 = j;
        }
        if (r1 < 16) {
            return;
        }
        c0273Bw.A0W.AEs(this.A03, this.A00, this.A01, 0, c0273Bw.A0V);
        this.A02 = 0;
    }
}
