package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WH implements InterfaceC0278Cg {
    public static byte[] A0E;
    public static String[] A0F = {"NvpEV7R7ZS5uNQ5TFb57EvhjwIZCTQku", "DdUDSiCrGQUoEviiVingxcQFfwNbDa", "hetlnsRY2wqGSQpiRITV", "h6jp2Z", "H3YUjFwBN5I", "HDGGogJPAHFPfOUxVzLcmHcfpTDLo", "fvYnB4Gz7ZvwaQ8Y4EtF6ZMgsdzNJKEV", "DcduA0DmY9P8nwkm6XpLf73k0ckt"};
    public long A00;
    public long A01;
    public InterfaceC0267Bm A02;
    public Cl A03;
    public String A04;
    public boolean A05;
    public final C0284Cp A0B;
    public final boolean[] A0D = new boolean[3];
    public final C0281Cm A0A = new C0281Cm(32, 128);
    public final C0281Cm A08 = new C0281Cm(33, 128);
    public final C0281Cm A06 = new C0281Cm(34, 128);
    public final C0281Cm A07 = new C0281Cm(39, 128);
    public final C0281Cm A09 = new C0281Cm(40, 128);
    public final C0394Hh A0C = new C0394Hh();

    public static String A01(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0E, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 41);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        String[] strArr = A0F;
        if (strArr[4].length() == strArr[2].length()) {
            throw new RuntimeException();
        }
        A0F[3] = "YNSDJ1";
        A0E = new byte[]{121, 3, 7, 4, 99, 84, 80, 85, 84, 67, 126, 69, 78, 83, 91, 78, 72, 95, 78, 79, 11, 74, 88, 91, 78, 72, 95, 116, 89, 74, 95, 66, 68, 116, 66, 79, 72, 11, 93, 74, 71, 94, 78, 17, 11, 78, 81, 92, 93, 87, 23, 80, 93, 78, 91};
    }

    static {
        A02();
    }

    public WH(C0284Cp c0284Cp) {
        this.A0B = c0284Cp;
    }

    public static Format A00(String str, C0281Cm c0281Cm, C0281Cm c0281Cm2, C0281Cm c0281Cm3) {
        byte[] bArr = new byte[c0281Cm.A00 + c0281Cm2.A00 + c0281Cm3.A00];
        System.arraycopy(c0281Cm.A01, 0, bArr, 0, c0281Cm.A00);
        System.arraycopy(c0281Cm2.A01, 0, bArr, c0281Cm.A00, c0281Cm2.A00);
        System.arraycopy(c0281Cm3.A01, 0, bArr, c0281Cm.A00 + c0281Cm2.A00, c0281Cm3.A00);
        Hi hi = new Hi(c0281Cm2.A01, 0, c0281Cm2.A00);
        hi.A07(44);
        int i = hi.A05(3);
        hi.A06();
        hi.A07(88);
        hi.A07(8);
        int r2 = 0;
        for (int r1 = 0; r1 < i; r1++) {
            if (hi.A0A()) {
                r2 += 89;
            }
            if (hi.A0A()) {
                r2 += 8;
            }
        }
        hi.A07(r2);
        if (i > 0) {
            hi.A07((8 - i) * 2);
        }
        hi.A04();
        int chromaFormatIdc = hi.A04();
        if (chromaFormatIdc == 3) {
            hi.A06();
        }
        int picHeightInLumaSamples = hi.A04();
        int confWinLeftOffset = hi.A04();
        if (A0F[1].length() == 12) {
            throw new RuntimeException();
        }
        String[] strArr = A0F;
        strArr[4] = "a8PzOvYW3xW";
        strArr[2] = "i4yWj6LgSPQERWLdQfta";
        if (hi.A0A()) {
            int toSkip = hi.A04();
            int r8 = hi.A04();
            int subHeightC = hi.A04();
            int r3 = hi.A04();
            picHeightInLumaSamples -= (toSkip + r8) * ((chromaFormatIdc == 1 || chromaFormatIdc == 2) ? 2 : 1);
            confWinLeftOffset -= (subHeightC + r3) * (chromaFormatIdc == 1 ? 2 : 1);
        }
        hi.A04();
        hi.A04();
        int r4 = hi.A04();
        for (int r0 = hi.A0A() ? 0 : i; r0 <= i; r0++) {
            hi.A04();
            hi.A04();
            hi.A04();
        }
        hi.A04();
        hi.A04();
        hi.A04();
        hi.A04();
        hi.A04();
        hi.A04();
        if (hi.A0A() && hi.A0A()) {
            A05(hi);
        }
        hi.A07(2);
        if (hi.A0A()) {
            hi.A07(8);
            hi.A04();
            hi.A04();
            hi.A06();
        }
        A06(hi);
        if (hi.A0A()) {
            for (int r5 = 0; r5 < hi.A04(); r5++) {
                hi.A07(r4 + 4 + 1);
            }
        }
        hi.A07(2);
        float f = 1.0f;
        if (hi.A0A() && hi.A0A()) {
            int log2MaxPicOrderCntLsbMinus4 = hi.A05(8);
            if (log2MaxPicOrderCntLsbMinus4 == 255) {
                int r6 = hi.A05(16);
                int r7 = hi.A05(16);
                if (r6 != 0 && r7 != 0) {
                    f = r6 / r7;
                }
            } else {
                float[] fArr = C0390Hd.A04;
                String[] strArr2 = A0F;
                if (strArr2[4].length() == strArr2[2].length()) {
                    throw new RuntimeException();
                }
                String[] strArr3 = A0F;
                strArr3[4] = "Mq8kmMTSiz0";
                strArr3[2] = "TBAE07oWZ5Khy7farxDr";
                if (log2MaxPicOrderCntLsbMinus4 < fArr.length) {
                    f = C0390Hd.A04[log2MaxPicOrderCntLsbMinus4];
                } else {
                    Log.w(A01(0, 10, 24), A01(10, 35, 2) + log2MaxPicOrderCntLsbMinus4);
                }
            }
        }
        String strA01 = A01(45, 10, 17);
        List listSingletonList = Collections.singletonList(bArr);
        if (A0F[3].length() != 6) {
            String[] strArr4 = A0F;
            strArr4[7] = "REKIidOCsv4ptzsgivtfnGOww6JG";
            strArr4[5] = "T94vPaWVm7jdMSWQElc8luWGTOlSo";
            return Format.A03(str, strA01, null, -1, -1, picHeightInLumaSamples, confWinLeftOffset, -1.0f, listSingletonList, -1, f, null);
        }
        String[] strArr5 = A0F;
        strArr5[7] = "W2GdBlThEFkhmpYhDIzNH9YY1BaI";
        strArr5[5] = "0yDCfDeoWht2juYgXJKTHBbNY9ana";
        return Format.A03(str, strA01, null, -1, -1, picHeightInLumaSamples, confWinLeftOffset, -1.0f, listSingletonList, -1, f, null);
    }

    private void A03(long j, int r8, int r9, long j2) {
        if (this.A05) {
            this.A03.A02(j, r8);
        } else {
            this.A0A.A04(r9);
            this.A08.A04(r9);
            this.A06.A04(r9);
            if (this.A0A.A03() && this.A08.A03() && this.A06.A03()) {
                this.A02.A5j(A00(this.A04, this.A0A, this.A08, this.A06));
                this.A05 = true;
            }
        }
        if (this.A07.A04(r9)) {
            C0281Cm c0281Cm = this.A07;
            if (A0F[1].length() == 12) {
                throw new RuntimeException();
            }
            A0F[3] = "Yba7mj";
            this.A0C.A0b(this.A07.A01, C0390Hd.A02(c0281Cm.A01, this.A07.A00));
            this.A0C.A0Z(5);
            this.A0B.A02(j2, this.A0C);
        }
        if (this.A09.A04(r9)) {
            this.A0C.A0b(this.A09.A01, C0390Hd.A02(this.A09.A01, this.A09.A00));
            this.A0C.A0Z(5);
            this.A0B.A02(j2, this.A0C);
        }
    }

    private void A04(long j, int r10, int r11, long j2) {
        if (this.A05) {
            this.A03.A03(j, r10, r11, j2);
        } else {
            this.A0A.A01(r11);
            this.A08.A01(r11);
            this.A06.A01(r11);
        }
        this.A07.A01(r11);
        this.A09.A01(r11);
    }

    public static void A05(Hi hi) {
        for (int i = 0; i < 4; i++) {
            int r3 = 0;
            while (r3 < 6) {
                int matrixId = 1;
                if (!hi.A0A()) {
                    hi.A04();
                } else {
                    int sizeId = i << 1;
                    int r1 = Math.min(64, 1 << (sizeId + 4));
                    if (i > 1) {
                        hi.A03();
                    }
                    for (int sizeId2 = 0; sizeId2 < r1; sizeId2++) {
                        hi.A03();
                    }
                }
                if (i == 3) {
                    matrixId = 3;
                }
                r3 += matrixId;
            }
        }
    }

    public static void A06(Hi hi) {
        int r6 = hi.A04();
        boolean zA0A = false;
        int numNegativePics = 0;
        for (int stRpsIdx = 0; stRpsIdx < r6; stRpsIdx++) {
            if (stRpsIdx != 0) {
                zA0A = hi.A0A();
            }
            if (zA0A) {
                hi.A06();
                hi.A04();
                for (int r1 = 0; r1 <= numNegativePics; r1++) {
                    if (hi.A0A()) {
                        hi.A06();
                    }
                }
            } else {
                int previousNumDeltaPocs = hi.A04();
                int r2 = hi.A04();
                numNegativePics = previousNumDeltaPocs + r2;
                for (int numShortTermRefPicSets = 0; numShortTermRefPicSets < previousNumDeltaPocs; numShortTermRefPicSets++) {
                    hi.A04();
                    hi.A06();
                }
                for (int numShortTermRefPicSets2 = 0; numShortTermRefPicSets2 < r2; numShortTermRefPicSets2++) {
                    hi.A04();
                    hi.A06();
                }
            }
        }
    }

    private void A07(byte[] bArr, int r3, int r4) {
        if (this.A05) {
            this.A03.A04(bArr, r3, r4);
        } else {
            this.A0A.A02(bArr, r3, r4);
            this.A08.A02(bArr, r3, r4);
            this.A06.A02(bArr, r3, r4);
        }
        this.A07.A02(bArr, r3, r4);
        this.A09.A02(bArr, r3, r4);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0278Cg
    public final void A4O(C0394Hh c0394Hh) {
        while (true) {
            int r3 = c0394Hh.A04();
            if (A0F[1].length() == 12) {
                throw new RuntimeException();
            }
            String[] strArr = A0F;
            strArr[0] = "AvzYB124iDQiX3hdxqfkLksaQ25q0Ga1";
            strArr[6] = "Nv2bR4D3VQ28suo5ivBlL2099SuCEJEb";
            if (r3 > 0) {
                int r7 = c0394Hh.A06();
                int r5 = c0394Hh.A07();
                byte[] bArr = c0394Hh.A00;
                long j = this.A01;
                int offset = c0394Hh.A04();
                this.A01 = j + ((long) offset);
                InterfaceC0267Bm interfaceC0267Bm = this.A02;
                int offset2 = c0394Hh.A04();
                interfaceC0267Bm.AEr(c0394Hh, offset2);
                while (r7 < r5) {
                    int r4 = C0390Hd.A04(bArr, r7, r5, this.A0D);
                    if (r4 == r5) {
                        A07(bArr, r7, r5);
                        return;
                    }
                    int bytesWrittenPastPosition = C0390Hd.A00(bArr, r4);
                    int r2 = r4 - r7;
                    if (r2 > 0) {
                        A07(bArr, r7, r4);
                    }
                    int r10 = r5 - r4;
                    long j2 = this.A01 - ((long) r10);
                    int offset3 = r2 < 0 ? -r2 : 0;
                    A03(j2, r10, offset3, this.A00);
                    long absolutePosition = this.A00;
                    A04(j2, r10, bytesWrittenPastPosition, absolutePosition);
                    r7 = r4 + 3;
                }
            } else {
                return;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0278Cg
    public final void A4l(InterfaceC0260Bc interfaceC0260Bc, C0288Cu c0288Cu) {
        c0288Cu.A05();
        this.A04 = c0288Cu.A04();
        InterfaceC0267Bm interfaceC0267BmAFx = interfaceC0260Bc.AFx(c0288Cu.A03(), 2);
        this.A02 = interfaceC0267BmAFx;
        this.A03 = new Cl(interfaceC0267BmAFx);
        this.A0B.A03(interfaceC0260Bc, c0288Cu);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0278Cg
    public final void ADi() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0278Cg
    public final void ADj(long j, boolean z) {
        this.A00 = j;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0278Cg
    public final void AEv() {
        C0390Hd.A0B(this.A0D);
        this.A0A.A00();
        this.A08.A00();
        this.A06.A00();
        this.A07.A00();
        this.A09.A00();
        this.A03.A01();
        this.A01 = 0L;
    }
}
