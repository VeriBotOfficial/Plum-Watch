package com.facebook.ads.redexgen.X;

import android.util.Pair;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WF implements InterfaceC0278Cg {
    public static byte[] A0K;
    public static String[] A0L = {"UXkay4rUGskktYzxNvudWKkCsEVxw", "TbZCK2AobFbud3dzlhL4ME6xz6dWV35u", "g54hQOaX", "Hzwenjp7P2fY81mJ8QBm2GDgQOuz90wV", "pL9ldBQtoqrc20elRWolxWe4zjdgoW6T", "TPLjBFOallz6251M1W6TB1HqEI4wd", "DLwQdeQQFfiBx7iMVYuUh1sumwfdr4oM", "y7d3scFL40rvPqI5TaUsSswOsLgzDZPi"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public long A09;
    public long A0A;
    public long A0B;
    public Format A0C;
    public InterfaceC0267Bm A0D;
    public String A0E;
    public boolean A0F;
    public boolean A0G;
    public final C0393Hg A0H;
    public final C0394Hh A0I;
    public final String A0J;

    public static String A03(int r4, int r5, int r6) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0K, r4, r4 + r5);
        int r7 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A0L[1].charAt(8) != 'b') {
                throw new RuntimeException();
            }
            String[] strArr = A0L;
            strArr[6] = "y88DdvbFX6MPRa9z5ZeTPeJlbkGd2RA6";
            strArr[4] = "7eDKdIkFThzm8wa04NY5bFVXWVarNGHW";
            if (r7 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[r7] = (byte) ((bArrCopyOfRange[r7] ^ r6) ^ 112);
            r7++;
        }
    }

    public static void A04() {
        A0K = new byte[]{57, 45, 60, 49, 55, 119, 53, 40, 108, 57, 117, 52, 57, 44, 53};
    }

    static {
        A04();
    }

    public WF(String str) {
        this.A0J = str;
        C0394Hh c0394Hh = new C0394Hh(1024);
        this.A0I = c0394Hh;
        this.A0H = new C0393Hg(c0394Hh.A00);
    }

    private int A00(C0393Hg c0393Hg) throws C02129d {
        int r2 = c0393Hg.A01();
        Pair<Integer, Integer> config = HM.A02(c0393Hg, true);
        int bitsLeft = ((Integer) config.first).intValue();
        this.A05 = bitsLeft;
        int bitsLeft2 = ((Integer) config.second).intValue();
        this.A02 = bitsLeft2;
        int bitsLeft3 = c0393Hg.A01();
        return r2 - bitsLeft3;
    }

    private int A01(C0393Hg c0393Hg) throws C02129d {
        int tmp;
        int r2 = 0;
        int muxSlotLengthBytes = this.A03;
        if (muxSlotLengthBytes == 0) {
            do {
                tmp = c0393Hg.A04(8);
                r2 += tmp;
            } while (tmp == 255);
            return r2;
        }
        throw new C02129d();
    }

    public static long A02(C0393Hg c0393Hg) {
        int bytesForValue = c0393Hg.A04(2);
        return c0393Hg.A04((bytesForValue + 1) * 8);
    }

    private void A05(int r3) {
        this.A0I.A0W(r3);
        this.A0H.A0B(this.A0I.A00);
    }

    private void A06(C0393Hg c0393Hg) throws C02129d {
        boolean useSameStreamMux = c0393Hg.A0F();
        if (!useSameStreamMux) {
            this.A0G = true;
            A08(c0393Hg);
        } else {
            boolean useSameStreamMux2 = this.A0G;
            if (!useSameStreamMux2) {
                return;
            }
        }
        int r3 = this.A00;
        if (A0L[2].length() != 8) {
            throw new RuntimeException();
        }
        A0L[1] = "yEjpzXBGbjL6zW81s4nwg5Kx41FgkglX";
        if (r3 == 0) {
            if (this.A04 == 0) {
                A09(c0393Hg, A01(c0393Hg));
                boolean useSameStreamMux3 = this.A0F;
                if (useSameStreamMux3) {
                    c0393Hg.A08((int) this.A09);
                    return;
                }
                return;
            }
            throw new C02129d();
        }
        throw new C02129d();
    }

    private void A07(C0393Hg c0393Hg) {
        int r0 = c0393Hg.A04(3);
        this.A03 = r0;
        switch (r0) {
            case 0:
                c0393Hg.A08(8);
                break;
            case 1:
                c0393Hg.A08(9);
                break;
            case 3:
            case 4:
            case 5:
                c0393Hg.A08(6);
                break;
            case 6:
            case 7:
                c0393Hg.A08(1);
                break;
        }
    }

    private void A08(C0393Hg c0393Hg) throws C02129d {
        boolean otherDataLenEsc;
        int r2 = c0393Hg.A04(1);
        int r0 = r2 == 1 ? c0393Hg.A04(1) : 0;
        this.A00 = r0;
        if (r0 == 0) {
            if (r2 == 1) {
                A02(c0393Hg);
            }
            if (c0393Hg.A0F()) {
                this.A04 = c0393Hg.A04(6);
                int r1 = c0393Hg.A04(4);
                int r3 = c0393Hg.A04(3);
                if (r1 == 0 && r3 == 0) {
                    if (r2 == 0) {
                        int r4 = c0393Hg.A03();
                        int r5 = A00(c0393Hg);
                        c0393Hg.A07(r4);
                        byte[] bArr = new byte[(r5 + 7) / 8];
                        c0393Hg.A0D(bArr, 0, r5);
                        Format formatA07 = Format.A07(this.A0E, A03(0, 15, 40), null, -1, -1, this.A02, this.A05, Collections.singletonList(bArr), null, 0, this.A0J);
                        if (!formatA07.equals(this.A0C)) {
                            this.A0C = formatA07;
                            this.A0A = 1024000000 / ((long) formatA07.A0C);
                            this.A0D.A5j(formatA07);
                        }
                    } else {
                        c0393Hg.A08(((int) A02(c0393Hg)) - A00(c0393Hg));
                    }
                    A07(c0393Hg);
                    boolean zA0F = c0393Hg.A0F();
                    this.A0F = zA0F;
                    this.A09 = 0L;
                    if (zA0F) {
                        if (r2 == 1) {
                            this.A09 = A02(c0393Hg);
                        } else {
                            do {
                                otherDataLenEsc = c0393Hg.A0F();
                                this.A09 = (this.A09 << 8) + ((long) c0393Hg.A04(8));
                            } while (otherDataLenEsc);
                        }
                    }
                    if (c0393Hg.A0F()) {
                        c0393Hg.A08(8);
                        return;
                    }
                    return;
                }
                throw new C02129d();
            }
            throw new C02129d();
        }
        throw new C02129d();
    }

    private void A09(C0393Hg c0393Hg, int r10) {
        int r2 = c0393Hg.A03();
        int bitPosition = r2 & 7;
        if (bitPosition == 0) {
            int bitPosition2 = r2 >> 3;
            this.A0I.A0Y(bitPosition2);
        } else {
            int bitPosition3 = r10 * 8;
            c0393Hg.A0D(this.A0I.A00, 0, bitPosition3);
            C0394Hh c0394Hh = this.A0I;
            String[] strArr = A0L;
            String str = strArr[6];
            String str2 = strArr[4];
            int r1 = str.charAt(4);
            int bitPosition4 = str2.charAt(4);
            if (r1 != bitPosition4) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0L;
            strArr2[6] = "hISKdmFcBvkt3UkKbTRUxOfzbLN5RWYH";
            strArr2[4] = "PVNedBTwWz01jOulB5OdqyWGI6cUIeHW";
            c0394Hh.A0Y(0);
        }
        this.A0D.AEr(this.A0I, r10);
        this.A0D.AEs(this.A0B, 1, r10, 0, null);
        this.A0B += this.A0A;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0278Cg
    public final void A4O(C0394Hh c0394Hh) throws C02129d {
        while (true) {
            int r3 = c0394Hh.A04();
            if (A0L[1].charAt(8) != 'b') {
                throw new RuntimeException();
            }
            String[] strArr = A0L;
            strArr[3] = "OUH24t4ef0Bd1TNZZrzghovIx2sIzWi9";
            strArr[7] = "WHKixNlsxExZUks5bFrxsUMqOnC83dmQ";
            if (r3 > 0) {
                switch (this.A08) {
                    case 0:
                        int r4 = c0394Hh.A0E();
                        if (A0L[2].length() == 8) {
                            A0L[2] = "lkshyeX1";
                            if (r4 == 86) {
                                this.A08 = 1;
                            }
                        } else {
                            A0L[2] = "GS3bIWmA";
                            if (r4 == 86) {
                                this.A08 = 1;
                            }
                        }
                        break;
                    case 1:
                        int r2 = c0394Hh.A0E();
                        if ((r2 & 224) == 224) {
                            this.A07 = r2;
                            if (A0L[2].length() != 8) {
                                throw new RuntimeException();
                            }
                            A0L[2] = "GLemk9OP";
                            this.A08 = 2;
                        } else if (r2 != 86) {
                            this.A08 = 0;
                        }
                        break;
                    case 2:
                        int secondByte = this.A07;
                        int r1 = ((secondByte & (-225)) << 8) | c0394Hh.A0E();
                        this.A06 = r1;
                        if (r1 > this.A0I.A00.length) {
                            A05(this.A06);
                        }
                        this.A01 = 0;
                        this.A08 = 3;
                        break;
                    case 3:
                        int r5 = Math.min(c0394Hh.A04(), this.A06 - this.A01);
                        byte[] bArr = this.A0H.A00;
                        int bytesToRead = this.A01;
                        c0394Hh.A0c(bArr, bytesToRead, r5);
                        int r6 = this.A01 + r5;
                        this.A01 = r6;
                        int bytesToRead2 = this.A06;
                        if (r6 == bytesToRead2) {
                            this.A0H.A07(0);
                            A06(this.A0H);
                            this.A08 = 0;
                        }
                        break;
                }
            } else {
                return;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0278Cg
    public final void A4l(InterfaceC0260Bc interfaceC0260Bc, C0288Cu c0288Cu) {
        c0288Cu.A05();
        this.A0D = interfaceC0260Bc.AFx(c0288Cu.A03(), 1);
        this.A0E = c0288Cu.A04();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0278Cg
    public final void ADi() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0278Cg
    public final void ADj(long j, boolean z) {
        this.A0B = j;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0278Cg
    public final void AEv() {
        this.A08 = 0;
        this.A0G = false;
    }
}
