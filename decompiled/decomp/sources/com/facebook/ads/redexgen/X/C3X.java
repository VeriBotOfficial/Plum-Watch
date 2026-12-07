package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3X, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3X {
    public static byte[] A00;
    public static final C3W A01;

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 64);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{115, 114, 82, 121, 111, 104, 121, 120, 76, 110, 121, 79, 127, 110, 115, 112, 112, 6, 7, 39, 12, 26, 29, 12, 13, 58, 10, 27, 6, 5, 5, 119, 118, 86, 125, 107, 108, 125, 124, 75, 123, 106, 119, 116, 116, 89, 123, 123, 125, 104, 108, 125, 124, 126, 127, 66, 101, 126, 97, 95, 116, 98, 101, 116, 117, 66, 114, 99, 126, 125, 125};
    }

    static {
        A01();
        if (Build.VERSION.SDK_INT >= 21) {
            A01 = new EL();
        } else if (Build.VERSION.SDK_INT >= 19) {
            A01 = new ZL();
        } else {
            A01 = new C3W();
        }
    }

    public static void A02(ViewParent viewParent, View view, int r3) {
        if (viewParent instanceof ZQ) {
            throw new NullPointerException(A00(53, 18, 81));
        }
        if (r3 == 0) {
            A01.A03(viewParent, view);
        }
    }

    public static void A03(ViewParent viewParent, View view, int r3, int r4, int r5, int r6, int r7) {
        if (viewParent instanceof ZQ) {
            throw new NullPointerException(A00(17, 14, 41));
        }
        if (r7 == 0) {
            A01.A04(viewParent, view, r3, r4, r5, r6);
        }
    }

    public static void A04(ViewParent viewParent, View view, int r3, int r4, int[] r5, int r6) {
        if (viewParent instanceof ZQ) {
            throw new NullPointerException(A00(0, 17, 92));
        }
        if (r6 == 0) {
            A01.A05(viewParent, view, r3, r4, r5);
        }
    }

    public static void A05(ViewParent viewParent, View view, View view2, int r4, int r5) {
        if (viewParent instanceof ZQ) {
            throw new NullPointerException(A00(31, 22, 88));
        }
        if (r5 == 0) {
            A01.A06(viewParent, view, view2, r4);
        }
    }

    public static boolean A06(ViewParent viewParent, View view, float f, float f2) {
        return A01.A07(viewParent, view, f, f2);
    }

    public static boolean A07(ViewParent viewParent, View view, float f, float f2, boolean z) {
        return A01.A08(viewParent, view, f, f2, z);
    }

    public static boolean A08(ViewParent viewParent, View view, View view2, int r4, int r5) {
        if (viewParent instanceof ZQ) {
            return ((ZQ) viewParent).onStartNestedScroll(view, view2, r4, r5);
        }
        if (r5 == 0) {
            return A01.A09(viewParent, view, view2, r4);
        }
        return false;
    }
}
