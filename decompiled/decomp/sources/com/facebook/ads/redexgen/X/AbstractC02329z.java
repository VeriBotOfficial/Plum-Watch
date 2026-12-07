package com.facebook.ads.redexgen.X;

import android.util.Pair;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9z, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC02329z {
    public static String[] A00 = {"PM7DSx0y0lrec1UT4WPnkT9xVE7xO4Q3", "BEgdeY8scYjWDgLVGs4ZUut3Hirr2MX3", "ZAPPhI63uMybzXuqxrZ5dKdt3S18BPE9", "MM2rXOZDxF7k2VlV9Dcr24aSmfbMyxXV", "eywYp4IUfN7s09w4sjk3CdaIEMxiykZ2", "eISkZjTp9yJ8vcJJgc2cD29HnvZjEHrc", "bxIeMq2jLgGDMU", "MX4WpiU2EnoJ87vmil9r758WOfjNIsLN"};
    public static final AbstractC02329z A01 = new XQ();

    public abstract int A00();

    public abstract int A01();

    public abstract int A04(Object obj);

    public abstract C02309x A0A(int r1, C02309x c02309x, boolean z);

    public abstract C02319y A0D(int r1, C02319y c02319y, boolean z, long j);

    public int A02(int r2, int r3, boolean z) {
        switch (r3) {
            case 0:
                if (r2 == A06(z)) {
                    return -1;
                }
                return r2 + 1;
            case 1:
                return r2;
            case 2:
                if (r2 == A06(z)) {
                    return A05(z);
                }
                return r2 + 1;
            default:
                throw new IllegalStateException();
        }
    }

    public final int A03(int r5, C02309x c02309x, C02319y c02319y, int r8, boolean z) {
        int r1 = A09(r5, c02309x).A00;
        int windowIndex = A0B(r1, c02319y).A01;
        if (windowIndex == r5) {
            int r3 = A02(r1, r8, z);
            if (A00[1].charAt(27) != 'r') {
                throw new RuntimeException();
            }
            A00[5] = "vHlQRfGLACzPc9SqhGGMQS9yx8mDrtQw";
            if (r3 == -1) {
                return -1;
            }
            C02319y c02319yA0B = A0B(r3, c02319y);
            int nextWindowIndex = A00[6].length();
            if (nextWindowIndex == 14) {
                A00[5] = "g3EvwHO3x67yk3ScCmOHXM9FC4inpbOU";
                int windowIndex2 = c02319yA0B.A00;
                return windowIndex2;
            }
            String[] strArr = A00;
            strArr[4] = "oJT8BcC7iC9ashzghnGVZpN5rOviRVye";
            strArr[3] = "BXJ5tQfk704SS2XTm0iOlKfvNFhc4WVf";
            int windowIndex3 = c02319yA0B.A00;
            return windowIndex3;
        }
        int windowIndex4 = r5 + 1;
        return windowIndex4;
    }

    public int A05(boolean z) {
        return A0E() ? -1 : 0;
    }

    public int A06(boolean z) {
        if (A0E()) {
            return -1;
        }
        return A01() - 1;
    }

    public final Pair<Integer, Long> A07(C02319y c02319y, C02309x c02309x, int r11, long j) {
        return A08(c02319y, c02309x, r11, j, 0L);
    }

    public final Pair<Integer, Long> A08(C02319y c02319y, C02309x c02309x, int r20, long j, long j2) {
        HI.A00(r20, 0, A01());
        A0D(r20, c02319y, false, j2);
        if (j == -9223372036854775807L) {
            j = c02319y.A01();
            if (A00[5].charAt(22) != '9') {
                throw new RuntimeException();
            }
            A00[0] = "jYNh2aRlntxjcST03zipQODHWrcZ3Q9N";
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int r4 = c02319y.A00;
        long jA03 = c02319y.A03() + j;
        long jA07 = A09(r4, c02309x).A07();
        while (jA07 != -9223372036854775807L && jA03 >= jA07) {
            int r6 = c02319y.A01;
            if (A00[1].charAt(27) == 'r') {
                String[] strArr = A00;
                strArr[7] = "IuvzXoPM3cIs3JU7ThgGmV6LQ39mYtz4";
                strArr[2] = "DGRaGmTIVAXEwTC12jYPgBDTgoVWDlIc";
                if (r4 >= r6) {
                    break;
                }
                jA03 -= jA07;
                r4++;
                jA07 = A09(r4, c02309x).A07();
            } else {
                throw new RuntimeException();
            }
        }
        return Pair.create(Integer.valueOf(r4), Long.valueOf(jA03));
    }

    public final C02309x A09(int r2, C02309x c02309x) {
        return A0A(r2, c02309x, false);
    }

    public final C02319y A0B(int r2, C02319y c02319y) {
        return A0C(r2, c02319y, false);
    }

    public final C02319y A0C(int r7, C02319y c02319y, boolean z) {
        return A0D(r7, c02319y, z, 0L);
    }

    public final boolean A0E() {
        return A01() == 0;
    }

    public final boolean A0F(int r3, C02309x c02309x, C02319y c02319y, int r6, boolean z) {
        return A03(r3, c02309x, c02319y, r6, z) == -1;
    }
}
