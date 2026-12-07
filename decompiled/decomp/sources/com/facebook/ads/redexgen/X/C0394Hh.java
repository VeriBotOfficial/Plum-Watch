package com.facebook.ads.redexgen.X;

import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0394Hh {
    public static byte[] A03;
    public static String[] A04 = {"oSbtVRwphkTFlAHrFUFfvlQVewHH9uZD", "ke9406sA8vEe4ogcratlCLLRCygX4Y6v", "LkVrMYKeL4j", "rD3J2lWEcQES1OY4rXh7UnGCqOy7njew", "qJRaOB7ViewD6", "qa5huEKLFbsop1eqm4Yriado9DIEiYjV", "GSl3McmMnOZYTOuxGBg0tC3pnH", "ySC3qX4TjccxO5mLdOZ"};
    public byte[] A00;
    public int A01;
    public int A02;

    public static String A00(int r4, int r5, int r6) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, r4, r4 + r5);
        for (int r7 = 0; r7 < bArrCopyOfRange.length; r7++) {
            byte b = bArrCopyOfRange[r7];
            String[] strArr = A04;
            if (strArr[6].length() == strArr[4].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A04;
            strArr2[5] = "EdmI6fYX5kJGCYPfpqvG1yUufp2PCRFX";
            strArr2[3] = "bDUsxAC2PGUD72vhZpZ7z8M6PcC6y0P6";
            bArrCopyOfRange[r7] = (byte) ((b - r6) - 116);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{50, 87, 95, 74, 85, 82, 77, 9, 62, 61, 47, 22, 33, 9, 92, 78, 90, 94, 78, 87, 76, 78, 9, 76, 88, 87, 93, 82, 87, 94, 74, 93, 82, 88, 87, 9, 75, 98, 93, 78, 35, 9, 41, 78, 86, 65, 76, 73, 68, 0, 53, 52, 38, 13, 24, 0, 83, 69, 81, 85, 69, 78, 67, 69, 0, 70, 73, 82, 83, 84, 0, 66, 89, 84, 69, 26, 0, -35, -8, -7, -87, -21, -14, -3, -87, -9, -8, -3, -87, 3, -18, -5, -8, -61, -87, -32, -33, -47, -72, -61};
    }

    static {
        A01();
    }

    public C0394Hh() {
    }

    public C0394Hh(int r2) {
        this.A00 = new byte[r2];
        this.A01 = r2;
    }

    public C0394Hh(byte[] bArr) {
        this.A00 = bArr;
        this.A01 = bArr.length;
    }

    public C0394Hh(byte[] bArr, int r2) {
        this.A00 = bArr;
        this.A01 = r2;
    }

    public final char A02() {
        byte[] bArr = this.A00;
        int r2 = this.A02;
        return (char) ((bArr[r2 + 1] & 255) | ((bArr[r2] & 255) << 8));
    }

    public final double A03() {
        return Double.longBitsToDouble(A0L());
    }

    public final int A04() {
        return this.A01 - this.A02;
    }

    public final int A05() {
        byte[] bArr = this.A00;
        if (bArr == null) {
            return 0;
        }
        return bArr.length;
    }

    public final int A06() {
        return this.A02;
    }

    public final int A07() {
        return this.A01;
    }

    public final int A08() {
        byte[] bArr = this.A00;
        int r0 = this.A02;
        int r1 = r0 + 1;
        this.A02 = r1;
        int r3 = (bArr[r0] & 255) << 24;
        int r2 = r1 + 1;
        this.A02 = r2;
        int r4 = r3 | ((bArr[r1] & 255) << 16);
        int r5 = r2 + 1;
        this.A02 = r5;
        int r6 = r4 | ((bArr[r2] & 255) << 8);
        this.A02 = r5 + 1;
        return (bArr[r5] & 255) | r6;
    }

    public final int A09() {
        byte[] bArr = this.A00;
        int r0 = this.A02;
        int r3 = r0 + 1;
        this.A02 = r3;
        int r2 = ((bArr[r0] & 255) << 24) >> 8;
        int r1 = r3 + 1;
        this.A02 = r1;
        int r4 = r2 | ((bArr[r3] & 255) << 8);
        this.A02 = r1 + 1;
        return (bArr[r1] & 255) | r4;
    }

    public final int A0A() {
        byte[] bArr = this.A00;
        int r0 = this.A02;
        int r1 = r0 + 1;
        this.A02 = r1;
        int r3 = bArr[r0] & 255;
        int r2 = r1 + 1;
        this.A02 = r2;
        int r4 = r3 | ((bArr[r1] & 255) << 8);
        int r5 = r2 + 1;
        this.A02 = r5;
        int r6 = r4 | ((bArr[r2] & 255) << 16);
        this.A02 = r5 + 1;
        return ((bArr[r5] & 255) << 24) | r6;
    }

    public final int A0B() {
        int r4 = A0A();
        if (r4 >= 0) {
            return r4;
        }
        throw new IllegalStateException(A00(77, 18, 21) + r4);
    }

    public final int A0C() {
        byte[] bArr = this.A00;
        int r0 = this.A02;
        int r2 = r0 + 1;
        this.A02 = r2;
        int r1 = bArr[r0] & 255;
        this.A02 = r2 + 1;
        return ((bArr[r2] & 255) << 8) | r1;
    }

    public final int A0D() {
        int b2 = A0E();
        int b1 = A0E();
        int b4 = A0E();
        int b3 = A0E();
        int b5 = (b2 << 21) | (b1 << 14);
        int b6 = b4 << 7;
        return b5 | b6 | b3;
    }

    public final int A0E() {
        byte[] bArr = this.A00;
        int r1 = this.A02;
        this.A02 = r1 + 1;
        return bArr[r1] & 255;
    }

    public final int A0F() {
        byte[] bArr = this.A00;
        int r0 = this.A02;
        int r1 = r0 + 1;
        this.A02 = r1;
        int r3 = (bArr[r0] & 255) << 8;
        int r2 = r1 + 1;
        this.A02 = r2;
        int r4 = (bArr[r1] & 255) | r3;
        int result = r2 + 2;
        this.A02 = result;
        return r4;
    }

    public final int A0G() {
        byte[] bArr = this.A00;
        int r0 = this.A02;
        int r3 = r0 + 1;
        this.A02 = r3;
        int r2 = (bArr[r0] & 255) << 16;
        int r1 = r3 + 1;
        this.A02 = r1;
        int r4 = r2 | ((bArr[r3] & 255) << 8);
        this.A02 = r1 + 1;
        return (bArr[r1] & 255) | r4;
    }

    public final int A0H() {
        int r4 = A08();
        if (r4 >= 0) {
            return r4;
        }
        throw new IllegalStateException(A00(77, 18, 21) + r4);
    }

    public final int A0I() {
        byte[] bArr = this.A00;
        int r0 = this.A02;
        int r2 = r0 + 1;
        this.A02 = r2;
        int r1 = (bArr[r0] & 255) << 8;
        this.A02 = r2 + 1;
        return (bArr[r2] & 255) | r1;
    }

    public final long A0J() {
        byte[] bArr = this.A00;
        int r0 = this.A02;
        int r1 = r0 + 1;
        this.A02 = r1;
        long j = ((long) bArr[r0]) & 255;
        int r6 = r1 + 1;
        this.A02 = r6;
        long j2 = j | ((((long) bArr[r1]) & 255) << 8);
        int r5 = r6 + 1;
        this.A02 = r5;
        long j3 = j2 | ((((long) bArr[r6]) & 255) << 16);
        int r7 = r5 + 1;
        this.A02 = r7;
        long j4 = j3 | ((((long) bArr[r5]) & 255) << 24);
        int r8 = r7 + 1;
        this.A02 = r8;
        long j5 = j4 | ((((long) bArr[r7]) & 255) << 32);
        int r9 = r8 + 1;
        this.A02 = r9;
        long j6 = j5 | ((((long) bArr[r8]) & 255) << 40);
        int r10 = r9 + 1;
        this.A02 = r10;
        long j7 = j6 | ((((long) bArr[r9]) & 255) << 48);
        this.A02 = r10 + 1;
        return ((((long) bArr[r10]) & 255) << 56) | j7;
    }

    public final long A0K() {
        byte[] bArr = this.A00;
        int r0 = this.A02;
        int r1 = r0 + 1;
        this.A02 = r1;
        long j = ((long) bArr[r0]) & 255;
        int r6 = r1 + 1;
        this.A02 = r6;
        long j2 = j | ((((long) bArr[r1]) & 255) << 8);
        int r5 = r6 + 1;
        this.A02 = r5;
        long j3 = j2 | ((((long) bArr[r6]) & 255) << 16);
        this.A02 = r5 + 1;
        return ((((long) bArr[r5]) & 255) << 24) | j3;
    }

    public final long A0L() {
        byte[] bArr = this.A00;
        int r0 = this.A02;
        int r1 = r0 + 1;
        this.A02 = r1;
        long j = (((long) bArr[r0]) & 255) << 56;
        int r6 = r1 + 1;
        this.A02 = r6;
        long j2 = j | ((((long) bArr[r1]) & 255) << 48);
        int r2 = r6 + 1;
        this.A02 = r2;
        long j3 = j2 | ((((long) bArr[r6]) & 255) << 40);
        int r7 = r2 + 1;
        this.A02 = r7;
        long j4 = j3 | ((((long) bArr[r2]) & 255) << 32);
        int r3 = r7 + 1;
        this.A02 = r3;
        long j5 = j4 | ((((long) bArr[r7]) & 255) << 24);
        int r8 = r3 + 1;
        this.A02 = r8;
        long j6 = j5 | ((((long) bArr[r3]) & 255) << 16);
        int r4 = r8 + 1;
        this.A02 = r4;
        long j7 = j6 | ((((long) bArr[r8]) & 255) << 8);
        this.A02 = r4 + 1;
        return (((long) bArr[r4]) & 255) | j7;
    }

    public final long A0M() {
        byte[] bArr = this.A00;
        int r0 = this.A02;
        int r1 = r0 + 1;
        this.A02 = r1;
        long j = (((long) bArr[r0]) & 255) << 24;
        int r6 = r1 + 1;
        this.A02 = r6;
        long j2 = j | ((((long) bArr[r1]) & 255) << 16);
        int r2 = r6 + 1;
        this.A02 = r2;
        long j3 = j2 | ((((long) bArr[r6]) & 255) << 8);
        this.A02 = r2 + 1;
        return (((long) bArr[r2]) & 255) | j3;
    }

    public final long A0N() {
        long jA0L = A0L();
        if (jA0L >= 0) {
            return jA0L;
        }
        throw new IllegalStateException(A00(77, 18, 21) + jA0L);
    }

    public final long A0O() {
        int r5 = 0;
        byte[] bArr = this.A00;
        int length = this.A02;
        long value = bArr[length];
        for (int r9 = 7; r9 >= 0; r9--) {
            int length2 = 1 << r9;
            if ((((long) length2) & value) == 0) {
                if (r9 < 6) {
                    int length3 = 1 << r9;
                    value &= (long) (length3 - 1);
                    r5 = 7 - r9;
                    break;
                }
                if (r9 != 7) {
                    break;
                }
                r5 = 1;
                break;
            }
        }
        if (r5 != 0) {
            for (int r7 = 1; r7 < r5; r7++) {
                byte[] bArr2 = this.A00;
                int r8 = this.A02;
                int i = A04[2].length();
                if (i != 11) {
                    throw new RuntimeException();
                }
                A04[2] = "bgE5KGMxqsO";
                int r4 = bArr2[r8 + r7];
                int i2 = r4 & 192;
                if (i2 == 128) {
                    int length4 = r4 & 63;
                    value = (value << 6) | ((long) length4);
                } else {
                    throw new NumberFormatException(A00(0, 42, 117) + value);
                }
            }
            int length5 = this.A02;
            this.A02 = length5 + r5;
            return value;
        }
        throw new NumberFormatException(A00(42, 35, 108) + value);
    }

    public final String A0P() {
        if (A04() == 0) {
            return null;
        }
        int r3 = this.A02;
        while (r3 < lineLimit) {
            int lineLimit = this.A00[r3];
            if (C0409Hx.A0d(lineLimit)) {
                break;
            }
            r3++;
        }
        int r5 = this.A02;
        int lineLimit2 = r3 - r5;
        if (lineLimit2 >= 3) {
            byte[] bArr = this.A00;
            if (bArr[r5] == -17) {
                int lineLimit3 = r5 + 1;
                if (bArr[lineLimit3] == -69) {
                    int lineLimit4 = r5 + 2;
                    if (bArr[lineLimit4] == -65) {
                        this.A02 = r5 + 3;
                    }
                }
            }
        }
        byte[] bArr2 = this.A00;
        int r1 = this.A02;
        int lineLimit5 = r3 - r1;
        String strA0R = C0409Hx.A0R(bArr2, r1, lineLimit5);
        this.A02 = r3;
        int r2 = this.A01;
        if (r3 == r2) {
            return strA0R;
        }
        byte[] bArr3 = this.A00;
        if (bArr3[r3] == 13) {
            int lineLimit6 = r3 + 1;
            this.A02 = lineLimit6;
            if (lineLimit6 == r2) {
                return strA0R;
            }
        }
        int r4 = this.A02;
        String line = A04[0];
        if (line.charAt(27) == 'i') {
            throw new RuntimeException();
        }
        A04[7] = "dK52fOK8jWv7xyi3a3n";
        if (bArr3[r4] == 10) {
            int r6 = r4 + 1;
            String line2 = A04[0];
            if (line2.charAt(27) != 'i') {
                String[] strArr = A04;
                strArr[5] = "CzkRNJa9FDUHAtzqy7ViO0FrfGLEXvBM";
                strArr[3] = "L6K2rBVJE7KS5cY2UbZwATPHMS3LrQAX";
                this.A02 = r6;
            } else {
                A04[0] = "fuXjTapUFN2iKU6xFo1uSk4UrCSPBhbp";
                this.A02 = r6;
            }
        }
        return strA0R;
    }

    public final String A0Q() {
        if (A04() == 0) {
            return null;
        }
        int r3 = this.A02;
        while (r3 < stringLimit) {
            int stringLimit = this.A00[r3];
            if (stringLimit == 0) {
                break;
            }
            r3++;
        }
        byte[] bArr = this.A00;
        int r1 = this.A02;
        int stringLimit2 = r3 - r1;
        String string = C0409Hx.A0R(bArr, r1, stringLimit2);
        this.A02 = r3;
        int stringLimit3 = this.A01;
        if (r3 < stringLimit3) {
            int stringLimit4 = r3 + 1;
            this.A02 = stringLimit4;
        }
        return string;
    }

    public final String A0R(int r5) {
        if (r5 == 0) {
            return A00(0, 0, 25);
        }
        int r3 = r5;
        int lastIndex = this.A02;
        int stringLength = lastIndex + r5;
        int r1 = stringLength - 1;
        int stringLength2 = this.A01;
        if (r1 < stringLength2) {
            int stringLength3 = this.A00[r1];
            if (stringLength3 == 0) {
                r3--;
            }
        }
        String strA0R = C0409Hx.A0R(this.A00, lastIndex, r3);
        String[] strArr = A04;
        String str = strArr[6];
        String str2 = strArr[4];
        int length = str.length();
        int stringLength4 = str2.length();
        if (length == stringLength4) {
            throw new RuntimeException();
        }
        String[] strArr2 = A04;
        strArr2[6] = "dyM2aynMSNvMWhKjh5bvH5o1wH";
        strArr2[4] = "u6o51QVZzHu50";
        int stringLength5 = this.A02;
        this.A02 = stringLength5 + r5;
        return strA0R;
    }

    public final String A0S(int r4) {
        return A0T(r4, Charset.forName(A00(95, 5, 23)));
    }

    public final String A0T(int r4, Charset charset) {
        String str = new String(this.A00, this.A02, r4, charset);
        this.A02 += r4;
        return str;
    }

    public final short A0U() {
        byte[] bArr = this.A00;
        int r0 = this.A02;
        int r2 = r0 + 1;
        this.A02 = r2;
        int r1 = (bArr[r0] & 255) << 8;
        this.A02 = r2 + 1;
        return (short) ((bArr[r2] & 255) | r1);
    }

    public final void A0V() {
        this.A02 = 0;
        this.A01 = 0;
    }

    public final void A0W(int r2) {
        A0b(A05() < r2 ? new byte[r2] : this.A00, r2);
    }

    public final void A0X(int r2) {
        HI.A03(r2 >= 0 && r2 <= this.A00.length);
        this.A01 = r2;
    }

    public final void A0Y(int r2) {
        HI.A03(r2 >= 0 && r2 <= this.A01);
        this.A02 = r2;
    }

    public final void A0Z(int r2) {
        A0Y(this.A02 + r2);
    }

    public final void A0a(C0393Hg c0393Hg, int r4) {
        A0c(c0393Hg.A00, 0, r4);
        c0393Hg.A07(0);
    }

    public final void A0b(byte[] bArr, int r3) {
        this.A00 = bArr;
        this.A01 = r3;
        this.A02 = 0;
    }

    public final void A0c(byte[] bArr, int r4, int r5) {
        System.arraycopy(this.A00, this.A02, bArr, r4, r5);
        this.A02 += r5;
    }
}
