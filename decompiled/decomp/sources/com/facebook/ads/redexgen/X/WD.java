package com.facebook.ads.redexgen.X;

import android.util.Log;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WD implements InterfaceC0289Cv {
    public static byte[] A0C;
    public static String[] A0D = {"wYbCHe4PqE0rUTWdo8mFq0UBpfkRDoC", "CuNoFwrXbx7Fup1Bnz4crpheboHEAq61", "i4a35YUA6bJnEiUQjLdSeulU0LA5VC2", "DQj4nZO33GsRRuNygGqDxWwIbU", "NTzjfKAdqL5R4ni", "Zn", "9Rh66LtnIoGSEkHARJ7O", "nCQ56kMXgmV4b9DPw80w9mtudgrGO1uA"};
    public int A00;
    public int A01;
    public int A02;
    public long A04;
    public C0405Ht A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public final InterfaceC0278Cg A0A;
    public final C0393Hg A0B = new C0393Hg(new byte[10]);
    public int A03 = 0;

    public static String A00(int r4, int r5, int r6) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0C, r4, r4 + r5);
        int r7 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A0D;
            if (strArr[6].length() == strArr[4].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0D;
            strArr2[6] = "tGST5WGrXasfnynKry2Y";
            strArr2[4] = "X7BCEDGkhqj2a0M";
            if (r7 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[r7] = (byte) ((bArrCopyOfRange[r7] - r6) - 105);
            r7++;
        }
    }

    public static void A02() {
        A0C = new byte[]{-37, 40, 42, 45, 32, -37, 29, 52, 47, 32, 46, -44, -23, -9, -42, -23, -27, -24, -23, -10, -14, 11, 2, 21, 13, 2, 0, 17, 2, 1, -67, 16, 17, -2, 15, 17, -67, 0, 12, 1, 2, -67, 13, 15, 2, 3, 6, 21, -41, -67, 40, 65, 56, 75, 67, 56, 54, 71, 56, 55, -13, 70, 71, 52, 69, 71, -13, 60, 65, 55, 60, 54, 52, 71, 66, 69, -13, 69, 56, 52, 55, 60, 65, 58, -13, 56, 75, 71, 56, 65, 55, 56, 55, -13, 59, 56, 52, 55, 56, 69, -2, 23, 14, 33, 25, 14, 12, 29, 14, 13, -55, 28, 29, 10, 27, 29, -55, 18, 23, 13, 18, 12, 10, 29, 24, 27, -29, -55, 14, 33, 25, 14, 12, 29, 14, 13, -55};
    }

    static {
        A02();
    }

    public WD(InterfaceC0278Cg interfaceC0278Cg) {
        this.A0A = interfaceC0278Cg;
    }

    private void A01() {
        this.A0B.A07(0);
        this.A04 = -9223372036854775807L;
        if (this.A08) {
            this.A0B.A08(4);
            long jA04 = ((long) this.A0B.A04(3)) << 30;
            this.A0B.A08(1);
            long pts = this.A0B.A04(15) << 15;
            long j = jA04 | pts;
            this.A0B.A08(1);
            long pts2 = this.A0B.A04(15);
            long j2 = j | pts2;
            this.A0B.A08(1);
            if (!this.A09 && this.A07) {
                this.A0B.A08(4);
                long pts3 = this.A0B.A04(3);
                this.A0B.A08(1);
                long pts4 = (pts3 << 30) | ((long) (this.A0B.A04(15) << 15));
                this.A0B.A08(1);
                long pts5 = pts4 | ((long) this.A0B.A04(15));
                this.A0B.A08(1);
                this.A05.A07(pts5);
                this.A09 = true;
            }
            this.A04 = this.A05.A07(j2);
        }
    }

    private void A03(int r2) {
        this.A03 = r2;
        this.A00 = 0;
    }

    private boolean A04() {
        this.A0B.A07(0);
        int r6 = this.A0B.A04(24);
        if (r6 != 1) {
            Log.w(A00(11, 9, 27), A00(20, 30, 52) + r6);
            this.A02 = -1;
            return false;
        }
        this.A0B.A08(8);
        int r5 = this.A0B.A04(16);
        this.A0B.A08(5);
        this.A06 = this.A0B.A0F();
        this.A0B.A08(2);
        this.A08 = this.A0B.A0F();
        this.A07 = this.A0B.A0F();
        this.A0B.A08(6);
        int packetLength = this.A0B.A04(8);
        this.A01 = packetLength;
        if (r5 == 0) {
            this.A02 = -1;
        } else {
            int startCodePrefix = r5 + 6;
            this.A02 = (startCodePrefix - 9) - packetLength;
        }
        return true;
    }

    private boolean A05(C0394Hh c0394Hh, byte[] bArr, int r6) {
        int r2 = Math.min(c0394Hh.A04(), r6 - this.A00);
        if (r2 <= 0) {
            return true;
        }
        if (bArr == null) {
            c0394Hh.A0Z(r2);
        } else {
            int bytesToRead = this.A00;
            c0394Hh.A0c(bArr, bytesToRead, r2);
        }
        int bytesToRead2 = this.A00;
        int bytesToRead3 = bytesToRead2 + r2;
        this.A00 = bytesToRead3;
        return bytesToRead3 == r6;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00e8  */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0289Cv
    public final void A4P(C0394Hh c0394Hh, boolean z) throws C02129d {
        if (z) {
            int r6 = this.A03;
            String strA00 = A00(11, 9, 27);
            switch (r6) {
                case 2:
                    Log.w(strA00, A00(50, 50, 106));
                    break;
                case 3:
                    int r7 = this.A02;
                    String[] strArr = A0D;
                    if (strArr[1].charAt(7) != strArr[7].charAt(7)) {
                        A0D[3] = "iT6qZLxrsL5nFXzA5eMWRbmPpry";
                        if (r7 != -1) {
                            Log.w(strA00, A00(100, 37, 64) + this.A02 + A00(0, 11, 82));
                        }
                    } else {
                        String[] strArr2 = A0D;
                        strArr2[6] = "yVWHAKGbYqdJQnId175P";
                        strArr2[4] = "7JSMzt33eVYw0UR";
                        if (r7 != -1) {
                            Log.w(strA00, A00(100, 37, 64) + this.A02 + A00(0, 11, 82));
                        }
                    }
                    this.A0A.ADi();
                    break;
            }
            A03(1);
        }
        while (c0394Hh.A04() > 0) {
            switch (this.A03) {
                case 0:
                    c0394Hh.A0Z(c0394Hh.A04());
                    break;
                case 1:
                    if (A05(c0394Hh, this.A0B.A00, 9)) {
                        A03(A04() ? 2 : 0);
                    }
                    break;
                case 2:
                    if (A05(c0394Hh, this.A0B.A00, Math.min(10, this.A01)) && A05(c0394Hh, null, this.A01)) {
                        A01();
                        this.A0A.ADj(this.A04, this.A06);
                        A03(3);
                    }
                    break;
                case 3:
                    int r8 = c0394Hh.A04();
                    String[] strArr3 = A0D;
                    if (strArr3[0].length() != strArr3[2].length()) {
                        throw new RuntimeException();
                    }
                    A0D[3] = "hjut4LIYfO6UEnzCC4LSiWMZuOq2ZkQ";
                    int r0 = this.A02;
                    int r5 = r0 != -1 ? r8 - r0 : 0;
                    if (r5 > 0) {
                        r8 -= r5;
                        c0394Hh.A0X(c0394Hh.A06() + r8);
                    }
                    this.A0A.A4O(c0394Hh);
                    int r1 = this.A02;
                    if (r1 != -1) {
                        int r2 = r1 - r8;
                        this.A02 = r2;
                        if (r2 == 0) {
                            this.A0A.ADi();
                            A03(1);
                        }
                    }
                    break;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0289Cv
    public final void A8g(C0405Ht c0405Ht, InterfaceC0260Bc interfaceC0260Bc, C0288Cu c0288Cu) {
        this.A05 = c0405Ht;
        this.A0A.A4l(interfaceC0260Bc, c0288Cu);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0289Cv
    public final void AEv() {
        this.A03 = 0;
        this.A00 = 0;
        this.A09 = false;
        this.A0A.AEv();
    }
}
