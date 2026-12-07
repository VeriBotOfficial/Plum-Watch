package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class Hi {
    public static String[] A04 = {"BtHKr", "GAfuq", "1TcIbYyYGpE6Ekv4glvvfZz9bC", "q9fmd3d0ImW5Daxca", "ooOXUvpeMSptobOLnq6qd7gNdq", "VwsWXVZM3brBJlmy9", "pSziVAe", "zUHU2CyO73eexnRwL2LOOWJW4Jr0bcWv"};
    public int A00;
    public int A01;
    public int A02;
    public byte[] A03;

    public Hi(byte[] bArr, int r2, int r3) {
        A08(bArr, r2, r3);
    }

    private int A00() {
        int r2 = 0;
        while (!A0A()) {
            r2++;
        }
        int r1 = (1 << r2) - 1;
        int leadingZeros = r2 > 0 ? A05(r2) : 0;
        return r1 + leadingZeros;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002c  */
    private void A01() {
        boolean z;
        int r4 = this.A02;
        if (r4 >= 0) {
            int r3 = this.A01;
            if (A04[1].length() == 29) {
                throw new RuntimeException();
            }
            String[] strArr = A04;
            strArr[6] = "f06qvbC";
            strArr[0] = "HuIz9";
            if (r4 < r3 || (r4 == r3 && this.A00 == 0)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        HI.A04(z);
    }

    private boolean A02(int r6) {
        if (2 <= r6 && r6 < this.A01) {
            byte[] bArr = this.A03;
            byte b = bArr[r6];
            String[] strArr = A04;
            if (strArr[6].length() != strArr[0].length()) {
                String[] strArr2 = A04;
                strArr2[5] = "Jod3dkhqFQ8qWj2s5";
                strArr2[3] = "0zxF2BZpdiUX5xaGz";
                if (b == 3 && bArr[r6 - 2] == 0) {
                    byte b2 = bArr[r6 - 1];
                    String[] strArr3 = A04;
                    if (strArr3[6].length() != strArr3[0].length()) {
                        String[] strArr4 = A04;
                        strArr4[6] = "lQKXp2Z";
                        strArr4[0] = "Kosug";
                        if (b2 == 0) {
                            return true;
                        }
                    }
                }
            }
            throw new RuntimeException();
        }
        return false;
    }

    public final int A03() {
        int r2 = A00();
        int codeNum = r2 % 2;
        int r1 = codeNum == 0 ? -1 : 1;
        int codeNum2 = r2 + 1;
        return r1 * (codeNum2 / 2);
    }

    public final int A04() {
        return A00();
    }

    public final int A05(int r10) {
        int r5;
        int r8 = 0;
        int returnValue = this.A00;
        this.A00 = returnValue + r10;
        while (true) {
            r5 = this.A00;
            int r7 = 2;
            if (r5 <= 8) {
                break;
            }
            int r2 = r5 - 8;
            this.A00 = r2;
            byte[] bArr = this.A03;
            int r1 = this.A02;
            int returnValue2 = bArr[r1];
            r8 |= (returnValue2 & 255) << r2;
            int returnValue3 = r1 + 1;
            if (!A02(returnValue3)) {
                r7 = 1;
            }
            this.A02 = r1 + r7;
        }
        byte[] bArr2 = this.A03;
        int r3 = this.A02;
        int returnValue4 = bArr2[r3];
        int r6 = returnValue4 & 255;
        String[] strArr = A04;
        String str = strArr[5];
        String str2 = strArr[3];
        int length = str.length();
        int returnValue5 = str2.length();
        if (length != returnValue5) {
            throw new RuntimeException();
        }
        A04[7] = "CI85ryy9UuGcWp4q0bXmx78DrLL4QG6i";
        int returnValue6 = 8 - r5;
        int r9 = r8 | (r6 >> returnValue6);
        int returnValue7 = (-1) >>> (32 - r10);
        int r11 = r9 & returnValue7;
        if (r5 == 8) {
            this.A00 = 0;
            int returnValue8 = r3 + 1;
            this.A02 = r3 + (A02(returnValue8) ? 2 : 1);
        }
        A01();
        return r11;
    }

    public final void A06() {
        int r1 = this.A00 + 1;
        this.A00 = r1;
        if (r1 == 8) {
            this.A00 = 0;
            int r2 = this.A02;
            this.A02 = r2 + (A02(r2 + 1) ? 2 : 1);
        }
        A01();
    }

    public final void A07(int r7) {
        int r3 = this.A02;
        int oldByteOffset = r7 / 8;
        int numBytes = this.A02 + oldByteOffset;
        this.A02 = numBytes;
        int r4 = this.A00 + (r7 - (oldByteOffset * 8));
        this.A00 = r4;
        if (r4 > 7) {
            int r5 = numBytes + 1;
            String[] strArr = A04;
            if (strArr[2].length() != strArr[4].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A04;
            strArr2[2] = "WKnUhbHg5PXpVOXLjQbslPOixC";
            strArr2[4] = "5elOCNAU3UTje1WUqtoqjArHkZ";
            this.A02 = r5;
            this.A00 = r4 - 8;
        }
        int numBytes2 = r3 + 1;
        while (numBytes2 <= this.A02) {
            if (A02(numBytes2)) {
                this.A02++;
                numBytes2 += 2;
            }
            numBytes2++;
        }
        A01();
    }

    public final void A08(byte[] bArr, int r3, int r4) {
        this.A03 = bArr;
        this.A02 = r3;
        this.A01 = r4;
        this.A00 = 0;
        A01();
    }

    public final boolean A09() {
        int r6 = this.A02;
        int r5 = this.A00;
        int r4 = 0;
        while (initialBitOffset < initialByteOffset && !A0A()) {
            r4++;
        }
        int r3 = this.A02;
        int initialByteOffset = this.A01;
        int initialByteOffset2 = r3 == initialByteOffset ? 1 : 0;
        this.A02 = r6;
        this.A00 = r5;
        if (initialByteOffset2 != 0) {
            return false;
        }
        int initialByteOffset3 = r4 * 2;
        return A0B(initialByteOffset3 + 1);
    }

    public final boolean A0A() {
        boolean returnValue = (this.A03[this.A02] & (128 >> this.A00)) != 0;
        A06();
        return returnValue;
    }

    public final boolean A0B(int r6) {
        int numBytes = this.A02;
        int oldByteOffset = r6 / 8;
        int i = this.A02 + oldByteOffset;
        int newBitOffset = (this.A00 + r6) - (oldByteOffset * 8);
        if (newBitOffset > 7) {
            i++;
            newBitOffset -= 8;
        }
        int newByteOffset = numBytes + 1;
        while (newByteOffset <= i && i < this.A01) {
            if (A02(newByteOffset)) {
                i++;
                newByteOffset += 2;
            }
            newByteOffset++;
        }
        int oldByteOffset2 = this.A01;
        if (i >= oldByteOffset2) {
            return i == oldByteOffset2 && newBitOffset == 0;
        }
        return true;
    }
}
