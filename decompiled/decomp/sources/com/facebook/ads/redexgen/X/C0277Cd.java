package com.facebook.ads.redexgen.X;

import android.util.Log;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Cd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0277Cd {
    public static byte[] A00;
    public static String[] A01 = {"7VlHbmI4sHauhoCWaFlUZM9mZRV70mzp", "LqGkn09UNvdqUAgssIpSCyoRJ1iI6QKK", "ZmFU8Mfu7g0bs6JKYNiQ5l9NQyV6", "IM1BduvbFOrOx4pkelis2wS2axXVXfJJ", "7P5Q", "68Q2Pgf", "FTYWHoYlDOl1N68V4e618z2hAoSaWMYg", "QxGNaBvq4MkZwy6AnQRq9NbnhINTK41p"};

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C0276Cc A04(C0394Hh c0394Hh) throws C02129d {
        A0A(1, c0394Hh, false);
        long jA0K = c0394Hh.A0K();
        int r9 = c0394Hh.A0E();
        long jA0K2 = c0394Hh.A0K();
        int r12 = c0394Hh.A0A();
        int r13 = c0394Hh.A0A();
        int r14 = c0394Hh.A0A();
        int r4 = c0394Hh.A0E();
        return new C0276Cc(jA0K, r9, jA0K2, r12, r13, r14, (int) Math.pow(2.0d, r4 & 15), (int) Math.pow(2.0d, (r4 & 240) >> 4), (c0394Hh.A0E() & 1) > 0, Arrays.copyOf(c0394Hh.A00, c0394Hh.A07()));
    }

    public static String A05(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 2);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A00 = new byte[]{116, 77, 80, 64, 75, 81, 119, 86, 75, 78, 28, 1, 9, 28, 26, 13, 28, 29, 89, 26, 17, 24, 11, 24, 26, 13, 28, 11, 10, 89, 94, 15, 22, 11, 27, 16, 10, 94, 87, 74, 66, 87, 81, 70, 87, 86, 18, 81, 93, 86, 87, 18, 80, 93, 93, 89, 18, 70, 93, 18, 65, 70, 83, 64, 70, 18, 69, 91, 70, 90, 18, 105, 2, 74, 7, 4, 30, 18, 2, 74, 6, 1, 30, 18, 2, 74, 6, 0, 111, 18, 83, 70, 18, 78, 83, 91, 78, 72, 95, 78, 79, 11, 67, 78, 74, 79, 78, 89, 11, 95, 82, 91, 78, 11, 70, 76, 79, 79, 82, 0, 84, 89, 80, 69, 0, 71, 82, 69, 65, 84, 69, 82, 0, 84, 72, 65, 78, 0, 17, 0, 78, 79, 84, 0, 68, 69, 67, 79, 68, 65, 66, 76, 69, 26, 0, 49, 37, 54, 58, 62, 57, 48, 119, 53, 62, 35, 119, 54, 49, 35, 50, 37, 119, 58, 56, 51, 50, 36, 119, 57, 56, 35, 119, 36, 50, 35, 119, 54, 36, 119, 50, 47, 39, 50, 52, 35, 50, 51, 48, 36, 55, 59, 63, 56, 49, 118, 52, 63, 34, 118, 51, 46, 38, 51, 53, 34, 51, 50, 118, 34, 57, 118, 52, 51, 118, 37, 51, 34, 16, 19, 19, 23, 9, 12, 92, 8, 5, 12, 25, 92, 27, 14, 25, 29, 8, 25, 14, 92, 8, 20, 29, 18, 92, 78, 92, 18, 19, 8, 92, 24, 25, 31, 19, 24, 29, 30, 16, 25, 70, 92, 104, 100, 117, 117, 108, 107, 98, 37, 113, 124, 117, 96, 37, 106, 113, 109, 96, 119, 37, 113, 109, 100, 107, 37, 53, 37, 107, 106, 113, 37, 118, 112, 117, 117, 106, 119, 113, 96, 97, 63, 37, 93, 65, 76, 78, 72, 69, 66, 65, 73, 72, 95, 13, 66, 75, 13, 89, 68, 64, 72, 13, 73, 66, 64, 76, 68, 67, 13, 89, 95, 76, 67, 94, 75, 66, 95, 64, 94, 13, 67, 66, 89, 13, 87, 72, 95, 66, 72, 73, 13, 66, 88, 89, 114, 101, 115, 105, 100, 117, 101, 84, 121, 112, 101, 32, 103, 114, 101, 97, 116, 101, 114, 32, 116, 104, 97, 110, 32, 50, 32, 105, 115, 32, 110, 111, 116, 32, 100, 101, 99, 111, 100, 97, 98, 108, 101, 107, 112, 63, 109, 122, 108, 122, 109, 105, 122, 123, 63, 125, 118, 107, 108, 63, 114, 106, 108, 107, 63, 125, 122, 63, 101, 122, 109, 112, 63, 126, 121, 107, 122, 109, 63, 114, 126, 111, 111, 118, 113, 120, 63, 124, 112, 106, 111, 115, 118, 113, 120, 63, 108, 107, 122, 111, 108, 82, 73, 73, 6, 85, 78, 73, 84, 82, 6, 78, 67, 71, 66, 67, 84, 28, 6};
        if (A01[2].length() != 28) {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[6] = "mgdhOJqoKNbrHZTmAlzuBC741swozh2A";
        strArr[0] = "We2DdWBOrlseFOiGq0myNglhwb5nF2sN";
    }

    static {
        A06();
    }

    public static int A00(int r1) {
        int val = 0;
        while (r1 > 0) {
            val++;
            r1 >>>= 1;
        }
        return val;
    }

    public static long A01(long j, long j2) {
        return (long) Math.floor(Math.pow(j, 1.0d / j2));
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f2  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00bf, code lost:
    
        if (r12 <= 2) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c1, code lost:
    
        if (r12 == 1) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c3, code lost:
    
        if (r12 != r0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c5, code lost:
    
        r14.A03(32);
        r14.A03(32);
        r4 = r14.A02(4) + 1;
        r14.A03(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00d5, code lost:
    
        if (r12 != 1) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d7, code lost:
    
        if (r9 == 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d9, code lost:
    
        r0 = A01(r10, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00df, code lost:
    
        r0 = (int) (((long) r4) * r0);
        r14.A03(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ea, code lost:
    
        return new com.facebook.ads.redexgen.X.CZ(r9, r10, r11, r12, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00eb, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ee, code lost:
    
        r0 = ((long) r10) * ((long) r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00f3, code lost:
    
        if (r12 <= 2) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0116, code lost:
    
        throw new com.facebook.ads.redexgen.X.C02129d(A05(228, 42, 126) + r12);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.facebook.ads.redexgen.X.CZ A02(com.facebook.ads.redexgen.X.CX r14) throws com.facebook.ads.redexgen.X.C02129d {
        /*
            Method dump skipped, instruction units count: 316
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C0277Cd.A02(com.facebook.ads.redexgen.X.CX):com.facebook.ads.redexgen.X.CZ");
    }

    public static C0275Ca A03(C0394Hh c0394Hh) throws C02129d {
        A0A(3, c0394Hh, false);
        int length = (int) c0394Hh.A0K();
        String strA0S = c0394Hh.A0S(length);
        int length2 = strA0S.length();
        int r1 = 7 + 4 + length2;
        long jA0K = c0394Hh.A0K();
        int length3 = (int) jA0K;
        String[] strArr = new String[length3];
        int r2 = r1 + 4;
        int r8 = 0;
        while (true) {
            long j = r8;
            if (A01[3].charAt(18) != 'i') {
                throw new RuntimeException();
            }
            A01[5] = "ziwCMa4";
            if (j < jA0K) {
                int length4 = (int) c0394Hh.A0K();
                strArr[r8] = c0394Hh.A0S(length4);
                int length5 = strArr[r8].length();
                r2 = r2 + 4 + length5;
                r8++;
            } else {
                int length6 = c0394Hh.A0E();
                if ((length6 & 1) != 0) {
                    return new C0275Ca(strA0S, strArr, r2 + 1);
                }
                String vendor = A05(198, 30, 84);
                throw new C02129d(vendor);
            }
        }
    }

    public static void A07(int r10, CX cx) throws C02129d {
        int j;
        int r8 = cx.A02(6) + 1;
        for (int r6 = 0; r6 < r8; r6++) {
            int r4 = cx.A02(16);
            switch (r4) {
                case 0:
                    if (cx.A04()) {
                        j = cx.A02(4) + 1;
                    } else {
                        j = 1;
                    }
                    if (cx.A04()) {
                        int i = cx.A02(8);
                        int i2 = i + 1;
                        for (int r1 = 0; r1 < i2; r1++) {
                            int mappingsCount = r10 - 1;
                            cx.A03(A00(mappingsCount));
                            int mappingsCount2 = r10 - 1;
                            cx.A03(A00(mappingsCount2));
                        }
                    }
                    int mappingsCount3 = cx.A02(2);
                    if (mappingsCount3 == 0) {
                        if (j > 1) {
                            for (int r3 = 0; r3 < r10; r3++) {
                                cx.A03(4);
                                String[] strArr = A01;
                                String str = strArr[6];
                                String str2 = strArr[0];
                                int r2 = str.charAt(31);
                                int mappingsCount4 = str2.charAt(31);
                                if (r2 == mappingsCount4) {
                                    throw new RuntimeException();
                                }
                                String[] strArr2 = A01;
                                strArr2[6] = "Wlyx46da0LhUJCMQF7d9pJYsMbXYpIdM";
                                strArr2[0] = "HglI0wxUFDuveiNJ2qiTiY5BYhneBiG1";
                            }
                        }
                        for (int mappingsCount5 = 0; mappingsCount5 < j; mappingsCount5++) {
                            cx.A03(8);
                            cx.A03(8);
                            cx.A03(8);
                        }
                    } else {
                        throw new C02129d(A05(406, 58, 29));
                    }
                    break;
                default:
                    Log.e(A05(0, 10, 32), A05(270, 41, 7) + r4);
                    break;
            }
        }
    }

    public static void A08(CX cx) throws C02129d {
        int r9 = cx.A02(6) + 1;
        for (int maximumClass = 0; maximumClass < r9; maximumClass++) {
            int floorType = cx.A02(16);
            switch (floorType) {
                case 0:
                    cx.A03(8);
                    cx.A03(16);
                    cx.A03(16);
                    cx.A03(6);
                    cx.A03(8);
                    int floorCount = cx.A02(4);
                    int floorCount2 = floorCount + 1;
                    for (int r0 = 0; r0 < floorCount2; r0++) {
                        cx.A03(8);
                    }
                    break;
                case 1:
                    int count = cx.A02(5);
                    int r2 = -1;
                    int[] r6 = new int[count];
                    for (int floorCount3 = 0; floorCount3 < count; floorCount3++) {
                        r6[floorCount3] = cx.A02(4);
                        if (r6[floorCount3] > r2) {
                            r2 = r6[floorCount3];
                        }
                    }
                    int[] r5 = new int[r2 + 1];
                    for (int i = 0; i < r5.length; i++) {
                        r5[i] = cx.A02(3) + 1;
                        int r3 = cx.A02(2);
                        if (r3 > 0) {
                            cx.A03(8);
                        }
                        for (int floorCount4 = 0; floorCount4 < (1 << r3); floorCount4++) {
                            cx.A03(8);
                        }
                    }
                    cx.A03(2);
                    int partitions = cx.A02(4);
                    int i2 = 0;
                    int floorCount5 = 0;
                    for (int r4 = 0; r4 < count; r4++) {
                        i2 += r5[r6[r4]];
                        while (floorCount5 < i2) {
                            cx.A03(partitions);
                            floorCount5++;
                        }
                    }
                    break;
                default:
                    throw new C02129d(A05(114, 41, 34) + floorType);
            }
        }
    }

    public static void A09(CX cx) throws C02129d {
        int r8 = cx.A02(6) + 1;
        for (int r7 = 0; r7 < r8; r7++) {
            int residueCount = cx.A02(16);
            if (residueCount <= 2) {
                cx.A03(24);
                cx.A03(24);
                cx.A03(24);
                int r6 = cx.A02(6) + 1;
                cx.A03(8);
                int[] r4 = new int[r6];
                for (int i = 0; i < r6; i++) {
                    int r2 = 0;
                    int residueCount2 = cx.A02(3);
                    if (cx.A04()) {
                        r2 = cx.A02(5);
                    }
                    r4[i] = (r2 * 8) + residueCount2;
                }
                for (int i2 = 0; i2 < r6; i2++) {
                    for (int r3 = 0; r3 < 8; r3++) {
                        int residueCount3 = r4[i2];
                        if ((residueCount3 & (1 << r3)) != 0) {
                            cx.A03(8);
                        }
                    }
                }
            } else {
                throw new C02129d(A05(363, 43, 2));
            }
        }
    }

    public static boolean A0A(int r4, C0394Hh c0394Hh, boolean z) throws C02129d {
        if (c0394Hh.A04() < 7) {
            if (z) {
                return false;
            }
            throw new C02129d(A05(464, 18, 36) + c0394Hh.A04());
        }
        if (c0394Hh.A0E() != r4) {
            if (z) {
                return false;
            }
            throw new C02129d(A05(93, 21, 41) + Integer.toHexString(r4));
        }
        if (c0394Hh.A0E() != 118 || c0394Hh.A0E() != 111 || c0394Hh.A0E() != 114 || c0394Hh.A0E() != 98 || c0394Hh.A0E() != 105 || c0394Hh.A0E() != 115) {
            if (z) {
                return false;
            }
            throw new C02129d(A05(10, 28, 123));
        }
        return true;
    }

    public static Cb[] A0B(CX cx) {
        int r7 = cx.A02(6) + 1;
        Cb[] cbArr = new Cb[r7];
        for (int windowType = 0; windowType < r7; windowType++) {
            boolean zA04 = cx.A04();
            int r3 = cx.A02(16);
            int i = cx.A02(16);
            cbArr[windowType] = new Cb(zA04, r3, i, cx.A02(8));
        }
        return cbArr;
    }

    public static Cb[] A0C(C0394Hh c0394Hh, int r5) throws C02129d {
        A0A(5, c0394Hh, false);
        int r1 = c0394Hh.A0E() + 1;
        CX cx = new CX(c0394Hh.A00);
        int numberOfBooks = c0394Hh.A06();
        cx.A03(numberOfBooks * 8);
        for (int numberOfBooks2 = 0; numberOfBooks2 < r1; numberOfBooks2++) {
            A02(cx);
        }
        int numberOfBooks3 = cx.A02(6);
        int timeCount = numberOfBooks3 + 1;
        for (int r2 = 0; r2 < timeCount; r2++) {
            int numberOfBooks4 = cx.A02(16);
            if (numberOfBooks4 != 0) {
                throw new C02129d(A05(311, 52, 47));
            }
        }
        A08(cx);
        A09(cx);
        A07(r5, cx);
        Cb[] cbArrA0B = A0B(cx);
        if (cx.A04()) {
            return cbArrA0B;
        }
        throw new C02129d(A05(155, 43, 85));
    }
}
