package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0778Wy implements InterfaceC0258Ba {
    public static byte[] A07;
    public static String[] A08 = {"ovn62aUcwqSIvWTqoELg4J4D8wHkUDmq", "Ycr5XQrqBi4bqXq", "xp8qJzBZ1bRZYruPJEcRAHgYPTR5RYjX", "i3q4o3QoTWkNmhcyfYOgrV6edePVNuRX", "3foLzBlJQPuSe9je9cnopJfCpNuQ", "jIofLs5qujimwrYxWQlB52zkZNTbvGhY", "Oin2hfMzoDcJa9P29jyigMxfd8hffyV", "DiUz7SyfwAQ"};
    public static final InterfaceC0261Bd A09;
    public static final int A0A;
    public static final byte[] A0B;
    public static final byte[] A0C;
    public static final int[] A0D;
    public static final int[] A0E;
    public int A00;
    public int A01;
    public long A02;
    public InterfaceC0267Bm A03;
    public boolean A04;
    public boolean A05;
    public final byte[] A06 = new byte[1];

    public static String A03(int r4, int r5, int r6) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, r4, r4 + r5);
        for (int r7 = 0; r7 < bArrCopyOfRange.length; r7++) {
            byte b = (byte) ((bArrCopyOfRange[r7] - r6) - 104);
            String[] strArr = A08;
            if (strArr[4].length() == strArr[1].length()) {
                throw new RuntimeException();
            }
            A08[7] = "o17bMTHd2bo";
            bArrCopyOfRange[r7] = b;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        byte[] bArr = {-89, -19, -7, -24, -12, -20, -89, -5, 0, -9, -20, -89, -65, -67, -35, -23, -18, -90, -17, -19, 13, 25, 30, -7, 35, 14, -42, 14, 58, 64, 55, 47, -21, 57, 58, 63, -21, 49, 52, 57, 47, -21, 12, 24, 29, -21, 51, 48, 44, 47, 48, 61, -7, 37, 72, 72, 65, 67, 61, 72, -4, 29, 41, 46, -4, 36, 73, 81, 60, 71, 68, 63, -5, 75, 60, 63, 63, 68, 73, 66, -5, 61, 68, 79, 78, -5, 65, 74, 77, -5, 65, 77, 60, 72, 64, -5, 67, 64, 60, 63, 64, 77, -5, -53, -65, -34, -55, 67, 87, 70, 75, 81, 17, 21, 73, 82, 82, -3, 17, 0, 5, 11, -53, -3, 9, 14, -55, 19, -2};
        if (A08[6].length() != 31) {
            throw new RuntimeException();
        }
        String[] strArr = A08;
        strArr[0] = "iWdi7SFZoODeZbEJMl3L6ntPbKeDMNvO";
        strArr[2] = "0wFRuzGYIju4XbKNAoPYNxHAh615x32s";
        A07 = bArr;
    }

    static {
        A05();
        A09 = new C0779Wz();
        A0D = new int[]{13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
        int[] r3 = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        A0E = r3;
        A0B = C0409Hx.A0i(A03(12, 6, 52));
        A0C = C0409Hx.A0i(A03(18, 9, 100));
        A0A = r3[8];
    }

    private int A00(int r6) throws C02129d {
        String strA03;
        if (!A07(r6)) {
            StringBuilder sbAppend = new StringBuilder().append(A03(53, 12, 116));
            if (!this.A05) {
                strA03 = A03(103, 2, 21);
            } else if (A08[6].length() == 31) {
                A08[7] = "wEjTIiVmShi";
                strA03 = A03(105, 2, 31);
            }
            throw new C02129d(sbAppend.append(strA03).append(A03(0, 12, 31)).append(r6).toString());
        }
        if (this.A05) {
            return A0E[r6];
        }
        int[] r3 = A0D;
        if (A08[6].length() == 31) {
            String[] strArr = A08;
            strArr[4] = "W5GqdpRCUv4UTAd2FZcqfYNQbOUH";
            strArr[1] = "vSYrWd8JkI4l23w";
            return r3[r6];
        }
        throw new RuntimeException();
    }

    private int A01(InterfaceC0259Bb interfaceC0259Bb) throws InterruptedException, IOException {
        interfaceC0259Bb.AEm();
        interfaceC0259Bb.ADl(this.A06, 0, 1);
        byte b = this.A06[0];
        if ((b & 131) <= 0) {
            return A00((b >> 3) & 15);
        }
        throw new C02129d(A03(65, 38, 115) + ((int) b));
    }

    private int A02(InterfaceC0259Bb interfaceC0259Bb) throws InterruptedException, IOException {
        if (this.A00 == 0) {
            try {
                int r0 = A01(interfaceC0259Bb);
                this.A01 = r0;
                this.A00 = r0;
            } catch (EOFException unused) {
                return -1;
            }
        }
        int r1 = this.A03.AEq(interfaceC0259Bb, this.A00, true);
        if (r1 == -1) {
            return -1;
        }
        int bytesAppended = this.A00 - r1;
        this.A00 = bytesAppended;
        if (bytesAppended > 0) {
            return 0;
        }
        this.A03.AEs(this.A02, 1, this.A01, 0, null);
        this.A02 += 20000;
        return 0;
    }

    private void A04() {
        if (!this.A04) {
            this.A04 = true;
            boolean z = this.A05;
            this.A03.A5j(Format.A06(null, z ? A03(117, 12, 52) : A03(107, 10, 122), null, -1, A0A, 1, z ? 16000 : 8000, -1, null, null, 0, null));
        }
    }

    private boolean A06(int r2) {
        return !this.A05 && (r2 < 12 || r2 > 14);
    }

    private boolean A07(int r2) {
        return r2 >= 0 && r2 <= 15 && (A08(r2) || A06(r2));
    }

    private boolean A08(int r5) {
        if (this.A05) {
            if (r5 >= 10) {
                if (A08[6].length() != 31) {
                    throw new RuntimeException();
                }
                A08[5] = "qMGeUOCLNxoOBJxwE1u31s5i7NTepy4l";
                if (r5 > 13) {
                }
            }
            return true;
        }
        return false;
    }

    private boolean A09(InterfaceC0259Bb interfaceC0259Bb) throws InterruptedException, IOException {
        byte[] bArr = A0B;
        if (A0A(interfaceC0259Bb, bArr)) {
            this.A05 = false;
            interfaceC0259Bb.AFe(bArr.length);
            return true;
        }
        byte[] bArr2 = A0C;
        if (!A0A(interfaceC0259Bb, bArr2)) {
            return false;
        }
        this.A05 = true;
        interfaceC0259Bb.AFe(bArr2.length);
        return true;
    }

    private boolean A0A(InterfaceC0259Bb interfaceC0259Bb, byte[] bArr) throws InterruptedException, IOException {
        interfaceC0259Bb.AEm();
        byte[] bArr2 = new byte[bArr.length];
        interfaceC0259Bb.ADl(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0258Ba
    public final void A8e(InterfaceC0260Bc interfaceC0260Bc) {
        interfaceC0260Bc.AEx(new X0(-9223372036854775807L));
        this.A03 = interfaceC0260Bc.AFx(0, 1);
        interfaceC0260Bc.A5T();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0258Ba
    public final int AE9(InterfaceC0259Bb interfaceC0259Bb, C0263Bh c0263Bh) throws InterruptedException, IOException {
        if (interfaceC0259Bb.A7a() != 0 || A09(interfaceC0259Bb)) {
            A04();
            return A02(interfaceC0259Bb);
        }
        throw new C02129d(A03(27, 26, 99));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0258Ba
    public final void AEw(long j, long j2) {
        this.A02 = 0L;
        this.A01 = 0;
        this.A00 = 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0258Ba
    public final boolean AFg(InterfaceC0259Bb interfaceC0259Bb) throws InterruptedException, IOException {
        return A09(interfaceC0259Bb);
    }
}
