package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class NI extends FrameLayout {
    public int A00;
    public int A01;
    public final ImageView A02;
    public final ImageView A03;

    public NI(YA ya) {
        super(ya);
        this.A03 = new ImageView(ya);
        this.A02 = new ImageView(ya);
        A00();
    }

    public NI(YA ya, AttributeSet attributeSet) {
        super(ya, attributeSet);
        this.A03 = new ImageView(ya, attributeSet);
        this.A02 = new ImageView(ya, attributeSet);
        A00();
    }

    public NI(YA ya, AttributeSet attributeSet, int r4) {
        super(ya, attributeSet, r4);
        this.A03 = new ImageView(ya, attributeSet, r4);
        this.A02 = new ImageView(ya, attributeSet, r4);
        A00();
    }

    public NI(YA ya, AttributeSet attributeSet, int r4, int r5) {
        super(ya, attributeSet, r4, r5);
        this.A03 = new ImageView(ya, attributeSet, r4, r5);
        this.A02 = new ImageView(ya, attributeSet, r4, r5);
        A00();
    }

    private void A00() {
        addView(this.A02, new FrameLayout.LayoutParams(-1, -1));
        addView(this.A03, new FrameLayout.LayoutParams(-2, -2));
        EnumC0482Kz.A04(this.A03, EnumC0482Kz.A0A);
        setId(LV.A00());
    }

    public ImageView getBodyImageView() {
        return this.A03;
    }

    public int getImageHeight() {
        return this.A00;
    }

    public int getImageWidth() {
        return this.A01;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int r11, int r12, int r13, int r14) {
        int r5;
        int r0 = this.A01;
        if (r0 <= 0 || (r5 = this.A00) <= 0) {
            super.onLayout(z, r11, r12, r13, r14);
            return;
        }
        int r4 = r13 - r11;
        int r3 = r14 - r12;
        float fMin = Math.min(r4 / r0, r3 / r5);
        int r1 = (int) (this.A01 * fMin);
        int blurBorderViewWidth = (int) (this.A00 * fMin);
        this.A02.layout(r11, r12, r13, r14);
        int expectedImageWidth = (r4 / 2) + r11;
        int r6 = (r3 / 2) + r12;
        this.A03.layout(expectedImageWidth - (r1 / 2), r6 - (blurBorderViewWidth / 2), (r1 / 2) + expectedImageWidth, r6 + (blurBorderViewWidth / 2));
        this.A02.setVisibility(0);
    }

    public void setImage(Bitmap bitmap, Bitmap bitmap2) {
        if (bitmap2 != null) {
            LV.A0S(this.A02, new BitmapDrawable(getContext().getResources(), bitmap2));
        } else {
            LV.A0M(this.A02, 0);
        }
        if (bitmap != null) {
            this.A01 = bitmap.getWidth();
            this.A00 = bitmap.getHeight();
            this.A03.setImageBitmap(Bitmap.createBitmap(bitmap));
            return;
        }
        this.A03.setImageDrawable(null);
    }
}
