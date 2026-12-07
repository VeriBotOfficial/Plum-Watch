package com.facebook.ads.redexgen.X;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebViewClient;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class SW extends NB {
    public static byte[] A01;
    public final /* synthetic */ C0565Oh A00;

    static {
        A04();
    }

    public static String A03(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 114);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A01 = new byte[]{5, 24, 15, 0, 12, 8, 2, 62, 18, 5, 10, 62, 13, 0, 24, 4, 19, 62, 2, 14, 15, 21, 4, 15, 21, 62, 9, 4, 8, 6, 9, 21, 12, 17, 6, 9, 5, 1, 11, 55, 27, 12, 3, 55, 4, 9, 17, 13, 26, 55, 11, 7, 6, 28, 13, 6, 28, 55, 31, 1, 12, 28, 0};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    public final void onMeasure(int r12, int r13) {
        int dynamicWebViewWidth = getDynamicWebViewWidth();
        int dynamicWebViewHeight = getDynamicWebViewHeight();
        if (dynamicWebViewWidth <= 0 || dynamicWebViewHeight <= 0) {
            super.onMeasure(r12, r13);
            return;
        }
        float f = dynamicWebViewWidth / dynamicWebViewHeight;
        int mode = View.MeasureSpec.getMode(r12);
        int mode2 = View.MeasureSpec.getMode(r13);
        boolean z = mode != 1073741824;
        boolean z2 = mode2 != 1073741824;
        int width = getResources().getDisplayMetrics().widthPixels;
        int height = getResources().getDisplayMetrics().heightPixels;
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null) {
            height = Integer.MAX_VALUE;
            width = viewGroup.getWidth() != 0 ? viewGroup.getWidth() : Integer.MAX_VALUE;
            if (viewGroup.getHeight() != 0) {
                height = viewGroup.getHeight();
            }
        }
        int r8 = A01(dynamicWebViewWidth, width, r12);
        int r7 = A01(dynamicWebViewHeight, height, r13);
        if ((z2 || z) && Math.abs((r8 / r7) - f) > 1.0E-7d) {
            boolean z3 = false;
            if (z2) {
                r7 = (int) (r8 / f);
                z3 = true;
            }
            if (!z3 && z) {
                r8 = (int) (r7 * f);
            }
        }
        setMeasuredDimension(r8, r7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SW(C0565Oh c0565Oh, YA ya) {
        super(ya);
        this.A00 = c0565Oh;
        getSettings().setAllowFileAccess(true);
        setBackgroundColor(0);
    }

    private int A01(int r3, int r4, int r5) {
        int specMode = View.MeasureSpec.getMode(r5);
        int result = View.MeasureSpec.getSize(r5);
        switch (specMode) {
            case Integer.MIN_VALUE:
                return Math.min(Math.min(r3, result), r4);
            case 0:
                return Math.min(r3, r4);
            case 1073741824:
                return result;
            default:
                return r3;
        }
    }

    @Override // com.facebook.ads.redexgen.X.NB
    public final WebChromeClient A0D() {
        return new C0560Oc(this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.NB
    public final WebViewClient A0E() {
        return new C0561Od(this.A00);
    }

    private int getDynamicWebViewHeight() {
        return this.A00.A09.A0U().optInt(A03(0, 32, 19));
    }

    private int getDynamicWebViewWidth() {
        return this.A00.A09.A0U().optInt(A03(32, 31, 26));
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.A00.A02 != null) {
            this.A00.A02.ADB(this, motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }
}
