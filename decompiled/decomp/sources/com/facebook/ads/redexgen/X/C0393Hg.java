package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0393Hg {
    public byte[] A00;
    public int A01;
    public int A02;
    public int A03;

    public C0393Hg() {
    }

    public C0393Hg(byte[] bArr) {
        this(bArr, bArr.length);
    }

    public C0393Hg(byte[] bArr, int r2) {
        this.A00 = bArr;
        this.A02 = r2;
    }

    private void A00() {
        int r0;
        int r1 = this.A03;
        HI.A04(r1 >= 0 && (r1 < (r0 = this.A02) || (r1 == r0 && this.A01 == 0)));
    }

    public final int A01() {
        return ((this.A02 - this.A03) * 8) - this.A01;
    }

    public final int A02() {
        HI.A04(this.A01 == 0);
        return this.A03;
    }

    public final int A03() {
        return (this.A03 * 8) + this.A01;
    }

    public final int A04(int r8) {
        int r5;
        if (r8 == 0) {
            return 0;
        }
        int r6 = 0;
        this.A01 += r8;
        while (true) {
            r5 = this.A01;
            if (r5 <= 8) {
                break;
            }
            int r3 = r5 - 8;
            this.A01 = r3;
            byte[] bArr = this.A00;
            int returnValue = this.A03;
            this.A03 = returnValue + 1;
            r6 |= (bArr[returnValue] & 255) << r3;
        }
        byte[] bArr2 = this.A00;
        int r2 = this.A03;
        int returnValue2 = bArr2[r2] & 255;
        int r7 = r6 | (returnValue2 >> (8 - r5));
        int returnValue3 = 32 - r8;
        int r9 = r7 & ((-1) >>> returnValue3);
        if (r5 == 8) {
            this.A01 = 0;
            this.A03 = r2 + 1;
        }
        A00();
        return r9;
    }

    public final void A05() {
        if (this.A01 == 0) {
            return;
        }
        this.A01 = 0;
        this.A03++;
        A00();
    }

    public final void A06() {
        int r1 = this.A01 + 1;
        this.A01 = r1;
        if (r1 == 8) {
            this.A01 = 0;
            this.A03++;
        }
        A00();
    }

    public final void A07(int r2) {
        int r0 = r2 / 8;
        this.A03 = r0;
        this.A01 = r2 - (r0 * 8);
        A00();
    }

    public final void A08(int r4) {
        int numBytes = r4 / 8;
        int r2 = this.A03 + numBytes;
        this.A03 = r2;
        int r1 = this.A01 + (r4 - (numBytes * 8));
        this.A01 = r1;
        if (r1 > 7) {
            this.A03 = r2 + 1;
            this.A01 = r1 - 8;
        }
        A00();
    }

    public final void A09(int r2) {
        HI.A04(this.A01 == 0);
        this.A03 += r2;
        A00();
    }

    public final void A0A(int firstByteInputBits, int r10) {
        if (r10 < 32) {
            firstByteInputBits &= (1 << r10) - 1;
        }
        int r6 = Math.min(8 - this.A01, r10);
        int remainingBitsToRead = this.A01;
        int firstByteRightPaddingSize = (8 - remainingBitsToRead) - r6;
        int firstByteReadSize = 65280 >> remainingBitsToRead;
        int firstByteReadSize2 = firstByteReadSize | ((1 << firstByteRightPaddingSize) - 1);
        byte[] bArr = this.A00;
        int firstByteBitmask = this.A03;
        byte b = (byte) (bArr[firstByteBitmask] & firstByteReadSize2);
        bArr[firstByteBitmask] = b;
        int firstByteReadSize3 = b | ((firstByteInputBits >>> (r10 - r6)) << firstByteRightPaddingSize);
        bArr[firstByteBitmask] = (byte) firstByteReadSize3;
        int firstByteRightPaddingSize2 = r10 - r6;
        int firstByteBitmask2 = firstByteBitmask + 1;
        while (firstByteRightPaddingSize2 > 8) {
            int firstByteReadSize4 = firstByteBitmask2 + 1;
            this.A00[firstByteBitmask2] = (byte) (firstByteInputBits >>> (firstByteRightPaddingSize2 - 8));
            firstByteRightPaddingSize2 -= 8;
            firstByteBitmask2 = firstByteReadSize4;
        }
        int lastByteRightPaddingSize = 8 - firstByteRightPaddingSize2;
        byte[] bArr2 = this.A00;
        int firstByteReadSize5 = bArr2[firstByteBitmask2];
        byte b2 = (byte) (firstByteReadSize5 & ((1 << lastByteRightPaddingSize) - 1));
        bArr2[firstByteBitmask2] = b2;
        int firstByteReadSize6 = b2 | ((firstByteInputBits & ((1 << firstByteRightPaddingSize2) - 1)) << lastByteRightPaddingSize);
        bArr2[firstByteBitmask2] = (byte) firstByteReadSize6;
        A08(r10);
        A00();
    }

    public final void A0B(byte[] bArr) {
        A0C(bArr, bArr.length);
    }

    public final void A0C(byte[] bArr, int r3) {
        this.A00 = bArr;
        this.A03 = 0;
        this.A01 = 0;
        this.A02 = r3;
    }

    public final void A0D(byte[] bArr, int r11, int r12) {
        int r5 = (r12 >> 3) + r11;
        while (r11 < r5) {
            byte[] bArr2 = this.A00;
            int to = this.A03;
            int r3 = to + 1;
            this.A03 = r3;
            int to2 = bArr2[to];
            int r2 = this.A01;
            bArr[r11] = (byte) (to2 << r2);
            int i = bArr[r11];
            int to3 = bArr2[r3];
            bArr[r11] = (byte) (((255 & to3) >> (8 - r2)) | i);
            r11++;
        }
        int r8 = r12 & 7;
        if (r8 == 0) {
            return;
        }
        int bitsLeft = bArr[r5];
        int to4 = 255 >> r8;
        bArr[r5] = (byte) (bitsLeft & to4);
        int r7 = this.A01;
        int to5 = r7 + r8;
        if (to5 > 8) {
            int r4 = bArr[r5];
            byte[] bArr3 = this.A00;
            int bitsLeft2 = this.A03;
            int to6 = bitsLeft2 + 1;
            this.A03 = to6;
            int to7 = bArr3[bitsLeft2];
            bArr[r5] = (byte) (r4 | ((to7 & 255) << r7));
            this.A01 = r7 - 8;
        }
        int r6 = this.A01 + r8;
        this.A01 = r6;
        byte[] bArr4 = this.A00;
        int lastDataByteTrailingBits = this.A03;
        int to8 = bArr4[lastDataByteTrailingBits];
        int r9 = 255 & to8;
        int to9 = 8 - r6;
        int r10 = r9 >> to9;
        int bitsLeft3 = bArr[r5];
        int to10 = 8 - r8;
        bArr[r5] = (byte) (bitsLeft3 | ((byte) (r10 << to10)));
        if (r6 == 8) {
            this.A01 = 0;
            int to11 = lastDataByteTrailingBits + 1;
            this.A03 = to11;
        }
        A00();
    }

    public final void A0E(byte[] bArr, int r4, int r5) {
        HI.A04(this.A01 == 0);
        System.arraycopy(this.A00, this.A03, bArr, r4, r5);
        this.A03 += r5;
        A00();
    }

    public final boolean A0F() {
        boolean returnValue = (this.A00[this.A03] & (128 >> this.A01)) != 0;
        A06();
        return returnValue;
    }
}
