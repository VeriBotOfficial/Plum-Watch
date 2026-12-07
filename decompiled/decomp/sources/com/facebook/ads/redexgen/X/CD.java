package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class CD {
    public static String[] A0A = {"VV6EzFzDFGyxh7278LhkWh1nAnO", "a", "RIeoUtwh2k0Lp", "KiUc8yTTjWF6Y9v", "6tIA8m5WM2YSgVpCAFtgKZOFEkm", "A00z45", "ej2X1eDppCFfwh6aI5B812e88v7VHLnd", "obdd9bh"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public C7 A04;
    public CM A05;
    public final InterfaceC0267Bm A06;
    public final CO A07 = new CO();
    public final C0394Hh A09 = new C0394Hh(1);
    public final C0394Hh A08 = new C0394Hh();

    public CD(InterfaceC0267Bm interfaceC0267Bm) {
        this.A06 = interfaceC0267Bm;
    }

    private CN A00() {
        int r1 = this.A07.A07.A02;
        if (this.A07.A08 != null) {
            CO co = this.A07;
            if (A0A[2].length() == 16) {
                throw new RuntimeException();
            }
            A0A[2] = "yH";
            return co.A08;
        }
        return this.A05.A00(r1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A01() {
        if (!this.A07.A0A) {
            return;
        }
        C0394Hh c0394Hh = this.A07.A09;
        CN encryptionBox = A00();
        if (encryptionBox.A00 != 0) {
            c0394Hh.A0Z(encryptionBox.A00);
        }
        if (this.A07.A0H[this.A01]) {
            c0394Hh.A0Z(c0394Hh.A0I() * 6);
        }
    }

    public final int A03() {
        C0394Hh c0394Hh;
        int vectorSize;
        if (!this.A07.A0A) {
            return 0;
        }
        CN cnA00 = A00();
        if (A0A[5].length() != 6) {
            throw new RuntimeException();
        }
        A0A[1] = "c";
        if (cnA00.A00 != 0) {
            c0394Hh = this.A07.A09;
            vectorSize = cnA00.A00;
        } else {
            byte[] bArr = cnA00.A04;
            this.A08.A0b(bArr, bArr.length);
            c0394Hh = this.A08;
            vectorSize = bArr.length;
        }
        boolean subsampleEncryption = this.A07.A0H[this.A01];
        this.A09.A00[0] = (byte) ((subsampleEncryption ? 128 : 0) | vectorSize);
        this.A09.A0Y(0);
        this.A06.AEr(this.A09, 1);
        this.A06.AEr(c0394Hh, vectorSize);
        if (!subsampleEncryption) {
            return vectorSize + 1;
        }
        C0394Hh c0394Hh2 = this.A07.A09;
        int r1 = c0394Hh2.A0I();
        c0394Hh2.A0Z(-2);
        int r2 = (r1 * 6) + 2;
        this.A06.AEr(c0394Hh2, r2);
        return vectorSize + 1 + r2;
    }

    public final void A04() {
        this.A07.A01();
        this.A01 = 0;
        this.A02 = 0;
        this.A00 = 0;
        this.A03 = 0;
    }

    public final void A05(long j) {
        long jA01 = C9E.A01(j);
        for (int r3 = this.A01; r3 < this.A07.A00 && this.A07.A00(r3) < jA01; r3++) {
            if (this.A07.A0I[r3]) {
                this.A03 = r3;
            }
        }
    }

    public final void A06(DrmInitData drmInitData) {
        CN encryptionBox = this.A05.A00(this.A07.A07.A02);
        this.A06.A5j(this.A05.A07.A0I(drmInitData.A02(encryptionBox != null ? encryptionBox.A02 : null)));
    }

    public final void A07(CM cm, C7 c7) {
        this.A05 = (CM) HI.A01(cm);
        this.A04 = (C7) HI.A01(c7);
        this.A06.A5j(cm.A07);
        A04();
    }

    public final boolean A08() {
        this.A01++;
        int r2 = this.A00 + 1;
        this.A00 = r2;
        int[] r0 = this.A07.A0E;
        int r1 = this.A02;
        if (r2 != r0[r1]) {
            return true;
        }
        this.A02 = r1 + 1;
        this.A00 = 0;
        return false;
    }
}
