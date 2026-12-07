package com.facebook.ads.redexgen.X;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.widget.TextView;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.internal.api.NativeAdViewAttributesApi;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class J6 implements NativeAdViewAttributesApi {
    public static final int A08 = (int) (C0477Ku.A02 * 4.0f);
    public static final int A07 = (int) (C0477Ku.A02 * 1.0f);
    public Typeface A06 = Typeface.create(Typeface.SANS_SERIF, 0);
    public int A00 = -1;
    public int A04 = -14868183;
    public int A05 = -10393744;
    public int A01 = -1;
    public int A03 = -12420889;
    public int A02 = -12420889;

    public final int A00() {
        return this.A00;
    }

    public final int A01() {
        return this.A01;
    }

    public final int A02() {
        return this.A02;
    }

    public final int A03() {
        return this.A03;
    }

    public final int A04(float f) {
        int r3 = this.A01;
        return C00522d.A02(((-16777216) & r3) | ((r3 ^ (-1)) & 16777215), r3, f);
    }

    public final void A05(TextView textView) {
        textView.setTextSize(2, 14.0f);
        textView.setTypeface(this.A06, 1);
        textView.setGravity(17);
        GradientDrawable buttonBackgroundPressed = new GradientDrawable();
        buttonBackgroundPressed.setColor(this.A01);
        int r3 = A08;
        buttonBackgroundPressed.setCornerRadius(r3);
        int r2 = A07;
        buttonBackgroundPressed.setStroke(r2, this.A02);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(this.A03);
        gradientDrawable.setCornerRadius(r3);
        gradientDrawable.setStroke(r2, this.A02);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawable);
        stateListDrawable.addState(new int[0], buttonBackgroundPressed);
        LV.A0S(textView, stateListDrawable);
        textView.setTextColor(new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[0]}, new int[]{this.A01, this.A03}));
    }

    public final void A06(TextView textView) {
        textView.setTextColor(this.A05);
        textView.setTextSize(14.0f);
        textView.setTypeface(this.A06);
        textView.setEllipsize(TextUtils.TruncateAt.END);
    }

    public final void A07(TextView textView) {
        textView.setTextColor(this.A04);
        textView.setTextSize(16.0f);
        textView.setTypeface(this.A06, 1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
    }

    public final void A08(TextView textView) {
        textView.setTextColor(this.A04);
        textView.setTextSize(16.0f);
        textView.setTypeface(this.A06, 1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
    }

    public final void A09(AdOptionsView adOptionsView, int r3) {
        adOptionsView.setIconColor(this.A04);
        adOptionsView.setIconSizeDp(r3);
    }

    public final void setBackgroundColor(int r1) {
        this.A00 = r1;
    }

    public final void setCTABackgroundColor(int r1) {
        this.A01 = r1;
    }

    public final void setCTABorderColor(int r1) {
        this.A02 = r1;
    }

    public final void setCTATextColor(int r1) {
        this.A03 = r1;
    }

    public final void setPrimaryTextColor(int r1) {
        this.A04 = r1;
    }

    public final void setSecondaryTextColor(int r1) {
        this.A05 = r1;
    }

    public final void setTypeface(Typeface typeface) {
        this.A06 = typeface;
    }
}
