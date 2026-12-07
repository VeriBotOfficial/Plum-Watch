package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Aj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0241Aj {
    public static byte[] A00;
    public static String[] A01 = {"LgmYw98W3bgowMYQY6Q3BawqAxXNUuUl", "GpzgTRDYOaIyAt6xSJRYAk3b6rAdzkZ0", "RtCZFOI40BGARGfB2sOg6MLybkAs9Fzf", "Gx3YqKVlWhsXJsTGKtjglmBlxW0pOlYg", "tq174XAFZe", "aVWuh4A2S2MgQagwT", "vwD2gnTxyUihDEDfn", "xhuYGO7iBGvSpDZMcS9LxFC"};
    public static final int[] A02;
    public static final int[] A03;
    public static final int[] A04;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 15 out of bounds for length 13
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static Format A03(byte[] bArr, String str, String str2, DrmInitData drmInitData) {
        C0393Hg c0393HgA04 = A04(bArr);
        c0393HgA04.A08(60);
        int r5 = A02[c0393HgA04.A04(6)];
        int r6 = A03[c0393HgA04.A04(4)];
        int r3 = c0393HgA04.A04(5);
        int[] r2 = A04;
        int r4 = r3 >= r2.length ? -1 : (r2[r3] * 1000) / 2;
        c0393HgA04.A08(10);
        return Format.A07(str, A05(0, 13, 102), null, r4, -1, r5 + (c0393HgA04.A04(2) > 0 ? 1 : 0), r6, null, drmInitData, 0, str2);
    }

    public static String A05(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 70);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A00 = new byte[]{65, 85, 68, 73, 79, 15, 86, 78, 68, 14, 68, 84, 83};
    }

    static {
        A06();
        A02 = new int[]{1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
        A03 = new int[]{-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};
        A04 = new int[]{64, 112, 128, 192, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};
    }

    public static int A00(ByteBuffer byteBuffer) {
        int nblks;
        int r2 = byteBuffer.position();
        int position = byteBuffer.get(r2);
        switch (position) {
            case -2:
                int position2 = r2 + 5;
                int r1 = (byteBuffer.get(position2) & 1) << 6;
                int position3 = r2 + 4;
                nblks = r1 | ((byteBuffer.get(position3) & 252) >> 2);
                break;
            case -1:
                int position4 = r2 + 4;
                int r3 = (byteBuffer.get(position4) & 7) << 4;
                int position5 = r2 + 7;
                nblks = r3 | ((byteBuffer.get(position5) & 60) >> 2);
                break;
            case 31:
                int position6 = r2 + 5;
                int r4 = (byteBuffer.get(position6) & 7) << 4;
                int position7 = r2 + 6;
                nblks = r4 | ((byteBuffer.get(position7) & 60) >> 2);
                break;
            default:
                int position8 = r2 + 4;
                int r5 = (byteBuffer.get(position8) & 1) << 6;
                int position9 = r2 + 5;
                nblks = r5 | ((byteBuffer.get(position9) & 252) >> 2);
                break;
        }
        int position10 = nblks + 1;
        return position10 * 32;
    }

    public static int A01(byte[] bArr) {
        int r0;
        boolean z = false;
        switch (bArr[0]) {
            case -2:
                r0 = (((bArr[4] & 3) << 12) | ((bArr[7] & 255) << 4) | ((bArr[6] & 240) >> 4)) + 1;
                break;
            case -1:
                int r4 = (bArr[7] & 3) << 12;
                int r3 = (bArr[6] & 255) << 4;
                if (A01[1].charAt(17) != 'C') {
                    A01[2] = "MBjMF3o66WyYJ7fC9eQP49KWn3JCWQGt";
                    r0 = (r4 | r3 | ((bArr[9] & 60) >> 2)) + 1;
                    z = true;
                } else {
                    r0 = (r4 | r3 | ((bArr[9] & 60) >> 2)) + 1;
                    z = true;
                }
                break;
            case 31:
                int r5 = (bArr[6] & 3) << 12;
                byte b = bArr[7];
                String[] strArr = A01;
                if (strArr[5].length() != strArr[6].length()) {
                    throw new RuntimeException();
                }
                A01[0] = "meKDaeVMRSRS1vVcwwYXxolxpiaSquNW";
                r0 = (r5 | ((b & 255) << 4) | ((bArr[8] & 60) >> 2)) + 1;
                z = true;
                break;
            default:
                r0 = (((bArr[5] & 3) << 12) | ((bArr[6] & 255) << 4) | ((bArr[7] & 240) >> 4)) + 1;
                break;
        }
        return z ? (r0 * 16) / 14 : r0;
    }

    public static int A02(byte[] bArr) {
        int r1;
        switch (bArr[0]) {
            case -2:
                int nblks = bArr[5];
                r1 = ((nblks & 1) << 6) | ((bArr[4] & 252) >> 2);
                break;
            case -1:
                r1 = ((bArr[4] & 7) << 4) | ((bArr[7] & 60) >> 2);
                break;
            case 31:
                r1 = ((bArr[5] & 7) << 4) | ((bArr[6] & 60) >> 2);
                break;
            default:
                byte b = bArr[4];
                String[] strArr = A01;
                if (strArr[5].length() != strArr[6].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A01;
                strArr2[5] = "0rS52mmndmktv37b0";
                strArr2[6] = "cQepkBNQqnKQzzIfS";
                r1 = ((b & 1) << 6) | ((bArr[5] & 252) >> 2);
                break;
        }
        int nblks2 = r1 + 1;
        return nblks2 * 32;
    }

    public static C0393Hg A04(byte[] bArr) {
        if (bArr[0] == 127) {
            return new C0393Hg(bArr);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        if (A08(bArrCopyOf)) {
            for (int r2 = 0; r2 < bArrCopyOf.length - 1; r2 += 2) {
                byte b = bArrCopyOf[r2];
                bArrCopyOf[r2] = bArrCopyOf[r2 + 1];
                bArrCopyOf[r2 + 1] = b;
            }
        }
        C0393Hg c0393Hg = new C0393Hg(bArrCopyOf);
        if (bArrCopyOf[0] == 31) {
            C0393Hg c0393Hg2 = new C0393Hg(bArrCopyOf);
            while (c0393Hg2.A01() >= 16) {
                c0393Hg2.A08(2);
                c0393Hg.A0A(c0393Hg2.A04(14), 14);
            }
        }
        c0393Hg.A0B(bArrCopyOf);
        return c0393Hg;
    }

    public static boolean A07(int r1) {
        return r1 == 2147385345 || r1 == -25230976 || r1 == 536864768 || r1 == -14745368;
    }

    public static boolean A08(byte[] bArr) {
        return bArr[0] == -2 || bArr[0] == -1;
    }
}
