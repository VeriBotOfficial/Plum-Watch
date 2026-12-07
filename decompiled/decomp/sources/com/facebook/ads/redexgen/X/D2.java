package com.facebook.ads.redexgen.X;

import android.util.Log;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class D2 implements InterfaceC0766Wm {
    public static byte[] A05;
    public static String[] A06 = {"ilqNaxLa84KwPxLclQkuXaDAjXKjVBay", "YYRGnxFlW9XodSzMr5d0AgWnEUGN8SAb", "TFjL0s25LaCBEteV0vZTEC31LOIwZtzx", "GUmZTVO9tTTKl3Mpcsedxo5lbewk1Lj3", "rxyeYW6RMQKKTnfalukPqNZ2KBfsB6S5", "mDRU4t7MoPNm7z5QI5KjgmazMAxk28NE", "eki8tF0EBXj6l5GM9f5RfEnwS82fHKRK", "1REkWmsZMDj0bgzORsQu3VEtsLn99tZ6"};
    public final int A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final long[] A04;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 19 out of bounds for length 19
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static D2 A01(long j, long j2, Bg bg, C0394Hh c0394Hh) {
        int r0;
        int r5 = bg.A04;
        int r4 = bg.A03;
        int r3 = c0394Hh.A08();
        if ((r3 & 1) != 1 || (r0 = c0394Hh.A0H()) == 0) {
            return null;
        }
        long jA0F = C0409Hx.A0F(r0, ((long) r5) * 1000000, r4);
        if ((r3 & 6) != 6) {
            return new D2(j2, bg.A02, jA0F);
        }
        long jA0H = c0394Hh.A0H();
        long[] jArr = new long[100];
        for (int r6 = 0; r6 < 100; r6++) {
            jArr[r6] = c0394Hh.A0E();
        }
        if (j != -1 && j != j2 + jA0H) {
            Log.w(A02(27, 10, 25), A02(2, 25, 119) + j + A02(0, 2, 77) + (j2 + jA0H));
        }
        return new D2(j2, bg.A02, jA0F, jA0H, jArr);
    }

    public static String A02(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 111);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A05 = new byte[]{-24, -36, 62, 47, 52, 45, 6, 74, 71, 90, 71, 6, 89, 79, 96, 75, 6, 83, 79, 89, 83, 71, 90, 73, 78, 32, 6, -32, -15, -10, -17, -37, -19, -19, -13, -19, -6};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 15 out of bounds for length 15
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.restartVar(DebugInfoParser.java:193)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:141)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0766Wm
    public final long A7z(long j) {
        long j2 = j - this.A02;
        if (!A95()) {
            return 0L;
        }
        int r4 = this.A00;
        String[] strArr = A06;
        if (strArr[5].charAt(8) == strArr[2].charAt(8)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A06;
        strArr2[5] = "W8nk4dNFk5UYs2ixe7nvUw2jVo0XpVlf";
        strArr2[2] = "94Ku6bJ3HPlMD7WZMvisRyq3A9jYmrd2";
        if (j2 <= r4) {
            return 0L;
        }
        double d = (j2 * 256.0d) / this.A01;
        int r8 = C0409Hx.A0B(this.A04, (long) d, true, true);
        long jA00 = A00(r8);
        long j3 = this.A04[r8];
        long jA01 = A00(r8 + 1);
        long j4 = r8 == 99 ? 256L : this.A04[r8 + 1];
        return Math.round((jA01 - jA00) * (j3 == j4 ? 0.0d : (d - j3) / (j4 - j3))) + jA00;
    }

    static {
        A03();
    }

    public D2(long j, int r12, long j2) {
        this(j, r12, j2, -1L, null);
    }

    public D2(long j, int r3, long j2, long j3, long[] jArr) {
        this.A02 = j;
        this.A00 = r3;
        this.A03 = j2;
        this.A01 = j3;
        this.A04 = jArr;
    }

    private long A00(int r5) {
        return (this.A03 * ((long) r5)) / 100;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0264Bj
    public final long A6k() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0264Bj
    public final Bi A7l(long j) {
        double scaledPosition;
        if (!A95()) {
            return new Bi(new C0265Bk(0L, this.A02 + ((long) this.A00)));
        }
        long jA0E = C0409Hx.A0E(j, 0L, this.A03);
        double d = (jA0E * 100.0d) / this.A03;
        if (d <= 0.0d) {
            scaledPosition = 0.0d;
        } else if (d >= 100.0d) {
            scaledPosition = 256.0d;
        } else {
            int r11 = (int) d;
            long[] jArr = this.A04;
            double prevScaledPosition = jArr[r11];
            double d2 = r11 == 99 ? 256.0d : jArr[r11 + 1];
            double d3 = r11;
            String[] strArr = A06;
            if (strArr[1].charAt(15) != strArr[6].charAt(15)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A06;
            strArr2[5] = "OMtgh7AGIO6dejZGwnLWpymQ4IFINQQk";
            strArr2[2] = "IsjlGA9bpSadN6h09kE1zH4HNrdroVjr";
            scaledPosition = ((d2 - prevScaledPosition) * (d - d3)) + prevScaledPosition;
        }
        long jRound = Math.round((scaledPosition / 256.0d) * this.A01);
        long positionOffset = this.A00;
        return new Bi(new C0265Bk(jA0E, this.A02 + C0409Hx.A0E(jRound, positionOffset, this.A01 - 1)));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0264Bj
    public final boolean A95() {
        return this.A04 != null;
    }
}
