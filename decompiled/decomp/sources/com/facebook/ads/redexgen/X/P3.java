package com.facebook.ads.redexgen.X;

import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class P3 extends LinearLayout {
    public LinearLayout A00;
    public final int A01;
    public final YA A02;
    public final Ni A03;
    public final C0546No A04;
    public static final int A07 = (int) (C0477Ku.A02 * 16.0f);
    public static final int A08 = (int) (C0477Ku.A02 * 16.0f);
    public static final int A06 = (int) (C0477Ku.A02 * 8.0f);
    public static final int A05 = (int) (C0477Ku.A02 * 72.0f);

    public P3(P1 p1) {
        super(p1.A06);
        YA ya = p1.A06;
        this.A02 = ya;
        this.A03 = new Ni(ya);
        this.A04 = new C0546No(ya, p1.A01, true, false, true);
        this.A01 = p1.A00;
        A03(p1);
    }

    public /* synthetic */ P3(P1 p1, S8 s8) {
        this(p1);
    }

    private void A00() {
        A01(this.A03, 150);
        A01(this.A04, 170);
        LinearLayout linearLayout = this.A00;
        if (linearLayout != null) {
            A01(linearLayout, 190);
        }
    }

    private void A01(View view, int r5) {
        view.setTranslationY(r5);
        view.setScaleY(0.75f);
        view.setScaleX(0.75f);
        view.animate().translationYBy(-r5).scaleX(1.0f).scaleY(1.0f).setDuration(300L).setInterpolator(new DecelerateInterpolator(2.0f));
    }

    private void A02(P1 p1) {
        if (!TextUtils.isEmpty(p1.A03)) {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.A00 = linearLayout;
            linearLayout.setGravity(17);
            LinearLayout linearLayout2 = this.A00;
            int r7 = A08;
            linearLayout2.setPadding(r7, r7 / 2, r7, r7 / 2);
            LinearLayout.LayoutParams informativeTextViewParams = new LinearLayout.LayoutParams(-2, -2);
            informativeTextViewParams.setMargins(0, r7 / 2, 0, 0);
            TextView textView = new TextView(getContext());
            textView.setTextColor(-1);
            LV.A0X(textView, false, 16);
            textView.setText(p1.A03);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            ImageView imageView = new ImageView(getContext());
            new T8(imageView, this.A02).A04().A07(p1.A02);
            int r0 = A07;
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(r0, r0);
            layoutParams2.setMargins(0, 0, r7 / 2, 0);
            this.A00.addView(imageView, layoutParams2);
            this.A00.addView(textView, layoutParams);
            GradientDrawable bgDrawable = new GradientDrawable();
            bgDrawable.setCornerRadius(100.0f);
            bgDrawable.setColor(469762047);
            LV.A0S(this.A00, bgDrawable);
            addView(this.A00, informativeTextViewParams);
        }
    }

    private void A03(P1 p1) {
        LV.A0M(this.A03, 0);
        this.A03.setRadius(50);
        if (p1.A04.A00() == C1I.A05) {
            this.A03.setFullCircleCorners(true);
        } else {
            this.A03.setRadius(A06);
        }
        new T8(this.A03, this.A02).A04().A07(p1.A05.A01());
        this.A04.A03(p1.A04.A06(), p1.A05.A03(), null, false, true);
        this.A04.getDescriptionTextView().setAlpha(0.8f);
        this.A04.setAlignment(17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int r1 = A08;
        layoutParams.setMargins(0, r1, 0, r1 / 2);
        View view = this.A03;
        int r2 = A05;
        ViewGroup.LayoutParams titleAndDescriptionParams = new LinearLayout.LayoutParams(r2, r2);
        addView(view, titleAndDescriptionParams);
        addView(this.A04, layoutParams);
        A02(p1);
        LV.A0M(this, -14473425);
        setGravity(17);
        setOrientation(1);
    }

    public final void A04(P2 p2) {
        A00();
        postDelayed(new S8(this, p2), this.A01);
    }
}
