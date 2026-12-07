package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WE implements InterfaceC0278Cg {
    public static String[] A0C = {"M8nxhoQeDkjHEk3tjnypaUsJeky9pUPe", "22wDV1USJ2tZABUEWkFG7fElxPqoDepQ", "WSXmuBny7XXEQ4s813c9BSbsqOjqSskJ", "KVrLQEQFGtTXAXMopyF5dj", "jUO9kFQXOuNF5MkzWpfFf35Wzr3tp3jj", "UgJN", "fATsZHYNQKGGAXuN", "X77CUtb4yEwh8nH4MH"};
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public InterfaceC0267Bm A05;
    public String A06;
    public boolean A07;
    public boolean A08;
    public final Bg A09;
    public final C0394Hh A0A;
    public final String A0B;

    public WE() {
        this(null);
    }

    public WE(String str) {
        this.A02 = 0;
        C0394Hh c0394Hh = new C0394Hh(4);
        this.A0A = c0394Hh;
        c0394Hh.A00[0] = -1;
        this.A09 = new Bg();
        this.A0B = str;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    private void A00(C0394Hh c0394Hh) {
        boolean z;
        byte[] bArr = c0394Hh.A00;
        int r7 = c0394Hh.A07();
        for (int r5 = c0394Hh.A06(); r5 < r7; r5++) {
            int startOffset = bArr[r5];
            boolean z2 = (startOffset & 255) == 255;
            if (this.A08) {
                int startOffset2 = bArr[r5];
                if ((startOffset2 & 224) == 224) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            this.A08 = z2;
            if (z) {
                c0394Hh.A0Y(r5 + 1);
                this.A08 = false;
                this.A0A.A00[1] = bArr[r5];
                this.A00 = 2;
                this.A02 = 1;
                return;
            }
        }
        c0394Hh.A0Y(r7);
    }

    private void A01(C0394Hh c0394Hh) {
        int r1 = Math.min(c0394Hh.A04(), this.A01 - this.A00);
        this.A05.AEr(c0394Hh, r1);
        int bytesToRead = this.A00 + r1;
        this.A00 = bytesToRead;
        int r7 = this.A01;
        if (bytesToRead < r7) {
            return;
        }
        InterfaceC0267Bm interfaceC0267Bm = this.A05;
        if (A0C[2].charAt(7) == 'H') {
            throw new RuntimeException();
        }
        String[] strArr = A0C;
        strArr[4] = "Ix3a1KSHqy7cK1t6WtGmlZzK6PY1tVDv";
        strArr[1] = "TW6fubs4zpuEa3cAWqrpZRXJHWdUZhrV";
        interfaceC0267Bm.AEs(this.A04, 1, r7, 0, null);
        this.A04 += this.A03;
        this.A00 = 0;
        this.A02 = 0;
    }

    private void A02(C0394Hh c0394Hh) {
        int r4 = Math.min(c0394Hh.A04(), 4 - this.A00);
        c0394Hh.A0c(this.A0A.A00, this.A00, r4);
        int r0 = this.A00 + r4;
        this.A00 = r0;
        if (r0 < 4) {
            return;
        }
        this.A0A.A0Y(0);
        if (Bg.A04(this.A0A.A08(), this.A09)) {
            this.A01 = this.A09.A02;
            if (!this.A07) {
                this.A03 = (((long) this.A09.A04) * 1000000) / ((long) this.A09.A03);
                this.A05.A5j(Format.A07(this.A06, this.A09.A06, null, -1, 4096, this.A09.A01, this.A09.A03, null, null, 0, this.A0B));
                this.A07 = true;
            }
            this.A0A.A0Y(0);
            this.A05.AEr(this.A0A, 4);
            this.A02 = 2;
            return;
        }
        this.A00 = 0;
        this.A02 = 1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0278Cg
    public final void A4O(C0394Hh c0394Hh) {
        while (c0394Hh.A04() > 0) {
            switch (this.A02) {
                case 0:
                    A00(c0394Hh);
                    break;
                case 1:
                    A02(c0394Hh);
                    break;
                case 2:
                    A01(c0394Hh);
                    break;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0278Cg
    public final void A4l(InterfaceC0260Bc interfaceC0260Bc, C0288Cu c0288Cu) {
        c0288Cu.A05();
        this.A06 = c0288Cu.A04();
        this.A05 = interfaceC0260Bc.AFx(c0288Cu.A03(), 1);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0278Cg
    public final void ADi() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0278Cg
    public final void ADj(long j, boolean z) {
        this.A04 = j;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0278Cg
    public final void AEv() {
        this.A02 = 0;
        this.A00 = 0;
        this.A08 = false;
    }
}
