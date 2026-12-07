package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class W2 implements InterfaceC0264Bj {
    public long A00;
    public long A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;

    public W2(int r1, int r2, int r3, int r4, int r5, int r6) {
        this.A06 = r1;
        this.A07 = r2;
        this.A02 = r3;
        this.A04 = r4;
        this.A03 = r5;
        this.A05 = r6;
    }

    public final int A00() {
        return this.A07 * this.A03 * this.A06;
    }

    public final int A01() {
        return this.A04;
    }

    public final int A02() {
        return this.A05;
    }

    public final int A03() {
        return this.A06;
    }

    public final int A04() {
        return this.A07;
    }

    public final long A05(long j) {
        long positionOffset = Math.max(0L, j - this.A01);
        long j2 = 1000000 * positionOffset;
        long positionOffset2 = this.A02;
        return j2 / positionOffset2;
    }

    public final void A06(long j, long j2) {
        this.A01 = j;
        this.A00 = j2;
    }

    public final boolean A07() {
        return (this.A01 == 0 || this.A00 == 0) ? false : true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0264Bj
    public final long A6k() {
        long j = 1000000 * (this.A00 / ((long) this.A04));
        long numFrames = this.A07;
        return j / numFrames;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0264Bj
    public final Bi A7l(long j) {
        long j2 = (((long) this.A02) * j) / 1000000;
        int r2 = this.A04;
        long positionOffset = r2;
        long j3 = j2 / positionOffset;
        long positionOffset2 = r2;
        long jA0E = C0409Hx.A0E(j3 * positionOffset2, 0L, this.A00 - ((long) r2));
        long j4 = this.A01 + jA0E;
        long jA05 = A05(j4);
        C0265Bk seekPoint = new C0265Bk(jA05, j4);
        if (jA05 < j) {
            long j5 = this.A00;
            int r5 = this.A04;
            if (jA0E != j5 - ((long) r5)) {
                long seekTimeUs = ((long) r5) + j4;
                long seekPosition = A05(seekTimeUs);
                return new Bi(seekPoint, new C0265Bk(seekPosition, seekTimeUs));
            }
        }
        return new Bi(seekPoint);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0264Bj
    public final boolean A95() {
        return true;
    }
}
