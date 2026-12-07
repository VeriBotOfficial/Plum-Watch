package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class Bg {
    public static byte[] A07;
    public static String[] A08 = {"FJwhSbR0Dqb1wEJXVBdpfUEyE2PwmXT5", "QXyUQtNV4ztNvs", "u680PItdmSCtrwUArgQMKOt5dGhFKyFy", "M6QX6bpZXsa0EpVfLqUIYL0ok3oIyD", "4ddrBoC1HSiu89JLzfXMV59B74qIm2xJ", "MUUz2dKYtP7sZF6Tuk5kEGRgHEx452fJ", "i1sqGOju2LE8Q92QQNgFTaNu0rUo1z4f", "5HWyWxmgcaxBLo1LpD3PpaOIjtbRMHJC"};
    public static final int[] A09;
    public static final int[] A0A;
    public static final int[] A0B;
    public static final int[] A0C;
    public static final int[] A0D;
    public static final int[] A0E;
    public static final String[] A0F;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public String A06;

    public static String A01(int r4, int r5, int r6) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, r4, r4 + r5);
        for (int r7 = 0; r7 < bArrCopyOfRange.length; r7++) {
            int r8 = bArrCopyOfRange[r7] - r6;
            String[] strArr = A08;
            if (strArr[6].charAt(26) == strArr[2].charAt(26)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A08;
            strArr2[6] = "mZfo4fIlXHQscYR0BkWPKUfaL8c0bByk";
            strArr2[2] = "AkiufmiMzZJvhyS77AiglOXb5e3YRP2V";
            bArrCopyOfRange[r7] = (byte) (r8 - 94);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A07 = new byte[]{-64, -44, -61, -56, -50, -114, -52, -49, -60, -58, 29, 49, 32, 37, 43, -21, 41, 44, 33, 35, -23, 8, -19, 50, 70, 53, 58, 64, 0, 62, 65, 54, 56, -2, 29, 3};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 16 out of bounds for length 16
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static boolean A04(int r14, Bg bg) {
        int r7;
        int r4;
        int r5;
        int r1;
        int r6;
        int r13;
        int r9;
        if ((r14 & (-2097152)) != -2097152 || (r7 = (r14 >>> 19) & 3) == 1 || (r4 = (r14 >>> 17) & 3) == 0 || (r5 = (r14 >>> 12) & 15) == 0 || r5 == 15 || (r1 = (r14 >>> 10) & 3) == 3) {
            return false;
        }
        int r10 = A0E[r1];
        if (r7 == 2) {
            r10 /= 2;
        } else if (r7 == 0) {
            r10 /= 4;
        }
        int r8 = (r14 >>> 9) & 1;
        if (r4 == 3) {
            r6 = r7 == 3 ? A09[r5 - 1] : A0D[r5 - 1];
            r9 = (((r6 * 12000) / r10) + r8) * 4;
            r13 = 384;
        } else {
            if (r7 == 3) {
                r6 = r4 == 2 ? A0A[r5 - 1] : A0B[r5 - 1];
                r13 = 1152;
                r9 = ((144000 * r6) / r10) + r8;
            } else {
                r6 = A0C[r5 - 1];
                r13 = r4 == 1 ? 576 : 1152;
                r9 = (((r4 == 1 ? 72000 : 144000) * r6) / r10) + r8;
            }
        }
        bg.A03(r7, A0F[3 - r4], r9, r10, ((r14 >> 6) & 3) == 3 ? 1 : 2, r6 * 1000, r13);
        return true;
    }

    static {
        A02();
        A0F = new String[]{A01(10, 13, 94), A01(23, 13, 115), A01(0, 10, 1)};
        A0E = new int[]{44100, 48000, 32000};
        A09 = new int[]{32, 64, 96, 128, 160, 192, 224, 256, 288, 320, 352, 384, 416, 448};
        A0D = new int[]{32, 48, 56, 64, 80, 96, 112, 128, 144, 160, 176, 192, 224, 256};
        A0A = new int[]{32, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384};
        A0B = new int[]{32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320};
        A0C = new int[]{8, 16, 24, 32, 40, 48, 56, 64, 80, 96, 112, 128, 144, 160};
    }

    public static int A00(int r10) {
        int samplingRateIndex;
        int r3;
        int padding;
        int r1;
        int r2;
        int version;
        if ((r10 & (-2097152)) != -2097152 || (samplingRateIndex = (r10 >>> 19) & 3) == 1 || (r3 = (r10 >>> 17) & 3) == 0 || (padding = (r10 >>> 12) & 15) == 0 || padding == 15 || (r1 = (r10 >>> 10) & 3) == 3) {
            return -1;
        }
        int samplingRate = A0E[r1];
        if (samplingRateIndex == 2) {
            samplingRate /= 2;
        } else if (samplingRateIndex == 0) {
            samplingRate /= 4;
        }
        int r11 = (r10 >>> 9) & 1;
        String[] strArr = A08;
        String str = strArr[5];
        String str2 = strArr[4];
        int r4 = str.charAt(20);
        int version2 = str2.charAt(20);
        if (r4 == version2) {
            throw new RuntimeException();
        }
        A08[0] = "wCPzQVRdLc9fuoZbbzdyTQMs65DUcW8k";
        if (r3 == 3) {
            if (samplingRateIndex == 3) {
                int version3 = padding - 1;
                version = A09[version3];
            } else {
                int version4 = padding - 1;
                version = A0D[version4];
            }
            return (((version * 12000) / samplingRate) + r11) * 4;
        }
        if (samplingRateIndex == 3) {
            if (r3 == 2) {
                int version5 = padding - 1;
                r2 = A0A[version5];
            } else {
                int version6 = padding - 1;
                r2 = A0B[version6];
            }
        } else {
            int version7 = padding - 1;
            r2 = A0C[version7];
        }
        if (samplingRateIndex == 3) {
            int version8 = 144000 * r2;
            return (version8 / samplingRate) + r11;
        }
        int version9 = r3 == 1 ? 72000 : 144000;
        return ((version9 * r2) / samplingRate) + r11;
    }

    private void A03(int r1, String str, int r3, int r4, int r5, int r6, int r7) {
        this.A05 = r1;
        this.A06 = str;
        this.A02 = r3;
        this.A03 = r4;
        this.A01 = r5;
        this.A00 = r6;
        this.A04 = r7;
    }
}
