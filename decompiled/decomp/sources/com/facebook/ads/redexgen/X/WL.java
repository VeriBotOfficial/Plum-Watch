package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WL implements InterfaceC0278Cg {
    public int A00;
    public int A01;
    public int A03;
    public long A04;
    public long A05;
    public Format A06;
    public InterfaceC0267Bm A07;
    public String A08;
    public final String A0A;
    public final C0394Hh A09 = new C0394Hh(new byte[18]);
    public int A02 = 0;

    public WL(String str) {
        this.A0A = str;
    }

    private void A00() {
        byte[] bArr = this.A09.A00;
        if (this.A06 == null) {
            Format formatA03 = C0241Aj.A03(bArr, this.A08, this.A0A, null);
            this.A06 = formatA03;
            this.A07.A5j(formatA03);
        }
        this.A01 = C0241Aj.A01(bArr);
        this.A04 = (int) ((((long) C0241Aj.A02(bArr)) * 1000000) / ((long) this.A06.A0C));
    }

    private boolean A01(C0394Hh c0394Hh) {
        while (c0394Hh.A04() > 0) {
            int r1 = this.A03 << 8;
            this.A03 = r1;
            int r2 = r1 | c0394Hh.A0E();
            this.A03 = r2;
            if (C0241Aj.A07(r2)) {
                this.A09.A00[0] = (byte) ((this.A03 >> 24) & 255);
                this.A09.A00[1] = (byte) ((this.A03 >> 16) & 255);
                this.A09.A00[2] = (byte) ((this.A03 >> 8) & 255);
                this.A09.A00[3] = (byte) (this.A03 & 255);
                this.A00 = 4;
                this.A03 = 0;
                return true;
            }
        }
        return false;
    }

    private boolean A02(C0394Hh c0394Hh, byte[] bArr, int r5) {
        int r1 = Math.min(c0394Hh.A04(), r5 - this.A00);
        int bytesToRead = this.A00;
        c0394Hh.A0c(bArr, bytesToRead, r1);
        int bytesToRead2 = this.A00;
        int bytesToRead3 = bytesToRead2 + r1;
        this.A00 = bytesToRead3;
        return bytesToRead3 == r5;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0278Cg
    public final void A4O(C0394Hh c0394Hh) {
        while (c0394Hh.A04() > 0) {
            switch (this.A02) {
                case 0:
                    if (A01(c0394Hh)) {
                        this.A02 = 1;
                    }
                    break;
                case 1:
                    if (A02(c0394Hh, this.A09.A00, 18)) {
                        A00();
                        this.A09.A0Y(0);
                        this.A07.AEr(this.A09, 18);
                        this.A02 = 2;
                    }
                    break;
                case 2:
                    int r2 = Math.min(c0394Hh.A04(), this.A01 - this.A00);
                    this.A07.AEr(c0394Hh, r2);
                    int bytesToRead = this.A00 + r2;
                    this.A00 = bytesToRead;
                    int r6 = this.A01;
                    if (bytesToRead == r6) {
                        this.A07.AEs(this.A05, 1, r6, 0, null);
                        this.A05 += this.A04;
                        this.A02 = 0;
                    }
                    break;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0278Cg
    public final void A4l(InterfaceC0260Bc interfaceC0260Bc, C0288Cu c0288Cu) {
        c0288Cu.A05();
        this.A08 = c0288Cu.A04();
        this.A07 = interfaceC0260Bc.AFx(c0288Cu.A03(), 1);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0278Cg
    public final void ADi() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0278Cg
    public final void ADj(long j, boolean z) {
        this.A05 = j;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0278Cg
    public final void AEv() {
        this.A02 = 0;
        this.A00 = 0;
        this.A03 = 0;
    }
}
