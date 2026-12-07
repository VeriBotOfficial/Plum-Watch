package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WK implements InterfaceC0278Cg {
    public static byte[] A06;
    public static String[] A07 = {"c0KpkRjZorNQD76", "v", "0d4inMg3wDkuo1aYYl0ssqqGC", "DDXERfdvXnPt4luj6e7N9DVUtx6ZaQcR", "MB0SdpAzdDPGS5LRihVQgeZ9YJgSZ4OW", "1ftUnjVA0zWQWzcI2VyXZGsvfHTse3XE", "DWX3euW52jSmR8J8g1ui9PfHl", "CNcDYli8yhj93EfpNTcuq0KbKbZRyRug"};
    public int A00;
    public int A01;
    public long A02;
    public boolean A03;
    public final List<C0285Cr> A04;
    public final InterfaceC0267Bm[] A05;

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 85);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A06 = new byte[]{52, 67, 67, 63, 60, 54, 52, 71, 60, 66, 65, 2, 55, 73, 53, 70, 72, 53, 70};
    }

    static {
        A01();
    }

    public WK(List<C0285Cr> list) {
        this.A04 = list;
        this.A05 = new InterfaceC0267Bm[list.size()];
    }

    private boolean A02(C0394Hh c0394Hh, int r4) {
        if (c0394Hh.A04() == 0) {
            return false;
        }
        if (c0394Hh.A0E() != r4) {
            this.A03 = false;
        }
        this.A00--;
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0278Cg
    public final void A4O(C0394Hh c0394Hh) {
        if (this.A03) {
            if (this.A00 == 2 && !A02(c0394Hh, 32)) {
                return;
            }
            if (this.A00 == 1 && !A02(c0394Hh, 0)) {
                return;
            }
            int r4 = c0394Hh.A06();
            if (A07[5].charAt(6) != 'V') {
                throw new RuntimeException();
            }
            String[] strArr = A07;
            strArr[2] = "JHIe8W9CfwFDjJjaFpf1hCiFr";
            strArr[6] = "vBjglJY7hKXluELD1o7ad0wQv";
            int r3 = c0394Hh.A04();
            for (InterfaceC0267Bm interfaceC0267Bm : this.A05) {
                c0394Hh.A0Y(r4);
                interfaceC0267Bm.AEr(c0394Hh, r3);
            }
            int dataPosition = this.A01;
            this.A01 = dataPosition + r3;
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0278Cg
    public final void A4l(InterfaceC0260Bc interfaceC0260Bc, C0288Cu c0288Cu) {
        for (int r2 = 0; r2 < i; r2++) {
            C0285Cr c0285Cr = this.A04.get(r2);
            c0288Cu.A05();
            InterfaceC0267Bm interfaceC0267BmAFx = interfaceC0260Bc.AFx(c0288Cu.A03(), 3);
            interfaceC0267BmAFx.A5j(Format.A0A(c0288Cu.A04(), A00(0, 19, 126), null, -1, 0, Collections.singletonList(c0285Cr.A02), c0285Cr.A01, null));
            this.A05[r2] = interfaceC0267BmAFx;
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0278Cg
    public final void ADi() {
        if (this.A03) {
            for (InterfaceC0267Bm interfaceC0267Bm : this.A05) {
                interfaceC0267Bm.AEs(this.A02, 1, this.A01, 0, null);
            }
            this.A03 = false;
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0278Cg
    public final void ADj(long j, boolean z) {
        if (!z) {
            return;
        }
        this.A03 = true;
        this.A02 = j;
        this.A01 = 0;
        this.A00 = 2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0278Cg
    public final void AEv() {
        this.A03 = false;
    }
}
