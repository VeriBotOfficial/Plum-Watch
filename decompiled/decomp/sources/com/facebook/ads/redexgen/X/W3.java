package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class W3 implements InterfaceC0258Ba {
    public static byte[] A05;
    public static String[] A06 = {"4UYaWsXN1cGpTlRGsO1EVWVYv3mJMVWU", "hbK8JAe0mxfaYRX1PJWZwY", "A0tXjRJ", "osk77A0r9", "0YYQ7Ec", "0ahCLR5uyRlwKx93emwBc8GJDT750HRT", "YIO", "F1mMZvBQ8EiEftVGCLgPL0zcj9avMacR"};
    public static final InterfaceC0261Bd A07;
    public int A00;
    public int A01;
    public InterfaceC0260Bc A02;
    public InterfaceC0267Bm A03;
    public W2 A04;

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 98);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{53, 78, 83, 85, 80, 80, 79, 82, 84, 69, 68, 0, 79, 82, 0, 85, 78, 82, 69, 67, 79, 71, 78, 73, 90, 69, 68, 0, 87, 65, 86, 0, 72, 69, 65, 68, 69, 82, 14, 52, 72, 55, 60, 66, 2, 69, 52, 74};
    }

    static {
        A01();
        A07 = new W4();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0258Ba
    public final void A8e(InterfaceC0260Bc interfaceC0260Bc) {
        this.A02 = interfaceC0260Bc;
        this.A03 = interfaceC0260Bc.AFx(0, 1);
        this.A04 = null;
        interfaceC0260Bc.A5T();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0258Ba
    public final int AE9(InterfaceC0259Bb interfaceC0259Bb, C0263Bh c0263Bh) throws InterruptedException, IOException {
        if (this.A04 == null) {
            W2 w2A00 = C0291Cx.A00(interfaceC0259Bb);
            this.A04 = w2A00;
            if (w2A00 != null) {
                this.A03.A5j(Format.A06(null, A00(39, 9, 113), null, w2A00.A00(), 32768, this.A04.A03(), this.A04.A04(), this.A04.A02(), null, null, 0, null));
                this.A00 = this.A04.A01();
            } else {
                throw new C02129d(A00(0, 39, 126));
            }
        }
        W2 w2 = this.A04;
        if (A06[0].charAt(24) != 'v') {
            throw new RuntimeException();
        }
        String[] strArr = A06;
        strArr[6] = "XBd";
        strArr[3] = "hS3DTCCH9";
        if (!w2.A07()) {
            C0291Cx.A03(interfaceC0259Bb, this.A04);
            this.A02.AEx(this.A04);
        }
        int r6 = this.A03.AEq(interfaceC0259Bb, 32768 - this.A01, true);
        if (r6 != -1) {
            this.A01 += r6;
        }
        int r8 = this.A01 / this.A00;
        if (r8 > 0) {
            long jA05 = this.A04.A05(interfaceC0259Bb.A7a() - ((long) this.A01));
            int r12 = this.A00 * r8;
            int r13 = this.A01 - r12;
            this.A01 = r13;
            this.A03.AEs(jA05, 1, r12, r13, null);
        }
        return r6 == -1 ? -1 : 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0258Ba
    public final void AEw(long j, long j2) {
        this.A01 = 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0258Ba
    public final boolean AFg(InterfaceC0259Bb interfaceC0259Bb) throws InterruptedException, IOException {
        return C0291Cx.A00(interfaceC0259Bb) != null;
    }
}
