package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class ZB extends AbstractC01104p {
    public static byte[] A06;
    public PointF A02;
    public final float A03;
    public final LinearInterpolator A05 = new LinearInterpolator();
    public final DecelerateInterpolator A04 = new DecelerateInterpolator();
    public int A00 = 0;
    public int A01 = 0;

    static {
        A06();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private final int A03(View view, int r10) {
        AbstractC00994c abstractC00994cA08 = A08();
        if (abstractC00994cA08 == null || !abstractC00994cA08.A25()) {
            return 0;
        }
        C01004d c01004d = (C01004d) view.getLayoutParams();
        return A0N(abstractC00994cA08.A0o(view) - c01004d.topMargin, abstractC00994cA08.A0j(view) + c01004d.bottomMargin, abstractC00994cA08.A0g(), abstractC00994cA08.A0X() - abstractC00994cA08.A0d(), r10);
    }

    public static String A04(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 35);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A06 = new byte[]{41, 12, 11, 0, 4, 23, 54, 8, 10, 10, 17, 13, 54, 6, 23, 10, 9, 9, 0, 23, 21, 35, 57, 108, 63, 36, 35, 57, 32, 40, 108, 35, 58, 41, 62, 62, 37, 40, 41, 108, 47, 35, 33, 60, 57, 56, 41, 31, 47, 62, 35, 32, 32, 26, 41, 47, 56, 35, 62, 10, 35, 62, 28, 35, 63, 37, 56, 37, 35, 34, 108, 59, 36, 41, 34, 108, 56, 36, 41, 108, 0, 45, 53, 35, 57, 56, 1, 45, 34, 45, 43, 41, 62, 108, 40, 35, 41, 63, 108, 34, 35, 56, 108, 37, 33, 60, 32, 41, 33, 41, 34, 56, 108, 42, 55, 56, 41, 121, 41, 43, 60, 63, 60, 43, 60, 55, 58, 60, 121, 42, 49, 54, 44, 53, 61, 121, 59, 60, 121, 54, 55, 60, 121, 54, 63, 121, 45, 49, 60, 121, 58, 54, 55, 42, 45, 56, 55, 45, 42, 121, 61, 60, 63, 48, 55, 60, 61, 121, 48, 55, 121, 10, 52, 54, 54, 45, 49, 10, 58, 43, 54, 53, 53, 60, 43, 117, 121, 42, 45, 56, 43, 45, 48, 55, 62, 121, 46, 48, 45, 49, 121, 10, 23, 24, 9, 6};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public int A0O(View view, int r10) {
        AbstractC00994c abstractC00994cA08 = A08();
        if (abstractC00994cA08 == null || !abstractC00994cA08.A24()) {
            return 0;
        }
        C01004d c01004d = (C01004d) view.getLayoutParams();
        return A0N(abstractC00994cA08.A0k(view) - c01004d.leftMargin, abstractC00994cA08.A0n(view) + c01004d.rightMargin, abstractC00994cA08.A0e(), abstractC00994cA08.A0h() - abstractC00994cA08.A0f(), r10);
    }

    public ZB(Context context) {
        this.A03 = A0J(context.getResources().getDisplayMetrics());
    }

    private final int A00() {
        PointF pointF = this.A02;
        if (pointF == null || pointF.y == 0.0f) {
            return 0;
        }
        return this.A02.y > 0.0f ? 1 : -1;
    }

    private int A01(int r2, int r3) {
        int before = r2 - r3;
        if (r2 * before <= 0) {
            return 0;
        }
        return before;
    }

    private final void A07(C01084n c01084n) {
        PointF pointFA0P = A0P(A07());
        if (pointFA0P == null || (pointFA0P.x == 0.0f && pointFA0P.y == 0.0f)) {
            c01084n.A03(A07());
            A09();
            return;
        }
        A0B(pointFA0P);
        this.A02 = pointFA0P;
        this.A00 = (int) (pointFA0P.x * 10000.0f);
        this.A01 = (int) (pointFA0P.y * 10000.0f);
        int time = (int) (A0L(10000) * 1.2f);
        c01084n.A04((int) (this.A00 * 1.2f), (int) (this.A01 * 1.2f), time, this.A05);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC01104p
    public final void A0G() {
        this.A01 = 0;
        this.A00 = 0;
        this.A02 = null;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC01104p
    public final void A0H(int r3, int r4, C01124r c01124r, C01084n c01084n) {
        if (A06() == 0) {
            A09();
            return;
        }
        this.A00 = A01(this.A00, r3);
        int r1 = A01(this.A01, r4);
        this.A01 = r1;
        if (this.A00 == 0 && r1 == 0) {
            A07(c01084n);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC01104p
    public void A0I(View view, C01124r c01124r, C01084n c01084n) {
        int r5 = A0O(view, A0K());
        int dx = A00();
        int r4 = A03(view, dx);
        int dy = r5 * r5;
        int dx2 = r4 * r4;
        int time = A0M((int) Math.sqrt(dy + dx2));
        if (time > 0) {
            int distance = -r5;
            int dy2 = -r4;
            c01084n.A04(distance, dy2, time, this.A04);
        }
    }

    public float A0J(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    public int A0K() {
        PointF pointF = this.A02;
        if (pointF == null || pointF.x == 0.0f) {
            return 0;
        }
        return this.A02.x > 0.0f ? 1 : -1;
    }

    public int A0L(int r4) {
        return (int) Math.ceil(Math.abs(r4) * this.A03);
    }

    public final int A0M(int r5) {
        return (int) Math.ceil(((double) A0L(r5)) / 0.3356d);
    }

    public final int A0N(int r4, int r5, int r6, int r7, int r8) {
        switch (r8) {
            case -1:
                return r6 - r4;
            case 0:
                int r9 = r6 - r4;
                if (r9 > 0) {
                    return r9;
                }
                int r10 = r7 - r5;
                if (r10 < 0) {
                    return r10;
                }
                return 0;
            case 1:
                return r7 - r5;
            default:
                throw new IllegalArgumentException(A04(113, 93, 122));
        }
    }

    public PointF A0P(int r5) {
        Object objA08 = A08();
        if (objA08 instanceof InterfaceC01094o) {
            return ((InterfaceC01094o) objA08).A4L(r5);
        }
        Log.w(A04(0, 20, 70), A04(20, 93, 111) + InterfaceC01094o.class.getCanonicalName());
        return null;
    }
}
