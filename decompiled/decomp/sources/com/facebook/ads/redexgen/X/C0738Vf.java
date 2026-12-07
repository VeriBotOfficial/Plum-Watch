package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0738Vf implements InterfaceC0267Bm {
    public static String[] A0F = {"J778k2tN1A71aNteuaiayf8W9Cwuw9", "SddvXAFvjaaaNZPS5hBFE72C4u8NAkzU", "DlS6L0Rs4yOHZbnixJzGuxf7gpgZ1", "jQlCDwUBXdtP", "ybgFHcAQFxf90xR6S9k4k72uXmSANsHZ", "TXMpPdQfareL1guTNfB0PsKfFvbJoTHv", "R2X9ywuliv1XsGmKXBlkokivcnsZ5nAf", "17XTwjN4yTPZEt52JUGlNgZMXTvW6CfX"};
    public long A00;
    public long A01;
    public Format A02;
    public Format A03;
    public C0330Er A04;
    public C0330Er A05;
    public C0330Er A06;
    public InterfaceC0331Es A07;
    public boolean A08;
    public boolean A09;
    public final int A0A;
    public final C0328Ep A0B;
    public final C0329Eq A0C;
    public final GU A0D;
    public final C0394Hh A0E;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private void A07(XE xe, C0328Ep c0328Ep) {
        int r10;
        long j = c0328Ep.A01;
        this.A0E.A0W(1);
        A06(j, this.A0E.A00, 1);
        long j2 = j + 1;
        byte b = this.A0E.A00[0];
        boolean z = (b & 128) != 0;
        int r8 = b & 127;
        if (xe.A02.A04 == null) {
            xe.A02.A04 = new byte[16];
        }
        A06(j2, xe.A02.A04, r8);
        long j3 = j2 + ((long) r8);
        if (z) {
            this.A0E.A0W(2);
            A06(j3, this.A0E.A00, 2);
            j3 += 2;
            r10 = this.A0E.A0I();
        } else {
            r10 = 1;
            if (A0F[4].charAt(3) != 'F') {
                throw new RuntimeException();
            }
            String[] strArr = A0F;
            strArr[7] = "qfwCamou4xH4TsJy70kUYaPJ1paRPrQS";
            strArr[6] = "GMGbKrn5SK4TcHFeKaSIsaM2NwTeIDah";
        }
        int[] r11 = xe.A02.A06;
        if (r11 == null || r11.length < r10) {
            r11 = new int[r10];
        }
        int[] r12 = xe.A02.A07;
        if (A0F[1].charAt(27) == 'T') {
            throw new RuntimeException();
        }
        A0F[3] = "l74rmj1cvzMl";
        if (r12 == null || r12.length < r10) {
            r12 = new int[r10];
            if (A0F[3].length() != 12) {
                A0F[5] = "mTjJh6O10GTQKtsNTzpZkGXCEgBidJyY";
            } else {
                String[] strArr2 = A0F;
                strArr2[2] = "gGnYbSzqov18WRGS84osGLTli7oQ4";
                strArr2[0] = "bcZjTvBd8pDqGicoFFRFmeT3NfcxuZ";
            }
        }
        if (z) {
            int r3 = r10 * 6;
            this.A0E.A0W(r3);
            A06(j3, this.A0E.A00, r3);
            j3 += (long) r3;
            this.A0E.A0Y(0);
            for (int r4 = 0; r4 < r10; r4++) {
                r11[r4] = this.A0E.A0I();
                r12[r4] = this.A0E.A0H();
            }
        } else {
            r11[0] = 0;
            r12[0] = c0328Ep.A00 - ((int) (j3 - c0328Ep.A01));
        }
        C0266Bl c0266Bl = c0328Ep.A02;
        xe.A02.A03(r10, r11, r12, c0266Bl.A03, xe.A02.A04, c0266Bl.A01, c0266Bl.A02, c0266Bl.A00);
        int r5 = (int) (j3 - c0328Ep.A01);
        c0328Ep.A01 += (long) r5;
        c0328Ep.A00 -= r5;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0267Bm
    public final void AEs(long j, int r13, int r14, int r15, C0266Bl c0266Bl) {
        if (this.A08) {
            A5j(this.A03);
        }
        if (this.A09) {
            if ((r13 & 1) == 0 || !this.A0C.A0J(j)) {
                return;
            } else {
                this.A09 = false;
            }
        }
        this.A0C.A0G(j + this.A00, r13, (this.A01 - ((long) r14)) - ((long) r15), r14, c0266Bl);
    }

    public C0738Vf(GU gu) {
        this.A0D = gu;
        int r3 = gu.A76();
        this.A0A = r3;
        this.A0C = new C0329Eq();
        this.A0B = new C0328Ep();
        this.A0E = new C0394Hh(32);
        C0330Er c0330Er = new C0330Er(0L, r3);
        this.A04 = c0330Er;
        this.A05 = c0330Er;
        this.A06 = c0330Er;
    }

    private int A00(int r7) {
        if (!this.A06.A02) {
            this.A06.A02(this.A0D.A3T(), new C0330Er(this.A06.A03, this.A0A));
        }
        return Math.min(r7, (int) (this.A06.A03 - this.A01));
    }

    public static Format A01(Format format, long j) {
        if (format == null) {
            return null;
        }
        if (A0F[5].charAt(18) == 'x') {
            throw new RuntimeException();
        }
        A0F[5] = "lOB1PW6jUN1Flr4ublIocLHYYSFUXZqB";
        if (j != 0 && format.A0G != Long.MAX_VALUE) {
            return format.A0H(format.A0G + j);
        }
        return format;
    }

    private void A02(int r6) {
        long j = this.A01 + ((long) r6);
        this.A01 = j;
        if (j == this.A06.A03) {
            this.A06 = this.A06.A00;
        }
    }

    private void A03(long j) {
        while (j >= this.A05.A03) {
            this.A05 = this.A05.A00;
        }
    }

    private void A04(long j) {
        if (j == -1) {
            return;
        }
        while (j >= this.A04.A03) {
            this.A0D.AEP(this.A04.A01);
            this.A04 = this.A04.A01();
        }
        if (this.A05.A04 < this.A04.A04) {
            this.A05 = this.A04;
        }
    }

    private void A05(long j, ByteBuffer byteBuffer, int r7) {
        A03(j);
        while (r7 > 0) {
            int remaining = (int) (this.A05.A03 - j);
            int r2 = Math.min(r7, remaining);
            byte[] bArr = this.A05.A01.A01;
            int remaining2 = this.A05.A00(j);
            byteBuffer.put(bArr, remaining2, r2);
            r7 -= r2;
            j += (long) r2;
            if (j == this.A05.A03) {
                this.A05 = this.A05.A00;
            }
        }
    }

    private void A06(long j, byte[] bArr, int r9) {
        A03(j);
        int r3 = r9;
        while (r3 > 0) {
            int r4 = Math.min(r3, (int) (this.A05.A03 - j));
            byte[] bArr2 = this.A05.A01.A01;
            int toCopy = this.A05.A00(j);
            int remaining = r9 - r3;
            System.arraycopy(bArr2, toCopy, bArr, remaining, r4);
            r3 -= r4;
            j += (long) r4;
            if (j == this.A05.A03) {
                this.A05 = this.A05.A00;
            }
        }
    }

    private void A08(C0330Er c0330Er) {
        if (!c0330Er.A02) {
            return;
        }
        boolean z = this.A06.A02;
        int r3 = (z ? 1 : 0) + (((int) (this.A06.A04 - c0330Er.A04)) / this.A0A);
        if (A0F[5].charAt(18) == 'x') {
            throw new RuntimeException();
        }
        A0F[1] = "iejtrz5gn5ypfg4If5spWIciPKrb2ZMM";
        GT[] gtArr = new GT[r3];
        for (int r1 = 0; r1 < gtArr.length; r1++) {
            gtArr[r1] = c0330Er.A01;
            c0330Er = c0330Er.A01();
        }
        this.A0D.AEQ(gtArr);
    }

    private final void A09(boolean z) {
        this.A0C.A0H(z);
        A08(this.A04);
        C0330Er c0330Er = new C0330Er(0L, this.A0A);
        this.A04 = c0330Er;
        this.A05 = c0330Er;
        this.A06 = c0330Er;
        this.A01 = 0L;
        this.A0D.AFy();
    }

    public final int A0A() {
        return this.A0C.A07();
    }

    public final int A0B() {
        return this.A0C.A05();
    }

    public final int A0C() {
        return this.A0C.A06();
    }

    public final int A0D(long j, boolean z, boolean z2) {
        return this.A0C.A08(j, z, z2);
    }

    public final int A0E(C9X c9x, XE xe, boolean z, boolean z2, long j) {
        int result = this.A0C.A09(c9x, xe, z, z2, this.A02, this.A0B);
        switch (result) {
            case -5:
                this.A02 = c9x.A00;
                return -5;
            case -4:
                if (!xe.A04()) {
                    if (xe.A00 < j) {
                        String[] strArr = A0F;
                        String str = strArr[2];
                        String str2 = strArr[0];
                        int length = str.length();
                        int result2 = str2.length();
                        if (length == result2) {
                            throw new RuntimeException();
                        }
                        A0F[3] = "3oC8GcXqxYNt";
                        xe.A00(Integer.MIN_VALUE);
                    }
                    if (xe.A0A()) {
                        A07(xe, this.A0B);
                    }
                    int result3 = this.A0B.A00;
                    xe.A09(result3);
                    long j2 = this.A0B.A01;
                    ByteBuffer byteBuffer = xe.A01;
                    int result4 = this.A0B.A00;
                    A05(j2, byteBuffer, result4);
                    return -4;
                }
                return -4;
            case -3:
                return -3;
            default:
                throw new IllegalStateException();
        }
    }

    public final long A0F() {
        return this.A0C.A0B();
    }

    public final Format A0G() {
        return this.A0C.A0E();
    }

    public final void A0H() {
        A04(this.A0C.A0A());
    }

    public final void A0I() {
        A09(false);
    }

    public final void A0J() {
        this.A0C.A0F();
        this.A05 = this.A04;
    }

    public final void A0K(long j, boolean z, boolean z2) {
        A04(this.A0C.A0D(j, z, z2));
    }

    public final void A0L(InterfaceC0331Es interfaceC0331Es) {
        this.A07 = interfaceC0331Es;
    }

    public final boolean A0M() {
        return this.A0C.A0I();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0267Bm
    public final void A5j(Format format) {
        Format formatA01 = A01(format, this.A00);
        boolean formatChanged = this.A0C.A0K(formatA01);
        this.A03 = format;
        this.A08 = false;
        InterfaceC0331Es interfaceC0331Es = this.A07;
        if (interfaceC0331Es != null && formatChanged) {
            interfaceC0331Es.ADI(formatA01);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0267Bm
    public final int AEq(InterfaceC0259Bb interfaceC0259Bb, int r7, boolean z) throws InterruptedException, IOException {
        int r1 = interfaceC0259Bb.read(this.A06.A01.A01, this.A06.A00(this.A01), A00(r7));
        if (r1 == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        A02(r1);
        return r1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0267Bm
    public final void AEr(C0394Hh c0394Hh, int r7) {
        while (r7 > 0) {
            int r4 = A00(r7);
            byte[] bArr = this.A06.A01.A01;
            int bytesAppended = this.A06.A00(this.A01);
            c0394Hh.A0c(bArr, bytesAppended, r4);
            r7 -= r4;
            A02(r4);
        }
    }
}
