package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class DJ implements InterfaceC0766Wm {
    public final int A00;
    public final int A01;
    public final long A02;
    public final long A03;
    public final long A04;

    public DJ(long j, long j2, Bg bg) {
        this.A04 = j2;
        this.A01 = bg.A02;
        this.A00 = bg.A00;
        if (j == -1) {
            this.A02 = -1L;
            this.A03 = -9223372036854775807L;
        } else {
            this.A02 = j - j2;
            this.A03 = A7z(j);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0264Bj
    public final long A6k() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0264Bj
    public final Bi A7l(long j) {
        long j2 = this.A02;
        if (j2 == -1) {
            return new Bi(new C0265Bk(0L, this.A04));
        }
        long j3 = (((long) this.A00) * j) / 8000000;
        int r2 = this.A01;
        long jA0E = C0409Hx.A0E((j3 / ((long) r2)) * ((long) r2), 0L, j2 - ((long) r2));
        long j4 = this.A04 + jA0E;
        long jA7z = A7z(j4);
        C0265Bk seekPoint = new C0265Bk(jA7z, j4);
        if (jA7z < j) {
            long j5 = this.A02;
            int r8 = this.A01;
            if (jA0E != j5 - ((long) r8)) {
                long j6 = ((long) r8) + j4;
                return new Bi(seekPoint, new C0265Bk(A7z(j6), j6));
            }
        }
        return new Bi(seekPoint);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0766Wm
    public final long A7z(long j) {
        return ((Math.max(0L, j - this.A04) * 1000000) * 8) / ((long) this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0264Bj
    public final boolean A95() {
        return this.A02 != -1;
    }
}
