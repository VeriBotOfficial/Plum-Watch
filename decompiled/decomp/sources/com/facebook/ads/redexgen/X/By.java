package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class By {
    public static String[] A02 = {"ESBDEf5TGpIlPNlaK", "CFy8tTB", "6qe0qu0ibVEcKGfh7EvVwRhtqHBuEa1w", "V1Y5IBnxryXU9mIwJ4bJ5ToLD3C0Yk13", "4NTFTO6GqkeHPDwUARd0ySppWOd6l1dR", "CrEf7MIuMgaulYPqfRythdBqg4S56GJr", "vnXboZq45YJMaiP9ml0KXw1b9fE53h1M", "mdidS6i6KL2UNszMr3NEyBGV7VKvKKkC"};
    public int A00;
    public final C0394Hh A01 = new C0394Hh(8);

    private long A00(InterfaceC0259Bb interfaceC0259Bb) throws InterruptedException, IOException {
        interfaceC0259Bb.ADl(this.A01.A00, 0, 1);
        int r4 = this.A01.A00[0] & 255;
        if (r4 == 0) {
            return Long.MIN_VALUE;
        }
        int mask = 128;
        int length = 0;
        while (value == 0) {
            mask >>= 1;
            length++;
        }
        int value = mask ^ (-1);
        int r5 = r4 & value;
        interfaceC0259Bb.ADl(this.A01.A00, 1, length);
        for (int i = 0; i < length; i++) {
            int value2 = i + 1;
            r5 = (r5 << 8) + (this.A01.A00[value2] & 255);
        }
        int mask2 = this.A00;
        int value3 = length + 1;
        this.A00 = mask2 + value3;
        return r5;
    }

    public final boolean A01(InterfaceC0259Bb interfaceC0259Bb) throws InterruptedException, IOException {
        long jA7B = interfaceC0259Bb.A7B();
        long j = 1024;
        if (jA7B != -1 && jA7B <= 1024) {
            j = jA7B;
        }
        int r2 = (int) j;
        interfaceC0259Bb.ADl(this.A01.A00, 0, 4);
        long jA0M = this.A01.A0M();
        this.A00 = 4;
        while (jA0M != 440786851) {
            int bytesToSearch = this.A00 + 1;
            this.A00 = bytesToSearch;
            String[] strArr = A02;
            if (strArr[0].length() == strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[3] = "l1PkIDTfiQThV6hLB2tjOKdQnzuVnbjV";
            strArr2[7] = "5y1xvAdDSVehJ56urXHmNFO2pNzfP9GT";
            if (bytesToSearch == r2) {
                return false;
            }
            interfaceC0259Bb.ADl(this.A01.A00, 0, 1);
            jA0M = ((jA0M << 8) & (-256)) | ((long) (this.A01.A00[0] & 255));
        }
        long jA00 = A00(interfaceC0259Bb);
        long j2 = this.A00;
        if (jA00 == Long.MIN_VALUE || (jA7B != -1 && j2 + jA00 >= jA7B)) {
            return false;
        }
        while (true) {
            int r5 = this.A00;
            if (r5 >= j2 + jA00) {
                return ((long) r5) == j2 + jA00;
            }
            long jA01 = A00(interfaceC0259Bb);
            if (A02[2].charAt(30) == 'F') {
                throw new RuntimeException();
            }
            A02[4] = "KE3nQOOCyGcxuS2VNFQSv9Xwlad9oCTx";
            if (jA01 == Long.MIN_VALUE) {
                return false;
            }
            long jA02 = A00(interfaceC0259Bb);
            if (jA02 >= 0) {
                if (A02[5].charAt(8) != 'M') {
                    throw new RuntimeException();
                }
                A02[4] = "oAhGCMJduqwag2F3qzvWFprzvodLwUMc";
                if (jA02 <= 2147483647L) {
                    if (jA02 != 0) {
                        int r6 = (int) jA02;
                        String[] strArr3 = A02;
                        if (strArr3[0].length() != strArr3[1].length()) {
                            String[] strArr4 = A02;
                            strArr4[3] = "DpgTASio69ZqWxB525eChTWXhoKF6GpR";
                            strArr4[7] = "IdVdUYmR5RRrY4br74pFew5qFgYpPWK6";
                            interfaceC0259Bb.A3S(r6);
                            this.A00 += r6;
                        } else {
                            A02[4] = "dJss32nVjAcsiV2OBHnTjFQq6mdmK3qb";
                            interfaceC0259Bb.A3S(r6);
                            this.A00 += r6;
                        }
                    }
                }
            }
            return false;
        }
    }
}
