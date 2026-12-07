package com.facebook.ads.redexgen.X;

import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.LinearInterpolator;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class NY extends View {
    public static byte[] A09;
    public static String[] A0A = {"Nbc6Jmo5XxwoSf0WsC4pNUwvbxxmeuzU", "Es2t6BS2", "WUgCzt6qD3CB9cjx4HsVq0Jqaz41VBuo", "hkZRo5NTzxOFCAK6tj2hPIlun6a", "TTjuir0T4YhatH37Odlm7BF", "mNho4RFDELoa", "9llBB27OMv3OwRnb05oM", "XnRgJ28VorNH"};
    public static final int A0B;
    public float A00;
    public ObjectAnimator A01;
    public Bitmap A02;
    public final float A03;
    public final Paint A04;
    public final Paint A05;
    public final Paint A06;
    public final RectF A07;
    public final RectF A08;

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A09, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 80);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A09 = new byte[]{0, 2, 31, 23, 2, 21, 3, 3};
    }

    static {
        A01();
        A0B = (int) (C0477Ku.A02 * 5.0f);
    }

    public NY(YA ya) {
        super(ya);
        float f = Resources.getSystem().getDisplayMetrics().density * 3.0f;
        this.A03 = f;
        this.A00 = 0.0f;
        this.A01 = null;
        this.A07 = new RectF();
        this.A08 = new RectF();
        Paint paint = new Paint(1);
        this.A04 = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(f);
        Paint paint2 = new Paint(1);
        this.A05 = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(f);
        this.A06 = new Paint(1);
    }

    public final void A02(int r5, int r6, int r7) {
        this.A04.setColor(r5);
        this.A05.setColor(r6);
        this.A06.setColorFilter(new PorterDuffColorFilter(C00522d.A01(r6, r7), PorterDuff.Mode.SRC_ATOP));
    }

    @Override // android.view.View
    public final void clearAnimation() {
        ObjectAnimator objectAnimator = this.A01;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            if (A0A[4].length() == 15) {
                throw new RuntimeException();
            }
            A0A[0] = "vMfsJaJNlQJ6eTU2cMKDLU2YSzRmfzEH";
            this.A01 = null;
        }
    }

    public float getProgress() {
        return this.A00;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawArc(this.A07, 0.0f, 360.0f, false, this.A04);
        canvas.drawArc(this.A07, -90.0f, ((100.0f - this.A00) * 360.0f) / 100.0f, false, this.A05);
        Bitmap bitmap = this.A02;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, new Rect(0, 0, this.A02.getWidth(), this.A02.getHeight()), this.A08, this.A06);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int r9, int r10) {
        int r7 = Math.min(getDefaultSize(getSuggestedMinimumHeight(), r10), getDefaultSize(getSuggestedMinimumWidth(), r9));
        setMeasuredDimension(r7, r7);
        RectF rectF = this.A07;
        float f = (this.A03 / 2.0f) + 0.0f;
        int min = getPaddingLeft();
        float f2 = f + min;
        float f3 = (this.A03 / 2.0f) + 0.0f;
        int min2 = getPaddingTop();
        float f4 = f3 + min2;
        float f5 = r7 - (this.A03 / 2.0f);
        int min3 = getPaddingRight();
        float f6 = f5 - min3;
        float f7 = r7 - (this.A03 / 2.0f);
        int min4 = getPaddingBottom();
        rectF.set(f2, f4, f6, f7 - min4);
        RectF rectF2 = this.A08;
        float f8 = this.A07.left;
        int r4 = A0B;
        rectF2.set(f8 + r4, this.A07.top + r4, this.A07.right - r4, this.A07.bottom - r4);
    }

    public void setImage(EnumC0486Ld enumC0486Ld) {
        this.A02 = enumC0486Ld == null ? null : C0487Le.A01(enumC0486Ld);
        invalidate();
    }

    public void setProgress(float f) {
        this.A00 = Math.min(f, 100.0f);
        postInvalidate();
    }

    public void setProgressWithAnimation(float f) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, A00(0, 8, 32), f);
        this.A01 = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(400L);
        this.A01.setInterpolator(new LinearInterpolator());
        this.A01.start();
    }
}
