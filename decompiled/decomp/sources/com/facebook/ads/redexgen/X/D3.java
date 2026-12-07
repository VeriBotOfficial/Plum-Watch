package com.facebook.ads.redexgen.X;

import android.util.Log;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class D3 implements InterfaceC0766Wm {
    public static byte[] A03;
    public final long A00;
    public final long[] A01;
    public final long[] A02;

    static {
        A02();
    }

    public static String A01(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 1);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A03 = new byte[]{71, 75, 29, 9, 25, 2, 107, 47, 42, 63, 42, 107, 56, 34, 49, 46, 107, 38, 34, 56, 38, 42, 63, 40, 35, 113, 107, 0, 52, 36, 63, 5, 51, 51, 61, 51, 36};
    }

    public D3(long[] jArr, long[] jArr2, long j) {
        this.A02 = jArr;
        this.A01 = jArr2;
        this.A00 = j;
    }

    public static D3 A00(long j, long j2, Bg bg, C0394Hh c0394Hh) {
        int r0;
        long j3 = j2;
        c0394Hh.A0Z(10);
        int numFrames = c0394Hh.A08();
        if (numFrames <= 0) {
            return null;
        }
        int sampleRate = bg.A03;
        long jA0F = C0409Hx.A0F(numFrames, ((long) (sampleRate >= 32000 ? 1152 : 576)) * 1000000, sampleRate);
        int r13 = c0394Hh.A0I();
        int numFrames2 = c0394Hh.A0I();
        int r15 = c0394Hh.A0I();
        c0394Hh.A0Z(2);
        long j4 = j3 + ((long) bg.A02);
        long[] jArr = new long[r13];
        long[] jArr2 = new long[r13];
        for (int scale = 0; scale < r13; scale++) {
            jArr[scale] = (((long) scale) * jA0F) / ((long) r13);
            jArr2[scale] = Math.max(j3, j4);
            switch (r15) {
                case 1:
                    r0 = c0394Hh.A0E();
                    break;
                case 2:
                    r0 = c0394Hh.A0I();
                    break;
                case 3:
                    r0 = c0394Hh.A0G();
                    break;
                case 4:
                    r0 = c0394Hh.A0H();
                    break;
                default:
                    return null;
            }
            j3 += (long) (r0 * numFrames2);
        }
        if (j != -1 && j != j3) {
            Log.w(A01(27, 10, 87), A01(2, 25, 74) + j + A01(0, 2, 106) + j3);
        }
        return new D3(jArr, jArr2, jA0F);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0264Bj
    public final long A6k() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0264Bj
    public final Bi A7l(long j) {
        int r7 = C0409Hx.A0B(this.A02, j, true, true);
        C0265Bk c0265Bk = new C0265Bk(this.A02[r7], this.A01[r7]);
        if (c0265Bk.A01 < j) {
            int tableIndex = this.A02.length;
            if (r7 != tableIndex - 1) {
                int tableIndex2 = r7 + 1;
                long j2 = this.A02[tableIndex2];
                int tableIndex3 = r7 + 1;
                C0265Bk nextSeekPoint = new C0265Bk(j2, this.A01[tableIndex3]);
                return new Bi(c0265Bk, nextSeekPoint);
            }
        }
        return new Bi(c0265Bk);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0766Wm
    public final long A7z(long j) {
        return this.A02[C0409Hx.A0B(this.A01, j, true, true)];
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0264Bj
    public final boolean A95() {
        return true;
    }
}
