package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0411Hz {
    public static byte[] A05;
    public static String[] A06 = {"BmLXPPjgF3W3yl6sHxYVjODx4Gc4ZSvN", "I4b0P0MoHEzHAP7yyYIBBQ151YdBHOwS", "TnUUZ2ELhZytD28RyaEX2mWW0X", "N95", "x88QxZ2XVEltUSPssGjwLeARzs7qYdf0", "T8gtGJunXdUSumjdX3X9mxIBVL", "lBAIpAErMYY7sFwVqjboSux", "Abd"};
    public final float A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final List<byte[]> A04;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 9
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static C0411Hz A00(C0394Hh c0394Hh) throws C02129d {
        try {
            c0394Hh.A0Z(4);
            int r5 = (c0394Hh.A0E() & 3) + 1;
            if (r5 == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int r3 = c0394Hh.A0E() & 31;
            for (int r1 = 0; r1 < r3; r1++) {
                arrayList.add(A03(c0394Hh));
            }
            int r2 = c0394Hh.A0E();
            for (int r4 = 0; r4 < r2; r4++) {
                arrayList.add(A03(c0394Hh));
            }
            int r6 = -1;
            int r7 = -1;
            float f = 1.0f;
            if (r3 > 0) {
                C0389Hc c0389HcA06 = C0390Hd.A06((byte[]) arrayList.get(0), r5, ((byte[]) arrayList.get(0)).length);
                r6 = c0389HcA06.A06;
                r7 = c0389HcA06.A02;
                f = c0389HcA06.A00;
            } else {
                String[] strArr = A06;
                if (strArr[3].length() != strArr[7].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A06;
                strArr2[2] = "uBIRbiuvHYy0oHv2RJvgJqXQ4A";
                strArr2[5] = "sPpQgCzWXqIb9lVIC566YsDxxs";
            }
            return new C0411Hz(arrayList, r5, r6, r7, f);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new C02129d(A01(0, 24, 65), e);
        }
    }

    public static String A01(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 108);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A05 = new byte[]{-14, 31, 31, 28, 31, -51, 29, 14, 31, 32, 22, 27, 20, -51, -18, 3, -16, -51, 16, 28, 27, 19, 22, 20};
    }

    static {
        A02();
    }

    public C0411Hz(List<byte[]> initializationData, int r2, int r3, int r4, float f) {
        this.A04 = initializationData;
        this.A02 = r2;
        this.A03 = r3;
        this.A01 = r4;
        this.A00 = f;
    }

    public static byte[] A03(C0394Hh c0394Hh) {
        int r2 = c0394Hh.A0I();
        int offset = c0394Hh.A06();
        c0394Hh.A0Z(r2);
        return HM.A08(c0394Hh.A00, offset, r2);
    }
}
