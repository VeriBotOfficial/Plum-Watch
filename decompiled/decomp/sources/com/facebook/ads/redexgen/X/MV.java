package com.facebook.ads.redexgen.X;

import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class MV extends LinearLayout {
    public boolean A00;
    public final ImageView A01;
    public final TextView A02;
    public static final int A04 = (int) (C0477Ku.A02 * 16.0f);
    public static final int A05 = (int) (C0477Ku.A02 * 12.0f);
    public static final int A06 = (int) (C0477Ku.A02 * 12.0f);
    public static final int A03 = (int) (C0477Ku.A02 * 16.0f);

    public MV(YA ya) {
        super(ya);
        this.A00 = false;
        setOrientation(0);
        int r1 = A04;
        int r0 = A05;
        setPadding(r1, r0, r1, r0);
        ImageView imageView = new ImageView(getContext());
        this.A01 = imageView;
        int r2 = A03;
        LinearLayout.LayoutParams textViewParams = new LinearLayout.LayoutParams(r2, r2);
        textViewParams.gravity = 17;
        TextView textView = new TextView(getContext());
        this.A02 = textView;
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        addView(imageView, textViewParams);
        addView(textView, layoutParams);
        A00();
    }

    private void A00() {
        int textColor;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(this.A00 ? -13272859 : -1315344);
        gradientDrawable.setCornerRadius(50.0f);
        LV.A0S(this, gradientDrawable);
        LV.A0X(this.A02, false, 14);
        if (this.A00) {
            textColor = -1;
        } else {
            textColor = -10459280;
        }
        this.A02.setTextColor(textColor);
        this.A01.setColorFilter(textColor);
    }

    public final void A01() {
        setSelected(!this.A00);
    }

    public void setData(String str, EnumC0486Ld enumC0486Ld) {
        this.A02.setText(str);
        if (enumC0486Ld != null) {
            this.A01.setImageBitmap(C0487Le.A01(enumC0486Ld));
            this.A01.setVisibility(0);
            this.A02.setPadding(A06, 0, 0, 0);
        } else {
            this.A01.setVisibility(8);
            this.A02.setPadding(0, 0, 0, 0);
        }
        A00();
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        this.A00 = z;
        A00();
    }
}
