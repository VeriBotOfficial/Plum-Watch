package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WI implements InterfaceC0278Cg {
    public static byte[] A0E;
    public static String[] A0F = {"FmtBUqGmzQvxm47AtoGl5GE", "5iXLyJPyDLcaPMUjk1v5bxBpoPhfo", "hif1Xiw3z0OLVixA8K1yUZiszA96", "VzETX2BwbL5Y", "rXQDE7FzOjIY2cTlxG1EbFIaNFkq3NBz", "hyxBaGmEw9nsGl9VO3HFyZpkQthqrgGl", "hfnp76HvDzKR", "cXQxcUyRSwddwq1B1B5vUbLw26Cn"};
    public long A00;
    public long A01;
    public InterfaceC0267Bm A02;
    public C0280Ck A03;
    public String A04;
    public boolean A05;
    public final C0284Cp A09;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean[] A0D = new boolean[3];
    public final C0281Cm A08 = new C0281Cm(7, 128);
    public final C0281Cm A06 = new C0281Cm(8, 128);
    public final C0281Cm A07 = new C0281Cm(6, 128);
    public final C0394Hh A0A = new C0394Hh();

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0E, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 73);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A0E = new byte[]{-47, -60, -65, -64, -54, -118, -68, -47, -66};
    }

    static {
        A01();
    }

    public WI(C0284Cp c0284Cp, boolean z, boolean z2) {
        this.A09 = c0284Cp;
        this.A0B = z;
        this.A0C = z2;
    }

    private void A02(long j, int r24, int r25, long j2) {
        if (!this.A05 || this.A03.A07()) {
            this.A08.A04(r25);
            this.A06.A04(r25);
            if (!this.A05) {
                if (this.A08.A03() && this.A06.A03()) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Arrays.copyOf(this.A08.A01, this.A08.A00));
                    arrayList.add(Arrays.copyOf(this.A06.A01, this.A06.A00));
                    C0389Hc spsData = C0390Hd.A06(this.A08.A01, 3, this.A08.A00);
                    C0388Hb c0388HbA05 = C0390Hd.A05(this.A06.A01, 3, this.A06.A00);
                    this.A02.A5j(Format.A03(this.A04, A00(0, 9, 18), null, -1, -1, spsData.A06, spsData.A02, -1.0f, arrayList, -1, spsData.A00, null));
                    this.A05 = true;
                    this.A03.A05(spsData);
                    this.A03.A04(c0388HbA05);
                    this.A08.A00();
                    this.A06.A00();
                }
            } else if (this.A08.A03()) {
                this.A03.A05(C0390Hd.A06(this.A08.A01, 3, this.A08.A00));
                this.A08.A00();
            } else if (this.A06.A03()) {
                this.A03.A04(C0390Hd.A05(this.A06.A01, 3, this.A06.A00));
                this.A06.A00();
            }
        }
        if (this.A07.A04(r25)) {
            C0281Cm c0281Cm = this.A07;
            String[] strArr = A0F;
            if (strArr[4].charAt(26) == strArr[5].charAt(26)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0F;
            strArr2[4] = "MYiVFEqyRoVR8PpaQvBVtWO0d80axIUe";
            strArr2[5] = "WESehlM6UD3i8IXgr5ZdByrcv93bSxFf";
            int unescapedLength = C0390Hd.A02(c0281Cm.A01, this.A07.A00);
            this.A0A.A0b(this.A07.A01, unescapedLength);
            this.A0A.A0Y(4);
            this.A09.A02(j2, this.A0A);
        }
        this.A03.A02(j, r24);
    }

    private void A03(long j, int r9, long j2) {
        if (!this.A05 || this.A03.A07()) {
            this.A08.A01(r9);
            this.A06.A01(r9);
        }
        this.A07.A01(r9);
        this.A03.A03(j, r9, j2);
    }

    private void A04(byte[] bArr, int r3, int r4) {
        if (!this.A05 || this.A03.A07()) {
            this.A08.A02(bArr, r3, r4);
            this.A06.A02(bArr, r3, r4);
        }
        this.A07.A02(bArr, r3, r4);
        this.A03.A06(bArr, r3, r4);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0278Cg
    public final void A4O(C0394Hh c0394Hh) {
        int offset;
        int r8 = c0394Hh.A06();
        int r4 = c0394Hh.A07();
        byte[] bArr = c0394Hh.A00;
        long j = this.A01;
        int offset2 = c0394Hh.A04();
        this.A01 = j + ((long) offset2);
        InterfaceC0267Bm interfaceC0267Bm = this.A02;
        int offset3 = c0394Hh.A04();
        interfaceC0267Bm.AEr(c0394Hh, offset3);
        while (true) {
            int r2 = C0390Hd.A04(bArr, r8, r4, this.A0D);
            if (r2 == r4) {
                A04(bArr, r8, r4);
                return;
            }
            int lengthToNalUnit = C0390Hd.A01(bArr, r2);
            int r7 = r2 - r8;
            String[] strArr = A0F;
            if (strArr[3].length() != strArr[6].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0F;
            strArr2[3] = "lQl99M6qnQlq";
            strArr2[6] = "jJKIbaSVKHql";
            if (r7 > 0) {
                A04(bArr, r8, r2);
            }
            int r10 = r4 - r2;
            long j2 = this.A01 - ((long) r10);
            if (r7 < 0) {
                offset = -r7;
                String[] strArr3 = A0F;
                if (strArr3[7].length() != strArr3[2].length()) {
                    String[] strArr4 = A0F;
                    strArr4[7] = "CFaupTF247UissJwn80OFqAOj9Vx";
                    strArr4[2] = "5OzpI30ijAeJlsq8Y1OyIdlDADpj";
                } else {
                    String[] strArr5 = A0F;
                    strArr5[1] = "eqTKDwhJaRXE4qM7uaf5ert1lQX8N";
                    strArr5[0] = "XXULpdZ36j09HmRAAM7fCX7";
                }
            } else {
                offset = 0;
            }
            A02(j2, r10, offset, this.A00);
            A03(j2, lengthToNalUnit, this.A00);
            r8 = r2 + 3;
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0278Cg
    public final void A4l(InterfaceC0260Bc interfaceC0260Bc, C0288Cu c0288Cu) {
        c0288Cu.A05();
        this.A04 = c0288Cu.A04();
        InterfaceC0267Bm interfaceC0267BmAFx = interfaceC0260Bc.AFx(c0288Cu.A03(), 2);
        this.A02 = interfaceC0267BmAFx;
        this.A03 = new C0280Ck(interfaceC0267BmAFx, this.A0B, this.A0C);
        this.A09.A03(interfaceC0260Bc, c0288Cu);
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
        this.A08.A00();
        this.A06.A00();
        this.A07.A00();
        this.A03.A01();
        this.A01 = 0L;
    }
}
