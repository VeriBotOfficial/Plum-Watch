package com.facebook.ads.redexgen.X;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WO implements InterfaceC0258Ba {
    public static byte[] A04;
    public static String[] A05 = {"zdP8mq1V4qx9ZCdsfAD4NG7cLFVpQAAe", "koAkuIv", "fyRTvmHGGGsRl9BV6D3JToZwd0QymLEV", "Ol6FmQC", "pWzJ4KWOtVeOprDRKRooJjLfCIz1i7Yl", "FaGWZpOEFJ3DEiDU22ljd64Ld5pUV9HD", "txEKQBUTk3v9kOkzxdvVTnLo1IME9gDG", "VQ1knBpCfCAoSCLl3kVfN2N5wBdN5LBp"};
    public static final InterfaceC0261Bd A06;
    public static final int A07;
    public boolean A00;
    public final long A01;
    public final WN A02;
    public final C0394Hh A03;

    public static String A00(int r4, int r5, int r6) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, r4, r4 + r5);
        int r7 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A05;
            if (strArr[2].charAt(21) == strArr[4].charAt(21)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A05;
            strArr2[6] = "6nR4pRT1Z5KTQHbqvhpghrBhlvQkSoKV";
            strArr2[5] = "SkXTa4uQceGhkSQtr6wVij7rDC15CMq5";
            if (r7 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[r7] = (byte) ((bArrCopyOfRange[r7] ^ r6) ^ 67);
            r7++;
        }
    }

    public static void A01() {
        A04 = new byte[]{66, 79, 56};
    }

    static {
        A01();
        A06 = new WP();
        A07 = C0409Hx.A08(A00(0, 3, 72));
    }

    public WO() {
        this(0L);
    }

    public WO(long j) {
        this.A01 = j;
        this.A02 = new WN(true);
        this.A03 = new C0394Hh(200);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0258Ba
    public final void A8e(InterfaceC0260Bc interfaceC0260Bc) {
        this.A02.A4l(interfaceC0260Bc, new C0288Cu(0, 1));
        interfaceC0260Bc.A5T();
        interfaceC0260Bc.AEx(new X0(-9223372036854775807L));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0258Ba
    public final int AE9(InterfaceC0259Bb interfaceC0259Bb, C0263Bh c0263Bh) throws InterruptedException, IOException {
        int r1 = interfaceC0259Bb.read(this.A03.A00, 0, 200);
        if (r1 == -1) {
            return -1;
        }
        this.A03.A0Y(0);
        this.A03.A0X(r1);
        if (!this.A00) {
            this.A02.ADj(this.A01, true);
            this.A00 = true;
        }
        this.A02.A4O(this.A03);
        return 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0258Ba
    public final void AEw(long j, long j2) {
        this.A00 = false;
        this.A02.AEv();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0258Ba
    public final boolean AFg(InterfaceC0259Bb interfaceC0259Bb) throws InterruptedException, IOException {
        C0394Hh c0394Hh = new C0394Hh(10);
        C0393Hg c0393Hg = new C0393Hg(c0394Hh.A00);
        int startPosition = 0;
        while (true) {
            interfaceC0259Bb.ADl(c0394Hh.A00, 0, 10);
            c0394Hh.A0Y(0);
            if (c0394Hh.A0G() != A07) {
                break;
            }
            c0394Hh.A0Z(3);
            int r1 = c0394Hh.A0D();
            startPosition += r1 + 10;
            interfaceC0259Bb.A3S(r1);
        }
        interfaceC0259Bb.AEm();
        interfaceC0259Bb.A3S(startPosition);
        int syncBytes = startPosition;
        int validFramesCount = 0;
        int r2 = 0;
        while (true) {
            interfaceC0259Bb.ADl(c0394Hh.A00, 0, 2);
            c0394Hh.A0Y(0);
            int headerPosition = 65526 & c0394Hh.A0I();
            if (headerPosition != 65520) {
                r2 = 0;
                validFramesCount = 0;
                interfaceC0259Bb.AEm();
                syncBytes++;
                int headerPosition2 = syncBytes - startPosition;
                if (headerPosition2 >= 8192) {
                    return false;
                }
                interfaceC0259Bb.A3S(syncBytes);
            } else {
                r2++;
                if (r2 >= 4 && validFramesCount > 188) {
                    return true;
                }
                interfaceC0259Bb.ADl(c0394Hh.A00, 0, 4);
                c0393Hg.A07(14);
                int headerPosition3 = c0393Hg.A04(13);
                if (headerPosition3 <= 6) {
                    return false;
                }
                interfaceC0259Bb.A3S(headerPosition3 - 6);
                validFramesCount += headerPosition3;
            }
        }
    }
}
