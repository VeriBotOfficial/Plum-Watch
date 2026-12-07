package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WV extends CW {
    public static byte[] A01;
    public static String[] A02 = {"sf1snlIsJ6W0T2FnClxHrZdECoWprGfm", "N", "", "r2HEyqcTBk5ynLpIwHNeKGT5pvsr0hUz", "VJBF4MChRorpvGWaO0TH3IkbIinT6ci", "gVX", "V2gxFGplaBAwDTpDKBzIrO8nmlXbG3Ru", "XRqJkaMKHgiwUJro7qWKl9bCL3sckU6K"};
    public static final int A03;
    public static final byte[] A04;
    public boolean A00;

    public static String A01(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 10);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{42, 21, 16, 22, 79, 91, 74, 71, 65, 1, 65, 94, 91, 93};
    }

    static {
        A02();
        A03 = C0409Hx.A08(A01(0, 4, 111));
        A04 = new byte[]{79, 112, 117, 115, 72, 101, 97, 100};
    }

    private long A00(byte[] bArr) {
        int r5;
        int r4;
        int frames = bArr[0] & 255;
        int toc = frames & 3;
        switch (toc) {
            case 0:
                r5 = 1;
                break;
            case 1:
            case 2:
                r5 = 2;
                break;
            default:
                int toc2 = bArr[1];
                r5 = toc2 & 63;
                break;
        }
        int frames2 = frames >> 3;
        int r6 = frames2 & 3;
        if (frames2 >= 16) {
            if (A02[5].length() != 3) {
                throw new RuntimeException();
            }
            A02[5] = "Fg3";
            r4 = 2500 << r6;
        } else if (frames2 >= 12) {
            int toc3 = r6 & 1;
            r4 = 10000 << toc3;
        } else if (A02[2].length() != 12) {
            A02[2] = "pnsJXiCpejNcXc3iNsNdzofu9hZ";
            if (r6 == 3) {
                r4 = 60000;
            } else {
                r4 = 10000 << r6;
            }
        } else {
            throw new RuntimeException();
        }
        return ((long) r5) * ((long) r4);
    }

    private void A03(List<byte[]> initializationData, int r6) {
        initializationData.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong((((long) r6) * 1000000000) / 48000).array());
    }

    public static boolean A04(C0394Hh c0394Hh) {
        int r1 = c0394Hh.A04();
        byte[] bArr = A04;
        if (r1 < bArr.length) {
            return false;
        }
        byte[] bArr2 = new byte[bArr.length];
        c0394Hh.A0c(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // com.facebook.ads.redexgen.X.CW
    public final long A07(C0394Hh c0394Hh) {
        return A04(A00(c0394Hh.A00));
    }

    @Override // com.facebook.ads.redexgen.X.CW
    public final void A09(boolean z) {
        super.A09(z);
        if (z) {
            this.A00 = false;
        }
    }

    @Override // com.facebook.ads.redexgen.X.CW
    public final boolean A0A(C0394Hh c0394Hh, long j, CV cv) throws InterruptedException, IOException {
        if (!this.A00) {
            byte[] bArrCopyOf = Arrays.copyOf(c0394Hh.A00, c0394Hh.A07());
            int r10 = bArrCopyOf[9] & 255;
            int r1 = ((bArrCopyOf[11] & 255) << 8) | (bArrCopyOf[10] & 255);
            ArrayList arrayList = new ArrayList(3);
            arrayList.add(bArrCopyOf);
            A03(arrayList, r1);
            A03(arrayList, 3840);
            cv.A00 = Format.A07(null, A01(4, 10, 36), null, -1, -1, r10, 48000, arrayList, null, 0, null);
            this.A00 = true;
            return true;
        }
        boolean z = c0394Hh.A08() == A03;
        c0394Hh.A0Y(0);
        return z;
    }
}
