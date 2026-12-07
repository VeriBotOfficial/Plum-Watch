package com.facebook.ads.redexgen.X;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class K9 extends View {
    public static String[] A00 = {"kAVfBRgsuHAPyLthoP", "", "t17O26GbxI", "rw", "AAEx162laq7qeqX9thcQ", "HAXhrl7a7PCZ9u3oTFWkwwhVB4A5", "GFzV2eDHhD", "HOPUDh1leN9OTkJ3x1a"};
    public static final AtomicBoolean A01 = new AtomicBoolean();

    private final void A00() {
        super.onAttachedToWindow();
    }

    private final void A01() {
        super.onDetachedFromWindow();
    }

    private final void A02() {
        super.onFinishInflate();
    }

    private final void A03(int r1) {
        super.onWindowVisibilityChanged(r1);
    }

    private final void A04(int r1, int r2) {
        super.onMeasure(r1, r2);
    }

    private final void A05(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
    }

    private final void A06(Canvas canvas) {
        super.onDraw(canvas);
    }

    private void A07(Throwable th) {
        KF.A00().A9E(3303, th);
    }

    public static void A08(boolean z) {
        A01.set(z);
    }

    private final void A09(boolean z) {
        super.onWindowFocusChanged(z);
    }

    private final void A0A(boolean z, int r2, int r3, int r4, int r5) {
        super.onLayout(z, r2, r3, r4, r5);
    }

    private final void A0B(boolean z, int r2, Rect rect) {
        super.onFocusChanged(z, r2, rect);
    }

    private final boolean A0C() {
        return super.performClick();
    }

    private final boolean A0D(int r2, KeyEvent keyEvent) {
        return super.onKeyDown(r2, keyEvent);
    }

    private final boolean A0E(int r2, KeyEvent keyEvent) {
        return super.onKeyUp(r2, keyEvent);
    }

    private final boolean A0F(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    private final boolean A0G(MotionEvent motionEvent) {
        return super.onTrackballEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() throws Throwable {
        try {
            A00();
        } catch (Throwable th) {
            String[] strArr = A00;
            if (strArr[6].length() == strArr[1].length()) {
                Throwable t = new RuntimeException();
                throw t;
            }
            A00[7] = "rnq1MXg";
            if (A01.get()) {
                A07(th);
                super.onAttachedToWindow();
                return;
            }
            throw th;
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        try {
            A01();
        } catch (Throwable th) {
            if (A01.get()) {
                A07(th);
                super.onDetachedFromWindow();
                return;
            }
            throw th;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        try {
            A06(canvas);
        } catch (Throwable th) {
            if (A01.get()) {
                A07(th);
                super.onDraw(canvas);
                return;
            }
            throw th;
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        try {
            A02();
        } catch (Throwable th) {
            if (A01.get()) {
                A07(th);
                super.onFinishInflate();
                return;
            }
            throw th;
        }
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int r4, Rect rect) {
        try {
            A0B(z, r4, rect);
        } catch (Throwable th) {
            if (A01.get()) {
                A07(th);
                super.onFocusChanged(z, r4, rect);
                return;
            }
            throw th;
        }
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int r5, KeyEvent keyEvent) throws Throwable {
        try {
            return A0D(r5, keyEvent);
        } catch (Throwable th) {
            if (A01.get()) {
                A07(th);
                boolean zOnKeyDown = super.onKeyDown(r5, keyEvent);
                String[] strArr = A00;
                if (strArr[6].length() == strArr[1].length()) {
                    Throwable t = new RuntimeException();
                    throw t;
                }
                String[] strArr2 = A00;
                strArr2[6] = "5DVI70tdQk";
                strArr2[1] = "";
                return zOnKeyDown;
            }
            throw th;
        }
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int r3, KeyEvent keyEvent) {
        try {
            return A0E(r3, keyEvent);
        } catch (Throwable th) {
            if (A01.get()) {
                A07(th);
                return super.onKeyUp(r3, keyEvent);
            }
            throw th;
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int r4, int r5, int r6, int r7) {
        try {
            A0A(z, r4, r5, r6, r7);
        } catch (Throwable th) {
            if (A01.get()) {
                A07(th);
                super.onLayout(z, r4, r5, r6, r7);
                return;
            }
            throw th;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int r3, int r4) {
        try {
            A04(r3, r4);
        } catch (Throwable th) {
            if (A01.get()) {
                A07(th);
                super.onMeasure(r3, r4);
                return;
            }
            throw th;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int r3, int r4, int r5, int r6) {
        try {
            A05(r3, r4, r5, r6);
        } catch (Throwable th) {
            if (A01.get()) {
                A07(th);
                super.onSizeChanged(r3, r4, r5, r6);
                return;
            }
            throw th;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        try {
            return A0F(motionEvent);
        } catch (Throwable th) {
            if (A01.get()) {
                A07(th);
                return super.onTouchEvent(motionEvent);
            }
            throw th;
        }
    }

    @Override // android.view.View
    public final boolean onTrackballEvent(MotionEvent motionEvent) {
        try {
            return A0G(motionEvent);
        } catch (Throwable th) {
            if (A01.get()) {
                A07(th);
                return super.onTrackballEvent(motionEvent);
            }
            throw th;
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        try {
            A09(z);
        } catch (Throwable th) {
            if (A01.get()) {
                A07(th);
                if (A00[5].length() == 25) {
                    throw new RuntimeException();
                }
                A00[0] = "0jBFwaBL8FA97JJQoE8VdUJeS";
                super.onWindowFocusChanged(z);
                return;
            }
            throw th;
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int r4) {
        try {
            A03(r4);
        } catch (Throwable th) {
            if (A01.get()) {
                A07(th);
                if (A00[0].length() == 7) {
                    throw new RuntimeException();
                }
                A00[5] = "8Ha1wZjMuo1MUnpr2KcgLPpAJB";
                super.onWindowVisibilityChanged(r4);
                return;
            }
            throw th;
        }
    }

    @Override // android.view.View
    public final boolean performClick() throws Throwable {
        try {
            return A0C();
        } catch (Throwable th) {
            AtomicBoolean atomicBoolean = A01;
            if (A00[7].length() == 24) {
                Throwable t = new RuntimeException();
                throw t;
            }
            A00[7] = "LfZZ0wz91OrvOK";
            if (atomicBoolean.get()) {
                A07(th);
                return super.performClick();
            }
            throw th;
        }
    }
}
