package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WT extends CW {
    public static byte[] A05;
    public static String[] A06 = {"yJHQcBl4f4L", "G0ieIp3rn9VMbRQq", "FaSr", "diNTGhkPk6T4rZ0cbtlCtFUtzgnoDDOW", "ZsfK02RsUHO", "uQbwEIiYvgO", "fIpYaZEOmsgiiOCz2AK4PDqwDhI8GLBw", "t90Xt1PXy7A3GvR50K3KPdbeyD"};
    public int A00;
    public CY A01;
    public C0275Ca A02;
    public C0276Cc A03;
    public boolean A04;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private final CY A02(C0394Hh c0394Hh) throws IOException {
        if (this.A03 == null) {
            this.A03 = C0277Cd.A04(c0394Hh);
            return null;
        }
        if (this.A02 == null) {
            this.A02 = C0277Cd.A03(c0394Hh);
            return null;
        }
        byte[] bArr = new byte[c0394Hh.A07()];
        System.arraycopy(c0394Hh.A00, 0, bArr, 0, c0394Hh.A07());
        Cb[] cbArrA0C = C0277Cd.A0C(c0394Hh, this.A03.A05);
        return new CY(this.A03, this.A02, bArr, cbArrA0C, C0277Cd.A00(cbArrA0C.length - 1));
    }

    public static String A03(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 45);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A05 = new byte[]{88, 76, 93, 80, 86, 22, 79, 86, 75, 91, 80, 74};
    }

    static {
        A04();
    }

    public static int A00(byte b, int r3, int r4) {
        return (b >> r4) & (255 >>> (8 - r3));
    }

    public static int A01(byte b, CY cy) {
        if (!cy.A04[A00(b, cy.A00, 1)].A03) {
            int modeNumber = cy.A02.A03;
            return modeNumber;
        }
        int modeNumber2 = cy.A02.A04;
        return modeNumber2;
    }

    public static void A05(C0394Hh c0394Hh, long j) {
        c0394Hh.A0X(c0394Hh.A07() + 4);
        c0394Hh.A00[c0394Hh.A07() - 4] = (byte) (j & 255);
        c0394Hh.A00[c0394Hh.A07() - 3] = (byte) ((j >>> 8) & 255);
        c0394Hh.A00[c0394Hh.A07() - 2] = (byte) ((j >>> 16) & 255);
        c0394Hh.A00[c0394Hh.A07() - 1] = (byte) (255 & (j >>> 24));
    }

    public static boolean A06(C0394Hh c0394Hh) {
        try {
            return C0277Cd.A0A(1, c0394Hh, true);
        } catch (C02129d unused) {
            return false;
        }
    }

    @Override // com.facebook.ads.redexgen.X.CW
    public final long A07(C0394Hh c0394Hh) {
        int r4 = 0;
        if ((c0394Hh.A00[0] & 1) == 1) {
            return -1L;
        }
        int r3 = A01(c0394Hh.A00[0], this.A01);
        if (this.A04) {
            int packetBlockSize = this.A00;
            r4 = (packetBlockSize + r3) / 4;
        }
        A05(c0394Hh, r4);
        this.A04 = true;
        int samplesInPacket = A06[2].length();
        if (samplesInPacket == 7) {
            throw new RuntimeException();
        }
        String[] strArr = A06;
        strArr[6] = "lV1SPFBYbG5lxAnFlWta4jj5erMHhp00";
        strArr[3] = "grWENQhpkSsLY54DCH6OLJaVWIdWM4Dq";
        this.A00 = r3;
        return r4;
    }

    @Override // com.facebook.ads.redexgen.X.CW
    public final void A08(long j) {
        super.A08(j);
        this.A04 = j != 0;
        C0276Cc c0276Cc = this.A03;
        this.A00 = c0276Cc != null ? c0276Cc.A03 : 0;
    }

    @Override // com.facebook.ads.redexgen.X.CW
    public final void A09(boolean z) {
        super.A09(z);
        if (z) {
            this.A01 = null;
            this.A03 = null;
            this.A02 = null;
        }
        this.A00 = 0;
        this.A04 = false;
    }

    @Override // com.facebook.ads.redexgen.X.CW
    public final boolean A0A(C0394Hh c0394Hh, long j, CV cv) throws InterruptedException, IOException {
        if (this.A01 == null) {
            CY cyA02 = A02(c0394Hh);
            this.A01 = cyA02;
            if (cyA02 == null) {
                return true;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.A01.A02.A09);
            arrayList.add(this.A01.A03);
            cv.A00 = Format.A07(null, A03(0, 12, 20), null, this.A01.A02.A02, -1, this.A01.A02.A05, (int) this.A01.A02.A06, arrayList, null, 0, null);
            return true;
        }
        return false;
    }
}
