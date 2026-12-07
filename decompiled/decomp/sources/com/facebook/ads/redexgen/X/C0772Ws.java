package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ws, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0772Ws extends AbstractC0268Bo {
    public static byte[] A05;
    public static String[] A06 = {"S6oix22WW3XrOL6PgcbxfAkEtHdPkPhf", "4OWz7hl1Zq8qyI8tM", "clV1g7mDIxTidmwZ1CuuG8s1lTi1VXAM", "4pPGx9", "ltKNubnfMHDxlo41G", "61sVTIAUswj0oFXzD6", "V6Pb0wOPN8cWCdQmqK9dHxyDUr6EkDd0", "qXRSabgl4tCI0bSRqPqCbhaUnodlSpfB"};
    public int A00;
    public int A01;
    public boolean A02;
    public final C0394Hh A03;
    public final C0394Hh A04;

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 63);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{71, 120, 117, 116, 126, 49, 119, 126, 99, 124, 112, 101, 49, 127, 126, 101, 49, 98, 100, 97, 97, 126, 99, 101, 116, 117, 43, 49, 39, 56, 53, 52, 62, 126, 48, 39, 50};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.AbstractC0268Bo
    public final void A0B(C0394Hh c0394Hh, long j) throws C02129d {
        int r5 = c0394Hh.A0E();
        long jA09 = j + (((long) c0394Hh.A09()) * 1000);
        if (r5 == 0 && !this.A02) {
            C0394Hh c0394Hh2 = new C0394Hh(new byte[c0394Hh.A04()]);
            c0394Hh.A0c(c0394Hh2.A00, 0, c0394Hh.A04());
            C0411Hz c0411HzA00 = C0411Hz.A00(c0394Hh2);
            this.A01 = c0411HzA00.A02;
            super.A00.A5j(Format.A03(null, A00(28, 9, 110), null, -1, -1, c0411HzA00.A03, c0411HzA00.A01, -1.0f, c0411HzA00.A04, -1, c0411HzA00.A00, null));
            this.A02 = true;
            return;
        }
        if (r5 == 1 && this.A02) {
            byte[] bArr = this.A03.A00;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int r4 = 4 - this.A01;
            int r11 = 0;
            while (c0394Hh.A04() > 0) {
                c0394Hh.A0c(this.A03.A00, r4, this.A01);
                this.A03.A0Y(0);
                int r3 = this.A03.A0H();
                this.A04.A0Y(0);
                super.A00.AEr(this.A04, 4);
                super.A00.AEr(c0394Hh, r3);
                r11 = r11 + 4 + r3;
            }
            super.A00.AEs(jA09, this.A00 != 1 ? 0 : 1, r11, 0, null);
        }
    }

    static {
        A01();
    }

    public C0772Ws(InterfaceC0267Bm interfaceC0267Bm) {
        super(interfaceC0267Bm);
        this.A04 = new C0394Hh(C0390Hd.A03);
        this.A03 = new C0394Hh(4);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0268Bo
    public final boolean A0C(C0394Hh c0394Hh) throws C0773Wt {
        int frameType = c0394Hh.A0E();
        int header = frameType >> 4;
        int r5 = header & 15;
        int r4 = frameType & 15;
        if (r4 == 7) {
            this.A00 = r5;
            if (A06[2].charAt(25) == 118) {
                throw new RuntimeException();
            }
            A06[5] = "9goNtADcrLhK1amHV7";
            return r5 != 5;
        }
        throw new C0773Wt(A00(0, 28, 46) + r4);
    }
}
