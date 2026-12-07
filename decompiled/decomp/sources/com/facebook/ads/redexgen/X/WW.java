package com.facebook.ads.redexgen.X;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WW implements InterfaceC0258Ba {
    public static byte[] A03;
    public static final InterfaceC0261Bd A04;
    public InterfaceC0260Bc A00;
    public CW A01;
    public boolean A02;

    public static String A01(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 37);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A03 = new byte[]{108, -121, -113, -110, -117, -118, 70, -102, -107, 70, -118, -117, -102, -117, -104, -109, -113, -108, -117, 70, -120, -113, -102, -103, -102, -104, -117, -121, -109, 70, -102, -97, -106, -117};
    }

    static {
        A02();
        A04 = new WX();
    }

    public static C0394Hh A00(C0394Hh c0394Hh) {
        c0394Hh.A0Y(0);
        return c0394Hh;
    }

    private boolean A03(InterfaceC0259Bb interfaceC0259Bb) throws InterruptedException, IOException {
        CS cs = new CS();
        if (!cs.A03(interfaceC0259Bb, true) || (cs.A04 & 2) != 2) {
            return false;
        }
        int length = Math.min(cs.A00, 8);
        C0394Hh c0394Hh = new C0394Hh(length);
        interfaceC0259Bb.ADl(c0394Hh.A00, 0, length);
        if (WY.A04(A00(c0394Hh))) {
            this.A01 = new WY();
        } else if (WT.A06(A00(c0394Hh))) {
            this.A01 = new WT();
        } else {
            if (!WV.A04(A00(c0394Hh))) {
                return false;
            }
            this.A01 = new WV();
        }
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0258Ba
    public final void A8e(InterfaceC0260Bc interfaceC0260Bc) {
        this.A00 = interfaceC0260Bc;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0258Ba
    public final int AE9(InterfaceC0259Bb interfaceC0259Bb, C0263Bh c0263Bh) throws InterruptedException, IOException {
        if (this.A01 == null) {
            if (A03(interfaceC0259Bb)) {
                interfaceC0259Bb.AEm();
            } else {
                throw new C02129d(A01(0, 34, 1));
            }
        }
        if (!this.A02) {
            InterfaceC0267Bm interfaceC0267BmAFx = this.A00.AFx(0, 1);
            this.A00.A5T();
            this.A01.A06(this.A00, interfaceC0267BmAFx);
            this.A02 = true;
        }
        return this.A01.A02(interfaceC0259Bb, c0263Bh);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0258Ba
    public final void AEw(long j, long j2) {
        CW cw = this.A01;
        if (cw != null) {
            cw.A05(j, j2);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0258Ba
    public final boolean AFg(InterfaceC0259Bb interfaceC0259Bb) throws InterruptedException, IOException {
        try {
            return A03(interfaceC0259Bb);
        } catch (C02129d unused) {
            return false;
        }
    }
}
