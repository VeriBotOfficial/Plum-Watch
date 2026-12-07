package com.facebook.ads.redexgen.X;

import android.util.Log;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0390Hd {
    public static byte[] A00;
    public static int[] A01;
    public static String[] A02 = {"NtIRWyZV8H4fZGcEpCmcKf3IqD05aRmR", "GeJrrdqpTOChTmOZ0a7zD9rW5xWuwwPC", "fB9woPX", "60Ey3AJYIgulbHGVt5ok32wwr6OtRAhs", "ywmal8sml3QBlriqnsJwUXbJL0wOA6tO", "h15JbuXclRunjao1u8Y3u6XMQgnEqNxE", "VnL2Csv3rCYD2ISe0PbhclEmcnjJ2Dil", "pqWxkCx1Owc6AlIW11IRV9LZfrwFezHs"};
    public static final byte[] A03;
    public static final float[] A04;
    public static final Object A05;

    /* JADX WARN: Code duplicated, block: B:24:0x007c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0084  */
    /* JADX WARN: Code duplicated, block: B:30:0x008a  */
    /* JADX WARN: Code duplicated, block: B:33:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x009f  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:57:0x010e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0120  */
    /* JADX WARN: Code duplicated, block: B:62:0x0132  */
    /* JADX WARN: Code duplicated, block: B:69:0x0158  */
    /* JADX WARN: Code duplicated, block: B:75:0x0171  */
    /* JADX WARN: Code duplicated, block: B:77:0x0176  */
    /* JADX WARN: Code duplicated, block: B:78:0x0179  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:88:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:89:0x01de  */
    /* JADX WARN: Code duplicated, block: B:90:0x01ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:94:0x0203 A[LOOP:0: B:92:0x01fe->B:94:0x0203, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:98:0x00b2 A[SYNTHETIC] */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 22 out of bounds for length 22
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static C0389Hc A06(byte[] bArr, int r20, int r21) {
        int r2;
        int r1;
        int r0;
        int r9;
        int r22;
        boolean zA0A;
        long jA04;
        int r10;
        boolean zA0A2;
        int r13;
        int r14;
        String[] strArr;
        float f;
        int r3;
        float[] fArr;
        int r4;
        int r5;
        int r8;
        int r7;
        int r6;
        int r11;
        int r12;
        Hi hi = new Hi(bArr, r20, r21);
        hi.A07(8);
        int r15 = hi.A05(8);
        hi.A07(16);
        int r16 = hi.A04();
        int r17 = 1;
        boolean zA0A3 = false;
        if (r15 == 100) {
            r17 = hi.A04();
            zA0A3 = r17 == 3 ? hi.A0A() : false;
            hi.A04();
            hi.A04();
            hi.A06();
            if (hi.A0A()) {
                if (r17 != 3) {
                    r2 = 8;
                } else {
                    r2 = 12;
                }
                for (r1 = 0; r1 < r2; r1++) {
                    if (hi.A0A()) {
                        if (r1 < 6) {
                            r0 = 16;
                        } else {
                            r0 = 64;
                        }
                        A09(hi, r0);
                    }
                }
            }
            int r18 = hi.A04() + 4;
            r9 = hi.A04();
            r22 = 0;
            zA0A = false;
            if (r9 == 0) {
                r22 = hi.A04() + 4;
                if (A02[4].charAt(6) == 's') {
                    String[] strArr2 = A02;
                    strArr2[6] = "0FcrA39w8cpWUUBY0PhZdDl2WVIzmr3H";
                    strArr2[1] = "bEwoHyJue3o3gWd30VLAmFgh8fIWiG5R";
                }
            } else if (r9 == 1) {
                zA0A = hi.A0A();
                hi.A03();
                hi.A03();
                jA04 = hi.A04();
                for (r10 = 0; r10 < jA04; r10++) {
                    hi.A04();
                }
            }
            hi.A04();
            hi.A06();
            int r19 = hi.A04() + 1;
            int r23 = hi.A04() + 1;
            zA0A2 = hi.A0A();
            int r24 = (2 - (zA0A2 ? 1 : 0)) * r23;
            if (!zA0A2) {
                hi.A06();
            }
            hi.A06();
            r13 = r19 * 16;
            r14 = r24 * 16;
            if (hi.A0A()) {
                int r110 = hi.A04();
                int r111 = hi.A04();
                r8 = hi.A04();
                r7 = hi.A04();
                if (r17 == 0) {
                    r6 = 1;
                    r11 = 2 - (zA0A2 ? 1 : 0);
                } else {
                    if (r17 == 3) {
                        r6 = 1;
                    } else {
                        r6 = 2;
                    }
                    r11 = (2 - (zA0A2 ? 1 : 0)) * (r17 == 1 ? 2 : 1);
                }
                r12 = (r110 + r111) * r6;
                if (A02[2].length() != 30) {
                    String[] strArr3 = A02;
                    strArr3[6] = "K9ZSRxGlh7Ws8i4c0lKuIdr8XNNG4vGX";
                    strArr3[1] = "z3Vhx6GLQ83q5V050JhbnsU4vD8C98vT";
                    r13 -= r12;
                    r14 -= (r8 + r7) * r11;
                }
            } else {
                strArr = A02;
                if (strArr[6].charAt(16) != strArr[1].charAt(16)) {
                    String[] strArr4 = A02;
                    strArr4[6] = "rEmuJ6sFB5gWWdCI0T7L47ZB03FBkEHD";
                    strArr4[1] = "kUZJy2qQtWdVgeJj0t3oDkGmETEmhFuj";
                } else {
                    String[] strArr5 = A02;
                    strArr5[5] = "DSl3hQKuabn38CmnzrECcwmRq5HwdYpG";
                    strArr5[0] = "fA6X51zRtxq1lySt2ARPPLPLlCaXaXco";
                }
            }
            f = 1.0f;
            if (hi.A0A() && hi.A0A()) {
                r3 = hi.A05(8);
                if (r3 == 255) {
                    r4 = hi.A05(16);
                    r5 = hi.A05(16);
                    if (r4 != 0 && r5 != 0) {
                        f = r4 / r5;
                    }
                } else {
                    fArr = A04;
                    if (r3 < fArr.length) {
                        f = fArr[r3];
                    } else {
                        Log.w(A07(0, 11, 38), A07(11, 35, 89) + r3);
                    }
                }
            }
            return new C0389Hc(r16, r13, r14, f, zA0A3, zA0A2, r18, r9, r22, zA0A);
        }
        if (A02[4].charAt(6) == 's') {
            String[] strArr6 = A02;
            strArr6[5] = "yVhhMtRnqXgY1Kb3O7KmUsZDbX87nSR0";
            strArr6[0] = "CScaMkkS4ynj4HoVSfcs8Df7mB4vIw2E";
            if (r15 == 110 || r15 == 122 || r15 == 244 || r15 == 44 || r15 == 83 || r15 == 86) {
                r17 = hi.A04();
                if (r17 == 3) {
                }
                hi.A04();
                hi.A04();
                hi.A06();
                if (hi.A0A()) {
                    if (r17 != 3) {
                        r2 = 8;
                    } else {
                        r2 = 12;
                    }
                    while (r1 < r2) {
                        if (hi.A0A()) {
                            if (r1 < 6) {
                                r0 = 16;
                            } else {
                                r0 = 64;
                            }
                            A09(hi, r0);
                        }
                    }
                }
            } else {
                String[] strArr7 = A02;
                if (strArr7[5].charAt(21) != strArr7[0].charAt(21)) {
                    A02[2] = "JhuiEkWh4gR2K7eJg";
                    if (r15 != 118) {
                        if (r15 != 128 || r15 == 138) {
                        }
                    }
                } else if (r15 != 118) {
                    if (r15 != 128) {
                    }
                }
                r17 = hi.A04();
                if (r17 == 3) {
                }
                hi.A04();
                hi.A04();
                hi.A06();
                if (hi.A0A()) {
                    if (r17 != 3) {
                        r2 = 8;
                    } else {
                        r2 = 12;
                    }
                    while (r1 < r2) {
                        if (hi.A0A()) {
                            if (r1 < 6) {
                                r0 = 16;
                            } else {
                                r0 = 64;
                            }
                            A09(hi, r0);
                        }
                    }
                }
            }
            int r112 = hi.A04() + 4;
            r9 = hi.A04();
            r22 = 0;
            zA0A = false;
            if (r9 == 0) {
                r22 = hi.A04() + 4;
                if (A02[4].charAt(6) == 's') {
                    String[] strArr8 = A02;
                    strArr8[6] = "0FcrA39w8cpWUUBY0PhZdDl2WVIzmr3H";
                    strArr8[1] = "bEwoHyJue3o3gWd30VLAmFgh8fIWiG5R";
                }
            } else if (r9 == 1) {
                zA0A = hi.A0A();
                hi.A03();
                hi.A03();
                jA04 = hi.A04();
                while (r10 < jA04) {
                    hi.A04();
                }
            }
            hi.A04();
            hi.A06();
            int r113 = hi.A04() + 1;
            int r25 = hi.A04() + 1;
            zA0A2 = hi.A0A();
            int r26 = (2 - (zA0A2 ? 1 : 0)) * r25;
            if (!zA0A2) {
                hi.A06();
            }
            hi.A06();
            r13 = r113 * 16;
            r14 = r26 * 16;
            if (hi.A0A()) {
                int r114 = hi.A04();
                int r115 = hi.A04();
                r8 = hi.A04();
                r7 = hi.A04();
                if (r17 == 0) {
                    r6 = 1;
                    r11 = 2 - (zA0A2 ? 1 : 0);
                } else {
                    if (r17 == 3) {
                        r6 = 1;
                    } else {
                        r6 = 2;
                    }
                    r11 = (2 - (zA0A2 ? 1 : 0)) * (r17 == 1 ? 2 : 1);
                }
                r12 = (r114 + r115) * r6;
                if (A02[2].length() != 30) {
                    String[] strArr9 = A02;
                    strArr9[6] = "K9ZSRxGlh7Ws8i4c0lKuIdr8XNNG4vGX";
                    strArr9[1] = "z3Vhx6GLQ83q5V050JhbnsU4vD8C98vT";
                    r13 -= r12;
                    r14 -= (r8 + r7) * r11;
                }
            } else {
                strArr = A02;
                if (strArr[6].charAt(16) != strArr[1].charAt(16)) {
                    String[] strArr10 = A02;
                    strArr10[6] = "rEmuJ6sFB5gWWdCI0T7L47ZB03FBkEHD";
                    strArr10[1] = "kUZJy2qQtWdVgeJj0t3oDkGmETEmhFuj";
                } else {
                    String[] strArr11 = A02;
                    strArr11[5] = "DSl3hQKuabn38CmnzrECcwmRq5HwdYpG";
                    strArr11[0] = "fA6X51zRtxq1lySt2ARPPLPLlCaXaXco";
                }
            }
            f = 1.0f;
            if (hi.A0A()) {
                r3 = hi.A05(8);
                if (r3 == 255) {
                    r4 = hi.A05(16);
                    r5 = hi.A05(16);
                    if (r4 != 0) {
                        f = r4 / r5;
                    }
                } else {
                    fArr = A04;
                    if (r3 < fArr.length) {
                        f = fArr[r3];
                    } else {
                        Log.w(A07(0, 11, 38), A07(11, 35, 89) + r3);
                    }
                }
            }
            return new C0389Hc(r16, r13, r14, f, zA0A3, zA0A2, r112, r9, r22, zA0A);
        }
        throw new RuntimeException();
    }

    public static String A07(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 29);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        A00 = new byte[]{117, 90, 87, 110, 85, 82, 79, 110, 79, 82, 87, 17, 42, 33, 60, 52, 33, 39, 48, 33, 32, 100, 37, 55, 52, 33, 39, 48, 27, 54, 37, 48, 45, 43, 27, 45, 32, 39, 100, 50, 37, 40, 49, 33, 126, 100, 30, 1, 12, 13, 7, 71, 9, 30, 11, 85, 74, 71, 70, 76, 12, 75, 70, 85, 64};
    }

    static {
        A08();
        A03 = new byte[]{0, 0, 0, 1};
        A04 = new float[]{1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
        A05 = new Object();
        A01 = new int[10];
    }

    public static int A00(byte[] bArr, int r2) {
        return (bArr[r2 + 3] & 126) >> 1;
    }

    public static int A01(byte[] bArr, int r2) {
        return bArr[r2 + 3] & 31;
    }

    public static int A02(byte[] bArr, int r9) {
        int r10;
        synchronized (A05) {
            int scratchEscapeCount = 0;
            int i = 0;
            while (scratchEscapeCount < r9) {
                scratchEscapeCount = A03(bArr, scratchEscapeCount, r9);
                if (scratchEscapeCount < r9) {
                    int[] r1 = A01;
                    if (r1.length <= i) {
                        A01 = Arrays.copyOf(r1, r1.length * 2);
                    }
                    A01[i] = scratchEscapeCount;
                    scratchEscapeCount += 3;
                    i++;
                }
            }
            r10 = r9 - i;
            int unescapedPosition = 0;
            int escapedPosition = 0;
            for (int unescapedLength = 0; unescapedLength < i; unescapedLength++) {
                int scratchEscapeCount2 = A01[unescapedLength];
                int scratchEscapeCount3 = scratchEscapeCount2 - unescapedPosition;
                System.arraycopy(bArr, unescapedPosition, bArr, escapedPosition, scratchEscapeCount3);
                int escapedPosition2 = escapedPosition + scratchEscapeCount3;
                int position = escapedPosition2 + 1;
                bArr[escapedPosition2] = 0;
                escapedPosition = position + 1;
                bArr[position] = 0;
                unescapedPosition += scratchEscapeCount3 + 3;
            }
            System.arraycopy(bArr, unescapedPosition, bArr, escapedPosition, r10 - escapedPosition);
        }
        return r10;
    }

    public static int A03(byte[] bArr, int r3, int r4) {
        while (r3 < i) {
            int i = bArr[r3];
            if (i == 0) {
                int i2 = r3 + 1;
                if (bArr[i2] == 0) {
                    int i3 = r3 + 2;
                    if (bArr[i3] == 3) {
                        return r3;
                    }
                } else {
                    continue;
                }
            }
            r3++;
        }
        return r4;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0139  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:87:0x011b  */
    /* JADX WARN: Code duplicated, block: B:93:0x0129  */
    /* JADX WARN: Code duplicated, block: B:94:0x012b  */
    public static int A04(byte[] bArr, int r9, int r10, boolean[] zArr) {
        boolean z;
        boolean z2;
        int r5 = r10 - r9;
        HI.A04(r5 >= 0);
        if (r5 == 0) {
            return r10;
        }
        if (zArr != null) {
            if (zArr[0]) {
                A0B(zArr);
                int length = r9 - 3;
                return length;
            }
            if (r5 > 1 && zArr[1]) {
                int length2 = bArr[r9];
                if (length2 == 1) {
                    A0B(zArr);
                    int length3 = r9 - 2;
                    return length3;
                }
            }
            if (r5 > 2 && zArr[2]) {
                int length4 = bArr[r9];
                if (length4 == 0) {
                    int length5 = r9 + 1;
                    if (bArr[length5] == 1) {
                        A0B(zArr);
                        int length6 = r9 - 1;
                        return length6;
                    }
                }
            }
        }
        int limit = r10 - 1;
        int r2 = r9 + 2;
        while (r2 < limit) {
            int length7 = bArr[r2];
            if ((length7 & 254) == 0) {
                int length8 = r2 - 2;
                if (bArr[length8] == 0) {
                    int length9 = r2 - 1;
                    if (bArr[length9] == 0) {
                        int length10 = bArr[r2];
                        if (length10 == 1) {
                            if (zArr != null) {
                                A0B(zArr);
                            }
                            int r3 = r2 - 2;
                            if (A02[2].length() != 30) {
                                String[] strArr = A02;
                                strArr[5] = "cwZIqZ1AW63JkQ3pIqo9DKAUVDIU8B2n";
                                strArr[0] = "C4ULzJ2O8tT1dK0koFoE4t7X4OAunQC5";
                                return r3;
                            }
                            throw new RuntimeException();
                        }
                    }
                }
                r2 -= 2;
            }
            r2 += 3;
        }
        if (zArr != null) {
            if (r5 > 2) {
                int length11 = r10 - 3;
                if (bArr[length11] == 0) {
                    int length12 = r10 - 2;
                    byte b = bArr[length12];
                    String[] strArr2 = A02;
                    String str = strArr2[6];
                    String str2 = strArr2[1];
                    int r4 = str.charAt(16);
                    int length13 = str2.charAt(16);
                    if (r4 == length13) {
                        String[] strArr3 = A02;
                        strArr3[5] = "3nijOMlfzKgjywxgx1aIEuQEOVvcrnGF";
                        strArr3[0] = "mhxYTAHU7iRAJ8bI14cg8xnokscJO5gc";
                        if (b == 0) {
                            int length14 = r10 - 1;
                            byte b2 = bArr[length14];
                            String[] strArr4 = A02;
                            String str3 = strArr4[5];
                            String str4 = strArr4[0];
                            int r6 = str3.charAt(21);
                            int length15 = str4.charAt(21);
                            if (r6 == length15) {
                                throw new RuntimeException();
                            }
                            String[] strArr5 = A02;
                            strArr5[3] = "9ZCFGjZIw1dXFFVp2oTHQfikOa97hWgs";
                            strArr5[7] = "4W5bkIHCCYZDsaIH6FljQxOPKIhpSySs";
                            if (b2 == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                    }
                    throw new RuntimeException();
                }
                z = false;
            } else if (r5 == 2) {
                if (zArr[2]) {
                    int length16 = r10 - 2;
                    if (bArr[length16] == 0) {
                        int length17 = r10 - 1;
                        if (bArr[length17] == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
            } else if (zArr[1]) {
                int length18 = r10 - 1;
                if (bArr[length18] == 1) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            zArr[0] = z;
            if (r5 > 1) {
                int length19 = r10 - 2;
                if (bArr[length19] == 0) {
                    int length20 = r10 - 1;
                    if (bArr[length20] == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
            } else if (zArr[2]) {
                int length21 = r10 - 1;
                if (bArr[length21] == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            zArr[1] = z2;
            int length22 = r10 - 1;
            zArr[2] = bArr[length22] == 0;
        }
        return r10;
    }

    public static C0388Hb A05(byte[] bArr, int r3, int r4) {
        Hi hi = new Hi(bArr, r3, r4);
        hi.A07(8);
        int r5 = hi.A04();
        int seqParameterSetId = hi.A04();
        hi.A06();
        return new C0388Hb(r5, seqParameterSetId, hi.A0A());
    }

    public static void A09(Hi hi, int r7) {
        int r5 = 8;
        int deltaScale = 8;
        for (int r4 = 0; r4 < r7; r4++) {
            if (deltaScale != 0) {
                int lastScale = hi.A03();
                deltaScale = ((lastScale + r5) + 256) % 256;
            }
            if (deltaScale != 0) {
                r5 = deltaScale;
            }
            String[] strArr = A02;
            String str = strArr[6];
            String str2 = strArr[1];
            int nextScale = str.charAt(16);
            int lastScale2 = str2.charAt(16);
            if (nextScale != lastScale2) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[3] = "KXMRoqtdhshm8G74asFo5uqDFob0Iegs";
            strArr2[7] = "VTZDrARlCd8p2vM8k7YrNOP12vylJmks";
        }
    }

    public static void A0A(ByteBuffer byteBuffer) {
        int r4 = byteBuffer.position();
        int r6 = 0;
        int r5 = 0;
        while (length < r4) {
            int length = byteBuffer.get(r5);
            int value = length & 255;
            if (r6 == 3) {
                int consecutiveZeros = A02[4].charAt(6);
                if (consecutiveZeros != 115) {
                    throw new RuntimeException();
                }
                A02[2] = "cLm552F16buuPP9xMufxVHaN";
                if (value == 1) {
                    int length2 = r5 + 1;
                    int consecutiveZeros2 = byteBuffer.get(length2) & 31;
                    if (consecutiveZeros2 == 7) {
                        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                        int length3 = r5 - 3;
                        byteBufferDuplicate.position(length3);
                        byteBufferDuplicate.limit(r4);
                        byteBuffer.position(0);
                        byteBuffer.put(byteBufferDuplicate);
                        int consecutiveZeros3 = A02[4].charAt(6);
                        if (consecutiveZeros3 != 115) {
                            String[] strArr = A02;
                            strArr[3] = "6nmXEFQWU8IXvuDOHtOk9CPNFswxHRRs";
                            strArr[7] = "sRzFReGlCKeKmBP91kaLZyOllIcQLpOs";
                            return;
                        } else {
                            String[] strArr2 = A02;
                            strArr2[5] = "MM5ABksrrLy98KCtfJajpuklss5i1OmF";
                            strArr2[0] = "sCLzk23Fd4ag3qXWex39LdUh6FJSiknG";
                            return;
                        }
                    }
                }
            } else if (value == 0) {
                r6++;
            }
            if (value != 0) {
                r6 = 0;
            }
            r5++;
        }
        byteBuffer.clear();
    }

    public static void A0B(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static boolean A0C(String str, byte b) {
        if (A07(46, 9, 117).equals(str) && (b & 31) == 6) {
            return true;
        }
        return A07(55, 10, 62).equals(str) && ((b & 126) >> 1) == 39;
    }
}
