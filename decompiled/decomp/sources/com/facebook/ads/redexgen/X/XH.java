package com.facebook.ads.redexgen.X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class XH implements AJ {
    public static String[] A0E = {"fmVPqkFD1cgVEf5yEceID3qk2mv0y9jV", "b0qKN8vCZijgotAYoetPmKMmgBOh17e", "g7TZXYRzX5Z2yGc3Q7ZfgtgqT", "qnhKgbP1LxOTukF1AVGitzUWI170z7Sc", "gLdsa9A", "GaZA", "7VW9", "auyYkXCiGRTQJpd2YduJgHCR"};
    public int A00;
    public int A02;
    public int A03;
    public int A05;
    public long A06;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public ByteBuffer A07 = AJ.A00;
    public ByteBuffer A08 = AJ.A00;
    public int A01 = -1;
    public int A04 = -1;
    public byte[] A0C = new byte[0];
    public byte[] A0D = new byte[0];

    private int A00(long j) {
        return (int) ((((long) this.A04) * j) / 1000000);
    }

    private int A01(ByteBuffer byteBuffer) {
        for (int r3 = byteBuffer.limit() - 1; r3 >= i; r3 -= 2) {
            int i = byteBuffer.get(r3);
            if (Math.abs(i) > 4) {
                int i2 = this.A00;
                int r4 = ((r3 / i2) * i2) + i2;
                String[] strArr = A0E;
                String str = strArr[4];
                String str2 = strArr[1];
                int length = str.length();
                int i3 = str2.length();
                if (length == i3) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0E;
                strArr2[4] = "SOTn58r";
                strArr2[1] = "mEuLJiBevsWuJD71nrz4KbfWqLj7leU";
                return r4;
            }
        }
        int i4 = byteBuffer.position();
        return i4;
    }

    private int A02(ByteBuffer byteBuffer) {
        for (int r2 = byteBuffer.position() + 1; r2 < i; r2 += 2) {
            int i = byteBuffer.get(r2);
            if (Math.abs(i) > 4) {
                int i2 = this.A00;
                return i2 * (r2 / i2);
            }
        }
        int i3 = byteBuffer.limit();
        return i3;
    }

    private void A03(int r3) {
        if (this.A07.capacity() < r3) {
            this.A07 = ByteBuffer.allocateDirect(r3).order(ByteOrder.nativeOrder());
        } else {
            this.A07.clear();
        }
        if (r3 > 0) {
            this.A0A = true;
        }
    }

    private void A04(ByteBuffer byteBuffer) {
        A03(byteBuffer.remaining());
        this.A07.put(byteBuffer);
        this.A07.flip();
        this.A08 = this.A07;
    }

    private void A05(ByteBuffer byteBuffer) {
        int r6 = byteBuffer.limit();
        int maybeSilenceBufferRemaining = A02(byteBuffer);
        int r3 = maybeSilenceBufferRemaining - byteBuffer.position();
        byte[] bArr = this.A0C;
        int noisePosition = bArr.length;
        int limit = this.A02;
        int noisePosition2 = noisePosition - limit;
        if (maybeSilenceBufferRemaining < r6 && r3 < noisePosition2) {
            A09(bArr, limit);
            this.A02 = 0;
            String[] strArr = A0E;
            String str = strArr[7];
            String str2 = strArr[2];
            int noisePosition3 = str.length();
            if (noisePosition3 == str2.length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0E;
            strArr2[7] = "O6VD7siumNrk7CVoottqf9Wd";
            strArr2[2] = "eko4kK9cp1fEhg6H4c3WRP0k0";
            this.A05 = 0;
            return;
        }
        int maybeSilenceInputSize = Math.min(r3, noisePosition2);
        byteBuffer.limit(byteBuffer.position() + maybeSilenceInputSize);
        byteBuffer.get(this.A0C, this.A02, maybeSilenceInputSize);
        int r7 = this.A02 + maybeSilenceInputSize;
        this.A02 = r7;
        byte[] bArr2 = this.A0C;
        if (r7 == bArr2.length) {
            if (this.A0A) {
                A09(bArr2, this.A03);
                long j = this.A06;
                int noisePosition4 = this.A02;
                this.A06 = j + ((long) ((noisePosition4 - (this.A03 * 2)) / this.A00));
            } else {
                this.A06 += (long) ((r7 - this.A03) / this.A00);
            }
            A08(byteBuffer, this.A0C, this.A02);
            this.A02 = 0;
            this.A05 = 2;
        }
        byteBuffer.limit(r6);
    }

    private void A06(ByteBuffer byteBuffer) {
        int r2 = byteBuffer.limit();
        int r1 = byteBuffer.position();
        int limit = this.A0C.length;
        byteBuffer.limit(Math.min(r2, r1 + limit));
        int noiseLimit = A01(byteBuffer);
        int limit2 = byteBuffer.position();
        if (noiseLimit == limit2) {
            this.A05 = 1;
        } else {
            byteBuffer.limit(noiseLimit);
            A04(byteBuffer);
        }
        byteBuffer.limit(r2);
    }

    private void A07(ByteBuffer byteBuffer) {
        int r5 = byteBuffer.limit();
        int r4 = A02(byteBuffer);
        byteBuffer.limit(r4);
        long j = this.A06;
        int noisyPosition = byteBuffer.remaining();
        int limit = this.A00;
        this.A06 = j + ((long) (noisyPosition / limit));
        byte[] bArr = this.A0D;
        int limit2 = this.A03;
        A08(byteBuffer, bArr, limit2);
        if (r4 < r5) {
            byte[] bArr2 = this.A0D;
            int limit3 = this.A03;
            A09(bArr2, limit3);
            this.A05 = 0;
            byteBuffer.limit(r5);
        }
    }

    private void A08(ByteBuffer byteBuffer, byte[] bArr, int r7) {
        int r3 = Math.min(byteBuffer.remaining(), this.A03);
        int r2 = this.A03 - r3;
        System.arraycopy(bArr, r7 - r2, this.A0D, 0, r2);
        int fromInputSize = byteBuffer.limit();
        byteBuffer.position(fromInputSize - r3);
        byteBuffer.get(this.A0D, r2, r3);
    }

    private void A09(byte[] bArr, int r4) {
        A03(r4);
        this.A07.put(bArr, 0, r4);
        this.A07.flip();
        this.A08 = this.A07;
    }

    public final long A0A() {
        return this.A06;
    }

    public final void A0B(boolean z) {
        this.A09 = z;
        flush();
    }

    @Override // com.facebook.ads.redexgen.X.AJ
    public final boolean A4N(int r2, int r3, int r4) throws AI {
        if (r4 == 2) {
            if (this.A04 == r2 && this.A01 == r3) {
                return false;
            }
            this.A04 = r2;
            this.A01 = r3;
            this.A00 = r3 * 2;
            return true;
        }
        throw new AI(r2, r3, r4);
    }

    @Override // com.facebook.ads.redexgen.X.AJ
    public final ByteBuffer A7O() {
        ByteBuffer byteBuffer = this.A08;
        ByteBuffer outputBuffer = AJ.A00;
        this.A08 = outputBuffer;
        return byteBuffer;
    }

    @Override // com.facebook.ads.redexgen.X.AJ
    public final int A7P() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.AJ
    public final int A7Q() {
        return 2;
    }

    @Override // com.facebook.ads.redexgen.X.AJ
    public final int A7R() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.X.AJ
    public final boolean A8l() {
        return this.A04 != -1 && this.A09;
    }

    @Override // com.facebook.ads.redexgen.X.AJ
    public final boolean A8q() {
        return this.A0B && this.A08 == AJ.A00;
    }

    @Override // com.facebook.ads.redexgen.X.AJ
    public final void AE6() {
        this.A0B = true;
        int r1 = this.A02;
        if (r1 > 0) {
            A09(this.A0C, r1);
        }
        if (!this.A0A) {
            long j = this.A06;
            int r5 = this.A03 / this.A00;
            String[] strArr = A0E;
            if (strArr[5].length() != strArr[6].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0E;
            strArr2[0] = "We9PvBsbdasK7tn9VyyhVUkeOk007ymd";
            strArr2[3] = "bdBvwmZlOtVUMyUHuHiUMKijb9L0xmkD";
            this.A06 = j + ((long) r5);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AJ
    public final void AE7(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !this.A08.hasRemaining()) {
            switch (this.A05) {
                case 0:
                    A06(byteBuffer);
                    break;
                case 1:
                    A05(byteBuffer);
                    break;
                case 2:
                    A07(byteBuffer);
                    break;
                default:
                    throw new IllegalStateException();
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.AJ
    public final void flush() {
        if (A8l()) {
            int r1 = A00(150000L) * this.A00;
            int maybeSilenceBufferSize = this.A0C.length;
            if (maybeSilenceBufferSize != r1) {
                this.A0C = new byte[r1];
            }
            int r2 = A00(20000L);
            int maybeSilenceBufferSize2 = this.A00;
            int r3 = r2 * maybeSilenceBufferSize2;
            this.A03 = r3;
            int maybeSilenceBufferSize3 = this.A0D.length;
            if (maybeSilenceBufferSize3 != r3) {
                this.A0D = new byte[r3];
            }
        }
        this.A05 = 0;
        this.A08 = AJ.A00;
        this.A0B = false;
        this.A06 = 0L;
        this.A02 = 0;
        this.A0A = false;
    }

    @Override // com.facebook.ads.redexgen.X.AJ
    public final void reset() {
        this.A09 = false;
        flush();
        this.A07 = AJ.A00;
        this.A01 = -1;
        this.A04 = -1;
        this.A03 = 0;
        this.A0C = new byte[0];
        this.A0D = new byte[0];
    }
}
