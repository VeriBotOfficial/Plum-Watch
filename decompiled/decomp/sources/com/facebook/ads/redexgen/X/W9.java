package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class W9 implements InterfaceC0283Co {
    public static byte[] A03;
    public InterfaceC0267Bm A00;
    public C0405Ht A01;
    public boolean A02;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 88);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{90, 75, 75, 87, 82, 88, 90, 79, 82, 84, 85, 20, 67, 22, 72, 88, 79, 94, 8, 14};
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0283Co
    public final void A4O(C0394Hh c0394Hh) {
        if (!this.A02) {
            if (this.A01.A05() == -9223372036854775807L) {
                return;
            }
            this.A00.A5j(Format.A02(null, A00(0, 20, 99), this.A01.A05()));
            this.A02 = true;
        }
        int r5 = c0394Hh.A04();
        this.A00.AEr(c0394Hh, r5);
        this.A00.AEs(this.A01.A04(), 1, r5, 0, null);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0283Co
    public final void A8g(C0405Ht c0405Ht, InterfaceC0260Bc interfaceC0260Bc, C0288Cu c0288Cu) {
        this.A01 = c0405Ht;
        c0288Cu.A05();
        InterfaceC0267Bm interfaceC0267BmAFx = interfaceC0260Bc.AFx(c0288Cu.A03(), 4);
        this.A00 = interfaceC0267BmAFx;
        interfaceC0267BmAFx.A5j(Format.A0B(c0288Cu.A04(), A00(0, 20, 99), null, -1, null));
    }
}
