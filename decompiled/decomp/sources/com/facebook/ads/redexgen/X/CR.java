package com.facebook.ads.redexgen.X;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class CR {
    public static String[] A05 = {"lKy0YI5EGjXv2", "kqfQDU0iwDhqaMHC0BsTfGE6FjC2jeup", "jv6iVn6YCI", "Kbod1kIlqRm2x7YGttwPvO3kKDdBerP9", "AKxPCvcOfBY8Sui08oZDK8EPANpoB5ev", "JY0GDhLNZiQYBqJ9WzpbNW6VWiMf19In", "nhad57ygvI1TjLq62wNjXmGRomNY9pWS", "x2lvOIXYuZTotm1szSwJqESRclSL2a8b"};
    public int A01;
    public boolean A02;
    public final CS A03 = new CS();
    public final C0394Hh A04 = new C0394Hh(new byte[65025], 0);
    public int A00 = -1;

    private int A00(int r7) {
        int segmentLength;
        this.A01 = 0;
        int r5 = 0;
        do {
            int r4 = this.A01 + r7;
            CS cs = this.A03;
            if (A05[0].length() == 13) {
                A05[5] = "SgZ2PRj4NlkJ3BHKSnaMRED72QUEdulA";
                int size = cs.A02;
                if (r4 >= size) {
                    break;
                }
                int[] r2 = this.A03.A09;
                int r1 = this.A01;
                int size2 = r1 + 1;
                this.A01 = size2;
                segmentLength = r2[r1 + r7];
                r5 += segmentLength;
            } else {
                throw new RuntimeException();
            }
        } while (segmentLength == 255);
        return r5;
    }

    public final CS A01() {
        return this.A03;
    }

    public final C0394Hh A02() {
        return this.A04;
    }

    public final void A03() {
        this.A03.A02();
        this.A04.A0V();
        this.A00 = -1;
        this.A02 = false;
    }

    public final void A04() {
        if (this.A04.A00.length == 65025) {
            return;
        }
        C0394Hh c0394Hh = this.A04;
        byte[] bArr = c0394Hh.A00;
        C0394Hh c0394Hh2 = this.A04;
        if (A05[2].length() == 26) {
            throw new RuntimeException();
        }
        A05[0] = "HnsfJzdopseCo";
        c0394Hh.A00 = Arrays.copyOf(bArr, Math.max(65025, c0394Hh2.A07()));
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0097 A[PHI: r3
  0x0097: PHI (r3v5 'segmentIndex' int) = (r3v1 'segmentIndex' int), (r3v6 'segmentIndex' int) binds: [B:46:0x0108, B:30:0x0095] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:56:0x0111 A[SYNTHETIC] */
    public final boolean A05(InterfaceC0259Bb interfaceC0259Bb) throws InterruptedException, IOException {
        int segmentIndex;
        boolean z;
        C0394Hh c0394Hh;
        byte[] bArr;
        int r7;
        HI.A04(interfaceC0259Bb != null);
        if (this.A02) {
            this.A02 = false;
            this.A04.A0V();
        }
        while (!this.A02) {
            if (this.A00 < 0) {
                if (!this.A03.A03(interfaceC0259Bb, true)) {
                    return false;
                }
                int r8 = 0;
                int r6 = this.A03.A01;
                int bytesToSkip = this.A03.A04;
                int bytesToSkip2 = bytesToSkip & 1;
                if (A05[0].length() != 13) {
                    throw new RuntimeException();
                }
                A05[3] = "DGX3mlcDy37xJAmSOrUIcVUM6emcoPwG";
                if (bytesToSkip2 == 1 && this.A04.A07() == 0) {
                    r6 += A00(0);
                    int bytesToSkip3 = this.A01;
                    if (A05[5].charAt(15) != '3') {
                        A05[3] = "AFkKoUuE7mshfLpTVlvrzPrYfrcgxZ46";
                        r8 = 0 + bytesToSkip3;
                    } else {
                        r8 = 0 + bytesToSkip3;
                    }
                }
                interfaceC0259Bb.AFe(r6);
                this.A00 = r8;
            }
            int r9 = A00(this.A00);
            int r3 = this.A00;
            int r10 = this.A01;
            if (A05[3].charAt(7) != 'W') {
                A05[0] = "rNz5xQDnDJbSd";
                segmentIndex = r3 + r10;
                if (r9 > 0) {
                    if (this.A04.A05() < this.A04.A07() + r9) {
                        c0394Hh = this.A04;
                        bArr = c0394Hh.A00;
                        r7 = this.A04.A07() + r9;
                        if (A05[5].charAt(15) != '3') {
                            throw new RuntimeException();
                        }
                        A05[2] = "JzmWwV1YqYi";
                        c0394Hh.A00 = Arrays.copyOf(bArr, r7);
                    }
                    interfaceC0259Bb.readFully(this.A04.A00, this.A04.A07(), r9);
                    C0394Hh c0394Hh2 = this.A04;
                    c0394Hh2.A0X(c0394Hh2.A07() + r9);
                    if (this.A03.A09[segmentIndex - 1] != 255) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.A02 = z;
                }
            } else {
                A05[4] = "eWsMjGJOzbCV7BMGMZrvqQ3qOIA8iUo3";
                segmentIndex = r3 + r10;
                if (r9 > 0) {
                    if (this.A04.A05() < this.A04.A07() + r9) {
                        c0394Hh = this.A04;
                        bArr = c0394Hh.A00;
                        r7 = this.A04.A07() + r9;
                        if (A05[5].charAt(15) != '3') {
                            throw new RuntimeException();
                        }
                        A05[2] = "JzmWwV1YqYi";
                        c0394Hh.A00 = Arrays.copyOf(bArr, r7);
                    }
                    interfaceC0259Bb.readFully(this.A04.A00, this.A04.A07(), r9);
                    C0394Hh c0394Hh3 = this.A04;
                    c0394Hh3.A0X(c0394Hh3.A07() + r9);
                    if (this.A03.A09[segmentIndex - 1] != 255) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.A02 = z;
                }
            }
            if (segmentIndex == this.A03.A02) {
                segmentIndex = -1;
            }
            this.A00 = segmentIndex;
        }
        return true;
    }
}
