package com.facebook.ads.redexgen.X;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class X4 implements InterfaceC0259Bb {
    public static String[] A07 = {"WXHfHzHth2Al5uPNAeAj07mTCizYfL", "Ea4PVszhPWUkUOAzwMvLCDFSUaducjj7", "YmMP3hbiPsyrKpNosY6PcrNT297v1Qrn", "DJcyMwta", "hLB8mG9dKKyMH1LM5ESzC", "Vr0ZnTk4fnCFSbIFCLxfH748g1DMsTn2", "7kDa6eDxYJ9kj6HJXeCECzm6I99XwLPU", "QseCjdkBkHi9C8DCiNRIrV91qCtwuZnL"};
    public int A00;
    public int A01;
    public long A02;
    public final long A04;
    public final InterfaceC0366Gc A05;
    public byte[] A03 = new byte[65536];
    public final byte[] A06 = new byte[4096];

    public X4(InterfaceC0366Gc interfaceC0366Gc, long j, long j2) {
        this.A05 = interfaceC0366Gc;
        this.A02 = j;
        this.A04 = j2;
    }

    private int A00(int r2) {
        int bytesSkipped = Math.min(this.A00, r2);
        A05(bytesSkipped);
        return bytesSkipped;
    }

    private int A01(byte[] bArr, int r5, int r6) {
        int r0 = this.A00;
        if (r0 == 0) {
            return 0;
        }
        int r1 = Math.min(r0, r6);
        System.arraycopy(this.A03, 0, bArr, r5, r1);
        A05(r1);
        return r1;
    }

    private int A02(byte[] bArr, int r4, int r5, int r6, boolean z) throws InterruptedException, IOException {
        if (!Thread.interrupted()) {
            int r1 = this.A05.read(bArr, r4 + r6, r5 - r6);
            if (r1 == -1) {
                if (r6 == 0 && z) {
                    return -1;
                }
                throw new EOFException();
            }
            return r6 + r1;
        }
        throw new InterruptedException();
    }

    private void A03(int r5) {
        if (r5 != -1) {
            this.A02 += (long) r5;
        }
    }

    private void A04(int r5) {
        int r3 = this.A01 + r5;
        byte[] bArr = this.A03;
        int requiredLength = bArr.length;
        if (r3 > requiredLength) {
            int requiredLength2 = bArr.length;
            int requiredLength3 = 524288 + r3;
            int newPeekCapacity = C0409Hx.A06(requiredLength2 * 2, 65536 + r3, requiredLength3);
            this.A03 = Arrays.copyOf(this.A03, newPeekCapacity);
        }
    }

    private void A05(int r7) {
        int r5 = this.A00 - r7;
        this.A00 = r5;
        this.A01 = 0;
        byte[] bArr = this.A03;
        byte[] newPeekBuffer = this.A03;
        if (r5 < newPeekBuffer.length - 524288) {
            bArr = new byte[65536 + r5];
        }
        System.arraycopy(newPeekBuffer, r7, bArr, 0, r5);
        this.A03 = bArr;
    }

    public final boolean A06(int r7, boolean z) throws InterruptedException, IOException {
        A04(r7);
        int r4 = Math.min(this.A00 - this.A01, r7);
        while (r4 < r7) {
            r4 = A02(this.A03, this.A01, r7, r4, z);
            if (r4 == -1) {
                return false;
            }
        }
        int r1 = this.A01 + r7;
        this.A01 = r1;
        int bytesPeeked = this.A00;
        this.A00 = Math.max(bytesPeeked, r1);
        return true;
    }

    public final boolean A07(int r7, boolean z) throws InterruptedException, IOException {
        int r4 = A00(r7);
        while (r4 < r7 && r4 != -1) {
            int bytesSkipped = this.A06.length;
            r4 = A02(this.A06, -r4, Math.min(r7, bytesSkipped + r4), r4, z);
        }
        A03(r4);
        return r4 != -1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0259Bb
    public final void A3S(int r2) throws InterruptedException, IOException {
        A06(r2, false);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0259Bb
    public final long A7B() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0259Bb
    public final long A7V() {
        return this.A02 + ((long) this.A01);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0259Bb
    public final long A7a() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0259Bb
    public final void ADl(byte[] bArr, int r3, int r4) throws InterruptedException, IOException {
        ADm(bArr, r3, r4, false);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0259Bb
    public final boolean ADm(byte[] bArr, int r4, int r5, boolean z) throws InterruptedException, IOException {
        if (!A06(r5, z)) {
            return false;
        }
        System.arraycopy(this.A03, this.A01 - r5, bArr, r4, r5);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0051 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0056 A[RETURN, SYNTHETIC] */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0259Bb
    public final boolean AEE(byte[] bArr, int r11, int r12, boolean z) throws InterruptedException, IOException {
        int r7 = A01(bArr, r11, r12);
        while (true) {
            String[] strArr = A07;
            String str = strArr[5];
            String str2 = strArr[7];
            int r1 = str.charAt(6);
            int bytesRead = str2.charAt(6);
            if (r1 != bytesRead) {
                throw new RuntimeException();
            }
            String[] strArr2 = A07;
            strArr2[5] = "Jrnjt2kK808bOfAL2dwi4gGQEivMT1gd";
            strArr2[7] = "BeMd7gkFpNMGNNjn1C0ltMDP7X04qF1j";
            if (r7 < r12 && r7 != -1) {
                r7 = A02(bArr, r11, r12, r7, z);
            } else {
                A03(r7);
                if (A07[3].length() == 12) {
                    if (r7 != -1) {
                        return true;
                    }
                    return false;
                }
                A07[6] = "kVyK5NlwbVR8i9TPL7EEmQ28yX1F3goU";
                if (r7 != -1) {
                    return true;
                }
                return false;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0259Bb
    public final void AEm() {
        this.A01 = 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0259Bb
    public final int AFb(int r7) throws InterruptedException, IOException {
        int bytesSkipped = A00(r7);
        if (bytesSkipped == 0) {
            byte[] bArr = this.A06;
            bytesSkipped = A02(bArr, 0, Math.min(r7, bArr.length), 0, true);
        }
        A03(bytesSkipped);
        return bytesSkipped;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0259Bb
    public final void AFe(int r2) throws InterruptedException, IOException {
        A07(r2, false);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0259Bb
    public final int read(byte[] bArr, int r8, int r9) throws InterruptedException, IOException {
        int bytesRead = A01(bArr, r8, r9);
        if (bytesRead == 0) {
            bytesRead = A02(bArr, r8, r9, 0, true);
        }
        A03(bytesRead);
        return bytesRead;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0259Bb
    public final void readFully(byte[] bArr, int r3, int r4) throws InterruptedException, IOException {
        AEE(bArr, r3, r4, false);
    }
}
