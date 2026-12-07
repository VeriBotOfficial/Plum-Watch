package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0354Fq {
    public static String[] A09 = {"Ae51WtdtbsQ7oHVSUK2kH2lkhYtCD", "qx7lDBYo1odo5Y55vJBjPuPd0SCIUsyA", "8Fm6CMM7j8ObWzEih", "Wlrw6QUG7RBgeIlzL5kKGv4h4BsSo73q", "KMN6ZJtdLdMqvcVUA0dmI7c1fz02SP9b", "8oEfNfnBPUmBxW5HI", "jCL3JtrXJCo63I6Hw50xrAvVkRQtnXEj", "6zRYHFDNSsaLRa7ASpeJIQcC6Xopjreo"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public boolean A06;
    public final C0394Hh A07 = new C0394Hh();
    public final int[] A08 = new int[256];

    /* JADX INFO: Access modifiers changed from: private */
    public void A03(C0394Hh c0394Hh, int r8) {
        int r4;
        int position;
        int totalLength;
        if (r8 < 4) {
            return;
        }
        c0394Hh.A0Z(3);
        int r3 = r8 - 4;
        if (((c0394Hh.A0E() & 128) != 0 ? 1 : 0) == 0) {
            r4 = this.A07.A06();
            position = this.A07.A07();
            if (r4 >= position) {
                return;
            } else {
                return;
            }
        }
        String[] strArr = A09;
        if (strArr[4].charAt(22) == strArr[7].charAt(22)) {
            String[] strArr2 = A09;
            strArr2[2] = "m4TsyqBzkyxUuct48";
            strArr2[5] = "zfIYrv7wq9TBAE9Jz";
            if (r3 < 7 || (totalLength = c0394Hh.A0G()) < 4) {
                return;
            }
            this.A01 = c0394Hh.A0I();
            this.A00 = c0394Hh.A0I();
            this.A07.A0W(totalLength - 4);
            r3 -= 7;
            r4 = this.A07.A06();
            position = this.A07.A07();
            if (r4 >= position && r3 > 0) {
                int bytesToRead = Math.min(r3, position - r4);
                C0394Hh c0394Hh2 = this.A07;
                String[] strArr3 = A09;
                if (strArr3[4].charAt(22) == strArr3[7].charAt(22)) {
                    A09[6] = "1YWr3OwQ0jPjYWbciqj9BosGRiIvHZyi";
                    c0394Hh.A0c(c0394Hh2.A00, r4, bytesToRead);
                    this.A07.A0Y(r4 + bytesToRead);
                    return;
                }
            } else {
                return;
            }
        }
        throw new RuntimeException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04(C0394Hh c0394Hh, int r3) {
        if (r3 < 19) {
            return;
        }
        this.A05 = c0394Hh.A0I();
        this.A04 = c0394Hh.A0I();
        c0394Hh.A0Z(11);
        this.A02 = c0394Hh.A0I();
        this.A03 = c0394Hh.A0I();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A05(C0394Hh c0394Hh, int r19) {
        if (r19 % 5 != 2) {
            return;
        }
        c0394Hh.A0Z(2);
        Arrays.fill(this.A08, 0);
        int r6 = r19 / 5;
        for (int index = 0; index < r6; index++) {
            int r16 = c0394Hh.A0E();
            int a = c0394Hh.A0E();
            int r15 = c0394Hh.A0E();
            int r13 = c0394Hh.A0E();
            int entryCount = r15 - 128;
            int i = (int) (((double) a) + (((double) entryCount) * 1.402d));
            int g = (int) ((((double) a) - (((double) (r13 - 128)) * 0.34414d)) - (((double) (r15 - 128)) * 0.71414d));
            int entryCount2 = c0394Hh.A0E() << 24;
            this.A08[r16] = entryCount2 | (C0409Hx.A06(i, 0, 255) << 16) | (C0409Hx.A06(g, 0, 255) << 8) | C0409Hx.A06((int) (((double) a) + (((double) (r13 - 128)) * 1.772d)), 0, 255);
        }
        this.A06 = true;
    }

    public final FV A06() {
        int r1;
        if (this.A05 == 0 || this.A04 == 0 || this.A01 == 0 || this.A00 == 0 || this.A07.A07() == 0 || this.A07.A06() != this.A07.A07()) {
            return null;
        }
        boolean z = this.A06;
        if (A09[6].charAt(24) == 'V') {
            throw new RuntimeException();
        }
        A09[1] = "nq70zeHujM7cnH9A4IhpB5iOObfNW5He";
        if (!z) {
            return null;
        }
        this.A07.A0Y(0);
        int[] r3 = new int[this.A01 * this.A00];
        int switchBits = 0;
        while (switchBits < r3.length) {
            int argbBitmapDataIndex = this.A07.A0E();
            if (argbBitmapDataIndex != 0) {
                int[] argbBitmapData = this.A08;
                r3[switchBits] = argbBitmapData[argbBitmapDataIndex];
                switchBits++;
            } else {
                int argbBitmapDataIndex2 = this.A07.A0E();
                if (argbBitmapDataIndex2 != 0) {
                    if ((argbBitmapDataIndex2 & 64) == 0) {
                        r1 = argbBitmapDataIndex2 & 63;
                    } else {
                        r1 = ((argbBitmapDataIndex2 & 63) << 8) | this.A07.A0E();
                    }
                    Arrays.fill(r3, switchBits, switchBits + r1, (argbBitmapDataIndex2 & 128) == 0 ? 0 : this.A08[this.A07.A0E()]);
                    switchBits += r1;
                }
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(r3, this.A01, this.A00, Bitmap.Config.ARGB_8888);
        float f = this.A02;
        int argbBitmapDataIndex3 = this.A05;
        float f2 = f / argbBitmapDataIndex3;
        float f3 = this.A03;
        int r2 = this.A04;
        return new FV(bitmapCreateBitmap, f2, 0, f3 / r2, 0, this.A01 / argbBitmapDataIndex3, this.A00 / r2);
    }

    public final void A07() {
        this.A05 = 0;
        this.A04 = 0;
        this.A02 = 0;
        this.A03 = 0;
        this.A01 = 0;
        this.A00 = 0;
        this.A07.A0W(0);
        this.A06 = false;
    }
}
