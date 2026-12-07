package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class A8 {
    public static byte[] A00;
    public static String[] A01 = {"sCxx5L5gWudXPe4xp1ThsNryHSmynjHF", "9Nf9uybzHO2S6jQpjiGasa9ZwcLHyUhN", "2aneS77IEDbgq", "fX6HyBPcmxgssJA51nXZ3qA", "", "AlikR2RGcjs8IOnjMv6bsO9qZZebDHqD", "DHEXyDlkH8L0aTNQHdBgfWGXbAOYtdTx", "PJLs5pK7Ccf4tt9LWMwQ38VoV6l96kFD"};
    public static final int[] A02;
    public static final int[] A03;
    public static final int[] A04;
    public static final int[] A05;
    public static final int[] A06;
    public static final int[] A07;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 13 out of bounds for length 13
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static Format A07(C0394Hh c0394Hh, String str, String str2, DrmInitData drmInitData) {
        int r6 = A05[(c0394Hh.A0E() & 192) >> 6];
        int r2 = c0394Hh.A0E();
        int r5 = A04[(r2 & 56) >> 3];
        if ((r2 & 4) != 0) {
            r5++;
        }
        return Format.A07(str, A0A(0, 9, 26), null, -1, -1, r5, r6, null, drmInitData, 0, str2);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 14 out of bounds for length 13
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static Format A08(C0394Hh c0394Hh, String str, String str2, DrmInitData drmInitData) {
        c0394Hh.A0Z(2);
        int r6 = A05[(c0394Hh.A0E() & 192) >> 6];
        int r2 = c0394Hh.A0E();
        int r5 = A04[(r2 & 14) >> 1];
        if ((r2 & 1) != 0) {
            r5++;
        }
        if (((c0394Hh.A0E() & 30) >> 1) > 0 && (c0394Hh.A0E() & 2) != 0) {
            r5 += 2;
        }
        String strA0A = A0A(9, 10, 48);
        if (c0394Hh.A04() > 0 && (c0394Hh.A0E() & 1) != 0) {
            strA0A = A0A(19, 14, 124);
        }
        return Format.A07(str, strA0A, null, -1, -1, r5, r6, null, drmInitData, 0, str2);
    }

    /* JADX WARN: Code duplicated, block: B:133:0x0207  */
    /* JADX WARN: Code duplicated, block: B:160:0x0273  */
    /* JADX WARN: Code duplicated, block: B:162:0x027d  */
    /* JADX WARN: Code duplicated, block: B:164:0x028e  */
    /* JADX WARN: Code duplicated, block: B:166:0x02a9  */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 19 out of bounds for length 19
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static A7 A09(C0393Hg c0393Hg) {
        String strA0A;
        int r16;
        int r1;
        int r15;
        int r3;
        int r14;
        int r2;
        int r10;
        int r5;
        int r6;
        int r7;
        int r8;
        int r9;
        int r4 = c0393Hg.A03();
        c0393Hg.A08(40);
        boolean z = c0393Hg.A04(5) == 16;
        c0393Hg.A07(r4);
        int r13 = -1;
        if (!z) {
            strA0A = A0A(0, 9, 26);
            c0393Hg.A08(32);
            int r11 = c0393Hg.A04(2);
            r16 = A01(r11, c0393Hg.A04(6));
            c0393Hg.A08(8);
            int r12 = c0393Hg.A04(3);
            if ((r12 & 1) == 0 || r12 == 1) {
                r1 = 2;
            } else {
                r1 = 2;
                c0393Hg.A08(2);
            }
            if ((r12 & 4) != 0) {
                c0393Hg.A08(r1);
            }
            if (r12 == r1) {
                c0393Hg.A08(r1);
            }
            r15 = A05[r11];
            r3 = 1536;
            boolean zA0F = c0393Hg.A0F();
            int[] r17 = A04;
            if (A01[6].charAt(31) != 'Q') {
                A01[2] = "4KahRN";
                r14 = r17[r12] + (zA0F ? 1 : 0);
                return new A7(strA0A, r13, r14, r15, r16, r3);
            }
            throw new RuntimeException();
        }
        c0393Hg.A08(16);
        switch (c0393Hg.A04(2)) {
            case 0:
                r13 = 0;
                break;
            case 1:
                r13 = 1;
                break;
            case 2:
                r13 = 2;
                break;
            default:
                r13 = -1;
                break;
        }
        c0393Hg.A08(3);
        r16 = (c0393Hg.A04(11) + 1) * 2;
        int r18 = c0393Hg.A04(2);
        if (r18 == 3) {
            r2 = 3;
            r15 = A06[c0393Hg.A04(2)];
            r10 = 6;
        } else {
            r2 = c0393Hg.A04(2);
            String[] strArr = A01;
            if (strArr[3].length() != strArr[4].length()) {
                String[] strArr2 = A01;
                strArr2[7] = "8hYjpgfNHnAwS9QM7NBT3rLslQs0BeQi";
                strArr2[5] = "JdPcmmaJKVXmYa4gXJhhMISDBvQK9V8e";
                r10 = A03[r2];
                r15 = A05[r18];
            } else {
                r10 = A03[r2];
                r15 = A05[r18];
            }
        }
        r3 = r10 * 256;
        int r19 = c0393Hg.A04(3);
        boolean zA0F2 = c0393Hg.A0F();
        r14 = A04[r19] + (zA0F2 ? 1 : 0);
        c0393Hg.A08(10);
        if (c0393Hg.A0F()) {
            c0393Hg.A08(8);
        }
        if (r19 == 0) {
            c0393Hg.A08(5);
            if (c0393Hg.A0F()) {
                c0393Hg.A08(8);
            }
        }
        if (r13 == 1 && c0393Hg.A0F()) {
            c0393Hg.A08(16);
        }
        if (c0393Hg.A0F()) {
            if (r19 > 2) {
                c0393Hg.A08(2);
            }
            if ((r19 & 1) == 0 || r19 <= 2) {
                r8 = 6;
            } else {
                r8 = 6;
                c0393Hg.A08(6);
            }
            if ((r19 & 4) != 0) {
                c0393Hg.A08(r8);
            }
            if (zA0F2 && c0393Hg.A0F()) {
                c0393Hg.A08(5);
            }
            if (r13 == 0) {
                if (c0393Hg.A0F()) {
                    r9 = 6;
                    c0393Hg.A08(6);
                } else {
                    r9 = 6;
                }
                if (r19 == 0 && c0393Hg.A0F()) {
                    c0393Hg.A08(r9);
                }
                if (c0393Hg.A0F()) {
                    c0393Hg.A08(r9);
                }
                int r20 = c0393Hg.A04(2);
                if (r20 == 1) {
                    c0393Hg.A08(5);
                } else if (r20 == 2) {
                    c0393Hg.A08(12);
                } else if (r20 == 3) {
                    int r110 = c0393Hg.A04(5);
                    if (c0393Hg.A0F()) {
                        c0393Hg.A08(5);
                        if (c0393Hg.A0F()) {
                            c0393Hg.A08(4);
                        }
                        if (c0393Hg.A0F()) {
                            c0393Hg.A08(4);
                        }
                        boolean zA0F3 = c0393Hg.A0F();
                        String[] strArr3 = A01;
                        if (strArr3[1].charAt(20) != strArr3[0].charAt(20)) {
                            A01[2] = "kC";
                            if (zA0F3) {
                                c0393Hg.A08(4);
                            }
                        } else {
                            A01[2] = "vcp8LN0Hh9uJKmo";
                            if (zA0F3) {
                                c0393Hg.A08(4);
                            }
                        }
                        if (c0393Hg.A0F()) {
                            c0393Hg.A08(4);
                        }
                        if (c0393Hg.A0F()) {
                            c0393Hg.A08(4);
                        }
                        if (c0393Hg.A0F()) {
                            c0393Hg.A08(4);
                        }
                        if (c0393Hg.A0F()) {
                            c0393Hg.A08(4);
                        }
                        if (c0393Hg.A0F()) {
                            if (c0393Hg.A0F()) {
                                c0393Hg.A08(4);
                            }
                            if (c0393Hg.A0F()) {
                                c0393Hg.A08(4);
                            }
                        }
                    }
                    if (c0393Hg.A0F()) {
                        c0393Hg.A08(5);
                        String[] strArr4 = A01;
                        if (strArr4[3].length() != strArr4[4].length()) {
                            String[] strArr5 = A01;
                            strArr5[1] = "LWpchFhzl4zZLaolhYStszHUjMzJpa2W";
                            strArr5[0] = "6uYdOttcy9rqBmgvIK07scrDJCGtgIZT";
                            if (c0393Hg.A0F()) {
                                c0393Hg.A08(7);
                                if (c0393Hg.A0F()) {
                                    if (A01[6].charAt(31) != 'Q') {
                                        String[] strArr6 = A01;
                                        strArr6[3] = "efqTs5tkRdGBLzL99Y2zBy0";
                                        strArr6[4] = "";
                                        c0393Hg.A08(8);
                                    } else {
                                        c0393Hg.A08(8);
                                    }
                                }
                            }
                        } else if (c0393Hg.A0F()) {
                            c0393Hg.A08(7);
                            if (c0393Hg.A0F()) {
                                if (A01[6].charAt(31) != 'Q') {
                                    String[] strArr7 = A01;
                                    strArr7[3] = "efqTs5tkRdGBLzL99Y2zBy0";
                                    strArr7[4] = "";
                                    c0393Hg.A08(8);
                                } else {
                                    c0393Hg.A08(8);
                                }
                            }
                        }
                    }
                    c0393Hg.A08((r110 + 2) * 8);
                    c0393Hg.A05();
                }
                if (r19 < 2) {
                    if (c0393Hg.A0F()) {
                        c0393Hg.A08(14);
                    }
                    if (r19 == 0 && c0393Hg.A0F()) {
                        c0393Hg.A08(14);
                    }
                }
                if (c0393Hg.A0F()) {
                    if (r2 == 0) {
                        c0393Hg.A08(5);
                    } else {
                        for (int r21 = 0; r21 < r10; r21++) {
                            if (c0393Hg.A0F()) {
                                c0393Hg.A08(5);
                            }
                        }
                    }
                }
            }
        }
        if (c0393Hg.A0F()) {
            c0393Hg.A08(5);
            if (r19 == 2) {
                c0393Hg.A08(4);
            }
            if (r19 >= 6) {
                c0393Hg.A08(2);
            }
            boolean zA0F4 = c0393Hg.A0F();
            if (A01[6].charAt(31) != 'Q') {
                A01[6] = "dl0wWt6J8L8AikPCmNhR7kaZE8RAZ0S5";
                if (zA0F4) {
                    r7 = 8;
                    c0393Hg.A08(8);
                } else {
                    r7 = 8;
                }
                if (r19 == 0 && c0393Hg.A0F()) {
                    c0393Hg.A08(r7);
                }
                r5 = 3;
                if (r18 < 3) {
                    c0393Hg.A06();
                }
            }
            throw new RuntimeException();
        }
        r5 = 3;
        if (r13 == 0 && r2 != r5) {
            c0393Hg.A06();
        }
        if (r13 != 2) {
            r6 = 6;
        } else if (r2 == r5 || c0393Hg.A0F()) {
            r6 = 6;
            c0393Hg.A08(6);
        } else {
            r6 = 6;
        }
        strA0A = A0A(9, 10, 48);
        if (c0393Hg.A0F()) {
            int r22 = c0393Hg.A04(r6);
            String[] strArr8 = A01;
            if (strArr8[3].length() == strArr8[4].length()) {
                throw new RuntimeException();
            }
            String[] strArr9 = A01;
            strArr9[1] = "3ApKKtyzWMiiSaP5bzYqsGtpnyYQD1rl";
            strArr9[0] = "8bIrpLiP8D9Hp4mjJ2yCsEloJ1XyNCEo";
            if (r22 == 1 && c0393Hg.A04(8) == 1) {
                strA0A = A0A(19, 14, 124);
            }
        }
        return new A7(strA0A, r13, r14, r15, r16, r3);
    }

    public static String A0A(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 64);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0B() {
        A00 = new byte[]{-69, -49, -66, -61, -55, -119, -69, -67, -115, -47, -27, -44, -39, -33, -97, -43, -47, -45, -93, 29, 49, 32, 37, 43, -21, 33, 29, 31, -17, -23, 38, 43, 31};
    }

    static {
        A0B();
        A03 = new int[]{1, 2, 3, 6};
        A05 = new int[]{48000, 44100, 32000};
        A06 = new int[]{24000, 22050, 16000};
        A04 = new int[]{2, 1, 2, 3, 3, 4, 4, 5};
        A02 = new int[]{32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};
        A07 = new int[]{69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};
    }

    public static int A00() {
        return 1536;
    }

    public static int A01(int r4, int r5) {
        int r3 = r5 / 2;
        if (r4 < 0) {
            return -1;
        }
        int[] r2 = A05;
        int halfFrmsizecod = r2.length;
        if (r4 >= halfFrmsizecod || r5 < 0) {
            return -1;
        }
        int[] r1 = A07;
        int halfFrmsizecod2 = r1.length;
        if (r3 >= halfFrmsizecod2) {
            return -1;
        }
        int bitrate = r2[r4];
        if (bitrate == 44100) {
            int halfFrmsizecod3 = r5 % 2;
            return (r1[r3] + halfFrmsizecod3) * 2;
        }
        int sampleRate = A02[r3];
        if (bitrate == 32000) {
            int r6 = sampleRate * 6;
            if (A01[6].charAt(31) == 81) {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[3] = "qimZQilZsB2lt3Dt1pYE9Xl";
            strArr[4] = "";
            return r6;
        }
        int halfFrmsizecod4 = sampleRate * 4;
        return halfFrmsizecod4;
    }

    public static int A02(ByteBuffer byteBuffer) {
        int r4 = byteBuffer.position();
        int startIndex = byteBuffer.limit();
        int r3 = startIndex - 10;
        for (int i = r4; i <= r3; i++) {
            int startIndex2 = i + 4;
            int endIndex = byteBuffer.getInt(startIndex2);
            if ((endIndex & (-16777217)) == -1167101192) {
                return i - r4;
            }
        }
        String[] strArr = A01;
        String str = strArr[7];
        String str2 = strArr[5];
        int endIndex2 = str.charAt(29);
        int startIndex3 = str2.charAt(29);
        if (endIndex2 == startIndex3) {
            throw new RuntimeException();
        }
        A01[2] = "FkGXqBuH9rf";
        return -1;
    }

    public static int A03(ByteBuffer byteBuffer) {
        int r1 = 6;
        if (((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3) {
            int[] r2 = A03;
            int fscod = byteBuffer.position();
            r1 = r2[(byteBuffer.get(fscod + 4) & 48) >> 4];
        }
        int fscod2 = r1 * 256;
        return fscod2;
    }

    public static int A04(ByteBuffer byteBuffer, int r3) {
        boolean isMlp = (byteBuffer.get((byteBuffer.position() + r3) + 7) & 255) == 187;
        return 40 << ((byteBuffer.get((byteBuffer.position() + r3) + (isMlp ? 9 : 8)) >> 4) & 7);
    }

    public static int A05(byte[] bArr) {
        if (bArr.length < 5) {
            return -1;
        }
        int fscod = (bArr[4] & 192) >> 6;
        int frmsizecod = bArr[4] & 63;
        return A01(fscod, frmsizecod);
    }

    public static int A06(byte[] bArr) {
        if (bArr[4] != -8 || bArr[5] != 114 || bArr[6] != 111 || (bArr[7] & 254) != 186) {
            return 0;
        }
        boolean isMlp = (bArr[7] & 255) == 187;
        byte b = bArr[isMlp ? '\t' : '\b'];
        String[] strArr = A01;
        if (strArr[3].length() == strArr[4].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[1] = "Qkic1459317rghhXW1uTsPZAwlwTKIiV";
        strArr2[0] = "TPYz26W0Cq4ZALktt0QhsmVlkvC9xybr";
        return 40 << ((b >> 4) & 7);
    }
}
