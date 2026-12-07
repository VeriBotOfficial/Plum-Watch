package com.facebook.ads.redexgen.X;

import android.util.SparseArray;
import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WB implements InterfaceC0258Ba {
    public static String[] A08 = {"pV6afMZIVEGTOqSkK4PJAxqV3cRTXe0d", "IAHwWl6p9dkO64XBfZ0QYdoG1FARrH3l", "8O8qDLmpQAmlCV9yXa4a4pqjSYQFT4zH", "zdF1gQZIlZar6BQddk1LhfG9pE3e2nBq", "3CFwU8lFm", "v9T9Lg78nTaSAiVLG9Jw7rJGA2UCfL0z", "6lAaLpwrnWkg", "Pzi"};
    public static final InterfaceC0261Bd A09 = new WC();
    public long A00;
    public InterfaceC0260Bc A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final SparseArray<C0282Cn> A05;
    public final C0394Hh A06;
    public final C0405Ht A07;

    public WB() {
        this(new C0405Ht(0L));
    }

    public WB(C0405Ht c0405Ht) {
        this.A07 = c0405Ht;
        this.A06 = new C0394Hh(4096);
        this.A05 = new SparseArray<>();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0258Ba
    public final void A8e(InterfaceC0260Bc interfaceC0260Bc) {
        this.A01 = interfaceC0260Bc;
        interfaceC0260Bc.AEx(new X0(-9223372036854775807L));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0258Ba
    public final int AE9(InterfaceC0259Bb interfaceC0259Bb, C0263Bh c0263Bh) throws InterruptedException, IOException {
        long j;
        if (!interfaceC0259Bb.ADm(this.A06.A00, 0, 4, true)) {
            return -1;
        }
        this.A06.A0Y(0);
        int r1 = this.A06.A08();
        if (r1 == 441) {
            return -1;
        }
        if (r1 == 442) {
            interfaceC0259Bb.ADl(this.A06.A00, 0, 10);
            this.A06.A0Y(9);
            int nextStartCode = this.A06.A0E();
            interfaceC0259Bb.AFe((nextStartCode & 7) + 14);
            return 0;
        }
        if (r1 == 443) {
            interfaceC0259Bb.ADl(this.A06.A00, 0, 2);
            this.A06.A0Y(0);
            int nextStartCode2 = this.A06.A0I();
            int r3 = nextStartCode2 + 6;
            if (A08[7].length() != 22) {
                String[] strArr = A08;
                strArr[5] = "HKquBkRqV5bg6e7zOk5qC1bF2o25gd0c";
                strArr[0] = "faW9VDigV6ilhrF8PW3drZ4wwMfODA0N";
                interfaceC0259Bb.AFe(r3);
                return 0;
            }
        } else {
            int nextStartCode3 = r1 & (-256);
            if ((nextStartCode3 >> 8) != 1) {
                interfaceC0259Bb.AFe(1);
                return 0;
            }
            int r7 = r1 & 255;
            C0282Cn c0282Cn = this.A05.get(r7);
            if (!this.A02) {
                if (c0282Cn == null) {
                    InterfaceC0278Cg elementaryStreamReader = null;
                    if (r7 == 189) {
                        elementaryStreamReader = new WQ();
                        this.A03 = true;
                        this.A00 = interfaceC0259Bb.A7a();
                    } else if ((r7 & 224) == 192) {
                        elementaryStreamReader = new WE();
                        this.A03 = true;
                        this.A00 = interfaceC0259Bb.A7a();
                    } else if ((r7 & 240) == 224) {
                        elementaryStreamReader = new WJ();
                        this.A04 = true;
                        this.A00 = interfaceC0259Bb.A7a();
                    }
                    if (elementaryStreamReader != null) {
                        elementaryStreamReader.A4l(this.A01, new C0288Cu(r7, 256));
                        c0282Cn = new C0282Cn(elementaryStreamReader, this.A07);
                        this.A05.put(r7, c0282Cn);
                    }
                }
                if (this.A03 && this.A04) {
                    j = this.A00 + 8192;
                } else {
                    j = 1048576;
                }
                if (interfaceC0259Bb.A7a() > j) {
                    this.A02 = true;
                    InterfaceC0260Bc interfaceC0260Bc = this.A01;
                    if (A08[6].length() != 7) {
                        A08[4] = "xdmI1xGjCkbROfx6HlMFi8Q1HtnAUXbK";
                        interfaceC0260Bc.A5T();
                    }
                }
            }
            interfaceC0259Bb.ADl(this.A06.A00, 0, 2);
            this.A06.A0Y(0);
            int nextStartCode4 = this.A06.A0I();
            int r2 = nextStartCode4 + 6;
            if (c0282Cn == null) {
                interfaceC0259Bb.AFe(r2);
            } else {
                this.A06.A0W(r2);
                interfaceC0259Bb.readFully(this.A06.A00, 0, r2);
                this.A06.A0Y(6);
                c0282Cn.A03(this.A06);
                C0394Hh c0394Hh = this.A06;
                int nextStartCode5 = c0394Hh.A05();
                c0394Hh.A0X(nextStartCode5);
            }
            return 0;
        }
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0258Ba
    public final void AEw(long j, long j2) {
        this.A07.A08();
        for (int r1 = 0; r1 < i; r1++) {
            this.A05.valueAt(r1).A02();
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0258Ba
    public final boolean AFg(InterfaceC0259Bb interfaceC0259Bb) throws InterruptedException, IOException {
        byte[] bArr = new byte[14];
        interfaceC0259Bb.ADl(bArr, 0, 14);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4) {
            return false;
        }
        int r7 = bArr[8] & 4;
        if (A08[4].length() != 31) {
            A08[6] = "Yb1F33WkxQfWiaSVh137";
            if (r7 != 4) {
                return false;
            }
            String[] strArr = A08;
            if (strArr[5].charAt(30) == strArr[0].charAt(30)) {
                String[] strArr2 = A08;
                strArr2[2] = "0jRSG84WTzZndWahG37MGXBabYk0DmjV";
                strArr2[3] = "QaZZpRdUVGXpS1N3yC2DPVE3W204sMee";
                if ((bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
                    return false;
                }
                int packStuffingLength = bArr[13] & 7;
                interfaceC0259Bb.A3S(packStuffingLength);
                interfaceC0259Bb.ADl(bArr, 0, 3);
                int packStuffingLength2 = bArr[0];
                int r1 = (packStuffingLength2 & 255) << 16;
                int packStuffingLength3 = bArr[1];
                int r2 = r1 | ((packStuffingLength3 & 255) << 8);
                int packStuffingLength4 = bArr[2];
                return 1 == ((packStuffingLength4 & 255) | r2);
            }
        }
        throw new RuntimeException();
    }
}
