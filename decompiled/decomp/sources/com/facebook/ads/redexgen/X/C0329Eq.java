package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Eq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0329Eq {
    public static String[] A0I = {"AXNp2q2PpEahITHLh", "xQEpoEpGgC2eanPxpW7aZYHhG9yms2rq", "3j6TAof", "i8THqobYCLYXuqAnsJGXzeKTVyKCbEfb", "ggw9auSRsP4B09On0iatBfmdaYF861sQ", "10OfiNQ0BRtOqE95ZnYZi1qGxLNxD1sx", "iFzh6NRuyiOyJdjYiPViJ2RhowiTnlD0", "JJpEbWQFS8eJaCoVgzG8fIG9CRI9jzfg"};
    public int A00;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public Format A08;
    public int A01 = 1000;
    public int[] A0D = new int[1000];
    public long[] A0E = new long[1000];
    public long[] A0F = new long[1000];
    public int[] A0B = new int[1000];
    public int[] A0C = new int[1000];
    public C0266Bl[] A0H = new C0266Bl[1000];
    public Format[] A0G = new Format[1000];
    public long A06 = Long.MIN_VALUE;
    public long A07 = Long.MIN_VALUE;
    public boolean A09 = true;
    public boolean A0A = true;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized int A09(C9X c9x, XE xe, boolean z, boolean z2, Format format, C0328Ep c0328Ep) {
        if (!A0I()) {
            if (z2) {
                xe.A02(4);
                return -4;
            }
            Format format2 = this.A08;
            if (format2 == null || (!z && format2 == format)) {
                return -3;
            }
            c9x.A00 = format2;
            return -5;
        }
        int r2 = A00(this.A03);
        if (z || this.A0G[r2] != format) {
            c9x.A00 = this.A0G[r2];
            return -5;
        }
        if (xe.A0B()) {
            return -3;
        }
        xe.A00 = this.A0F[r2];
        xe.A02(this.A0B[r2]);
        c0328Ep.A00 = this.A0C[r2];
        c0328Ep.A01 = this.A0E[r2];
        c0328Ep.A02 = this.A0H[r2];
        this.A03++;
        return -4;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized void A0G(long j, int r16, long j2, int r19, C0266Bl c0266Bl) {
        if (this.A0A) {
            if ((r16 & 1) == 0) {
                return;
            } else {
                this.A0A = false;
            }
        }
        HI.A04(!this.A09);
        A04(j);
        int r3 = A00(this.A02);
        this.A0F[r3] = j;
        long[] jArr = this.A0E;
        jArr[r3] = j2;
        this.A0C[r3] = r19;
        this.A0B[r3] = r16;
        this.A0H[r3] = c0266Bl;
        this.A0G[r3] = this.A08;
        this.A0D[r3] = this.A05;
        int r1 = this.A02 + 1;
        this.A02 = r1;
        int r11 = this.A01;
        if (r1 == r11) {
            int r10 = r11 + 1000;
            int[] r9 = new int[r10];
            long[] jArr2 = new long[r10];
            long[] jArr3 = new long[r10];
            int[] r6 = new int[r10];
            int[] r4 = new int[r10];
            C0266Bl[] c0266BlArr = new C0266Bl[r10];
            Format[] formatArr = new Format[r10];
            int r12 = this.A04;
            int r13 = r11 - r12;
            System.arraycopy(jArr, r12, jArr2, 0, r13);
            System.arraycopy(this.A0F, this.A04, jArr3, 0, r13);
            System.arraycopy(this.A0B, this.A04, r6, 0, r13);
            System.arraycopy(this.A0C, this.A04, r4, 0, r13);
            System.arraycopy(this.A0H, this.A04, c0266BlArr, 0, r13);
            System.arraycopy(this.A0G, this.A04, formatArr, 0, r13);
            System.arraycopy(this.A0D, this.A04, r9, 0, r13);
            int r14 = this.A04;
            System.arraycopy(this.A0E, 0, jArr2, r13, r14);
            System.arraycopy(this.A0F, 0, jArr3, r13, r14);
            System.arraycopy(this.A0B, 0, r6, r13, r14);
            System.arraycopy(this.A0C, 0, r4, r13, r14);
            System.arraycopy(this.A0H, 0, c0266BlArr, r13, r14);
            System.arraycopy(this.A0G, 0, formatArr, r13, r14);
            System.arraycopy(this.A0D, 0, r9, r13, r14);
            this.A0E = jArr2;
            this.A0F = jArr3;
            this.A0B = r6;
            this.A0C = r4;
            this.A0H = c0266BlArr;
            this.A0G = formatArr;
            this.A0D = r9;
            this.A04 = 0;
            this.A02 = this.A01;
            this.A01 = r10;
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized boolean A0J(long j) {
        if (this.A02 == 0) {
            return j > this.A06;
        }
        if (Math.max(this.A06, A03(this.A03)) >= j) {
            return false;
        }
        int r4 = this.A02;
        int r3 = A00(r4 - 1);
        while (r4 > this.A03 && this.A0F[r3] >= j) {
            r4--;
            r3--;
            if (r3 == -1) {
                r3 = this.A01 - 1;
            }
        }
        A0C(this.A00 + r4);
        return true;
    }

    private int A00(int r3) {
        int r1 = this.A04 + r3;
        int relativeIndex = this.A01;
        return r1 < relativeIndex ? r1 : r1 - relativeIndex;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0016  */
    private int A01(int r6, int r7, long j, boolean z) {
        int r4 = -1;
        for (int r3 = 0; r3 < r7 && this.A0F[r6] <= j; r3++) {
            if (z) {
                int sampleCountToTarget = this.A0B[r6];
                if ((sampleCountToTarget & 1) != 0) {
                    r4 = r3;
                }
            } else {
                r4 = r3;
            }
            r6++;
            int sampleCountToTarget2 = this.A01;
            if (r6 == sampleCountToTarget2) {
                r6 = 0;
            }
        }
        return r4;
    }

    private long A02(int r5) {
        this.A06 = Math.max(this.A06, A03(r5));
        int r2 = this.A02 - r5;
        this.A02 = r2;
        this.A00 += r5;
        int r0 = this.A04 + r5;
        this.A04 = r0;
        int r1 = this.A01;
        if (r0 >= r1) {
            this.A04 = r0 - r1;
        }
        int r3 = this.A03 - r5;
        this.A03 = r3;
        if (r3 < 0) {
            this.A03 = 0;
        }
        if (r2 == 0) {
            int r4 = this.A04;
            if (r4 != 0) {
                r1 = r4;
            }
            int r6 = r1 - 1;
            return this.A0E[r6] + ((long) this.A0C[r6]);
        }
        return this.A0E[this.A04];
    }

    private long A03(int r8) {
        if (r8 == 0) {
            return Long.MIN_VALUE;
        }
        long jMax = Long.MIN_VALUE;
        int r0 = A00(r8 - 1);
        for (int r5 = 0; r5 < r8; r5++) {
            jMax = Math.max(jMax, this.A0F[r0]);
            int i = this.A0B[r0];
            if ((i & 1) != 0) {
                break;
            }
            r0--;
            if (r0 == -1) {
                int r6 = this.A01;
                String[] strArr = A0I;
                if (strArr[6].charAt(24) == strArr[3].charAt(24)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0I;
                strArr2[2] = "ogUh654";
                strArr2[5] = "2cGjVSXzBWiJJ6u2fOJU9D000d34dgjx";
                r0 = r6 - 1;
            }
        }
        return jMax;
    }

    private final synchronized void A04(long j) {
        this.A07 = Math.max(this.A07, j);
    }

    public final int A05() {
        return this.A00 + this.A03;
    }

    public final int A06() {
        return this.A00 + this.A02;
    }

    public final synchronized int A07() {
        int r0;
        int skipCount = this.A02;
        r0 = skipCount - this.A03;
        this.A03 = skipCount;
        return r0;
    }

    public final synchronized int A08(long j, boolean z, boolean z2) {
        int r5 = A00(this.A03);
        if (!A0I() || j < this.A0F[r5] || (j > this.A07 && !z2)) {
            return -1;
        }
        int r6 = this.A02;
        int relativeReadIndex = this.A03;
        int offset = A01(r5, r6 - relativeReadIndex, j, z);
        if (offset == -1) {
            return -1;
        }
        int relativeReadIndex2 = this.A03;
        this.A03 = relativeReadIndex2 + offset;
        return offset;
    }

    public final synchronized long A0A() {
        int r0 = this.A02;
        if (r0 == 0) {
            return -1L;
        }
        return A02(r0);
    }

    public final synchronized long A0B() {
        return this.A07;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002b  */
    public final long A0C(int r6) {
        boolean z;
        int r2 = A06() - r6;
        if (r2 >= 0) {
            if (r2 <= this.A02 - this.A03) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        HI.A03(z);
        int discardCount = this.A02 - r2;
        this.A02 = discardCount;
        this.A07 = Math.max(this.A06, A03(discardCount));
        int discardCount2 = this.A02;
        if (discardCount2 == 0) {
            return 0L;
        }
        int relativeLastWriteIndex = A00(discardCount2 - 1);
        return this.A0E[relativeLastWriteIndex] + ((long) this.A0C[relativeLastWriteIndex]);
    }

    public final synchronized long A0D(long j, boolean z, boolean z2) {
        int r0;
        int r7 = this.A02;
        if (r7 != 0) {
            long[] jArr = this.A0F;
            int searchLength = this.A04;
            if (j >= jArr[searchLength]) {
                if (z2 && (r0 = this.A03) != r7) {
                    r7 = r0 + 1;
                }
                int r1 = A01(searchLength, r7, j, z);
                if (r1 == -1) {
                    return -1L;
                }
                return A02(r1);
            }
        }
        return -1L;
    }

    public final synchronized Format A0E() {
        return this.A09 ? null : this.A08;
    }

    public final synchronized void A0F() {
        this.A03 = 0;
    }

    public final void A0H(boolean z) {
        this.A02 = 0;
        this.A00 = 0;
        this.A04 = 0;
        this.A03 = 0;
        this.A0A = true;
        this.A06 = Long.MIN_VALUE;
        this.A07 = Long.MIN_VALUE;
        if (z) {
            this.A08 = null;
            this.A09 = true;
        }
    }

    public final synchronized boolean A0I() {
        return this.A03 != this.A02;
    }

    public final synchronized boolean A0K(Format format) {
        try {
            if (format == null) {
                this.A09 = true;
                return false;
            }
            this.A09 = false;
            if (C0409Hx.A0g(format, this.A08)) {
                return false;
            }
            this.A08 = format;
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }
}
