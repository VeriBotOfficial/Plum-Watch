package com.facebook.ads.redexgen.X;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WR implements InterfaceC0258Ba {
    public static byte[] A04;
    public static String[] A05 = {"89ZAS4gKAvfsCOhGFLRndaPlzH5Jylu0", "WDj0w8iYShPhw5JkNLQVjMzFidij1YMB", "SZD8V9ebG6DMCxkEToUDQHseHkwYH45y", "flB69VC8Ebs69L5nDVZVAs6kLxLMfW9p", "Dc9Giep11FBAOEJK", "fiVRhSZcsaoyqUlEeIiHO4czNXpaN55t", "HHz5E2PDkz6p7na9zQig", "GASwop9kiLfFsL9tAHZWlbr16muWtU3x"};
    public static final InterfaceC0261Bd A06;
    public static final int A07;
    public boolean A00;
    public final long A01;
    public final WQ A02;
    public final C0394Hh A03;

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 70);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{-8, -13, -30};
        if (A05[3].charAt(6) != 'C') {
            throw new RuntimeException();
        }
        A05[6] = "Dcf";
    }

    static {
        A01();
        A06 = new WS();
        A07 = C0409Hx.A08(A00(0, 3, 105));
    }

    public WR() {
        this(0L);
    }

    public WR(long j) {
        this.A01 = j;
        this.A02 = new WQ();
        this.A03 = new C0394Hh(2786);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0258Ba
    public final void A8e(InterfaceC0260Bc interfaceC0260Bc) {
        this.A02.A4l(interfaceC0260Bc, new C0288Cu(0, 1));
        interfaceC0260Bc.A5T();
        interfaceC0260Bc.AEx(new X0(-9223372036854775807L));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0258Ba
    public final int AE9(InterfaceC0259Bb interfaceC0259Bb, C0263Bh c0263Bh) throws InterruptedException, IOException {
        int r1 = interfaceC0259Bb.read(this.A03.A00, 0, 2786);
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
        int r4 = 0;
        while (true) {
            interfaceC0259Bb.ADl(c0394Hh.A00, 0, 5);
            c0394Hh.A0Y(0);
            int headerPosition = c0394Hh.A0I();
            if (headerPosition != 2935) {
                r4 = 0;
                interfaceC0259Bb.AEm();
                syncBytes++;
                int headerPosition2 = syncBytes - startPosition;
                if (headerPosition2 >= 8192) {
                    return false;
                }
                interfaceC0259Bb.A3S(syncBytes);
            } else {
                r4++;
                if (r4 >= 4) {
                    return true;
                }
                int headerPosition3 = A8.A05(c0394Hh.A00);
                if (headerPosition3 == -1) {
                    return false;
                }
                interfaceC0259Bb.A3S(headerPosition3 - 5);
            }
        }
    }
}
