package com.facebook.ads.redexgen.X;

import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class MQ extends RelativeLayout {
    public static final int A06;
    public static final int A07;
    public static final int A08;
    public static final int A09;
    public static final int A0A;
    public static final int A0B;
    public static final int A0C;
    public static final int A0D;
    public static final int A0E;
    public static final int A0F;
    public final int A00;
    public final int A01;
    public final C2G A02;
    public final YA A03;
    public final MT A04;
    public final boolean A05;

    static {
        int r2 = (int) (C0477Ku.A02 * 16.0f);
        A09 = r2;
        A0A = (int) (C0477Ku.A02 * 8.0f);
        A0D = (int) (C0477Ku.A02 * 44.0f);
        int r0 = (int) (C0477Ku.A02 * 10.0f);
        A08 = r0;
        A07 = r2 - r0;
        A0E = (int) (C0477Ku.A02 * 75.0f);
        A0B = (int) (C0477Ku.A02 * 25.0f);
        A0F = (int) (C0477Ku.A02 * 45.0f);
        A0C = (int) (C0477Ku.A02 * 15.0f);
        A06 = (int) (C0477Ku.A02 * 16.0f);
    }

    public MQ(MP mp) {
        super(mp.A0C);
        YA ya = mp.A0C;
        this.A03 = ya;
        this.A02 = C2H.A00(ya.A01());
        this.A04 = mp.A02;
        this.A01 = mp.A0B ? A0E : A0F;
        this.A00 = mp.A0B ? A0B : A0C;
        this.A05 = mp.A07;
        setFocusable(true);
        View viewA01 = A01(mp);
        View viewA00 = A00(mp);
        View footerView = getFooterView();
        LV.A0K(viewA01);
        LV.A0K(viewA00);
        LV.A0K(footerView);
        RelativeLayout.LayoutParams footerParams = new RelativeLayout.LayoutParams(-1, -2);
        footerParams.addRule(10);
        RelativeLayout.LayoutParams headerParams = new RelativeLayout.LayoutParams(-1, -1);
        headerParams.addRule(13);
        headerParams.addRule(3, viewA01.getId());
        headerParams.addRule(2, footerView.getId());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        int r0 = A09;
        layoutParams.setMargins(r0, 0, r0, r0);
        addView(viewA01, footerParams);
        addView(viewA00, headerParams);
        addView(footerView, layoutParams);
        footerView.setVisibility(mp.A08 ? 0 : 8);
    }

    public /* synthetic */ MQ(MP mp, MN mn) {
        this(mp);
    }

    private View A00(MP mp) {
        ImageView imageView = new ImageView(getContext());
        int r0 = this.A00;
        imageView.setPadding(r0, r0, r0, r0);
        imageView.setImageBitmap(C0487Le.A01(mp.A01));
        imageView.setColorFilter(-1);
        int r1 = this.A01;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(r1, r1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(mp.A00);
        LV.A0S(imageView, gradientDrawable);
        layoutParams.gravity = 17;
        int r6 = A09;
        layoutParams.setMargins(r6, 0, r6, r6);
        TextView textView = new TextView(getContext());
        LV.A0X(textView, true, 20);
        textView.setTextColor(-14934495);
        textView.setText(mp.A06);
        textView.setGravity(17);
        LinearLayout.LayoutParams iconParams = new LinearLayout.LayoutParams(-1, -2);
        iconParams.setMargins(r6, 0, r6, r6);
        TextView textView2 = new TextView(getContext());
        LV.A0X(textView2, false, 16);
        textView2.setTextColor(-10459280);
        textView2.setText(mp.A05);
        textView2.setGravity(17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.setMargins(r6, 0, r6, r6);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.addView(imageView, layoutParams);
        linearLayout.addView(textView, iconParams);
        linearLayout.addView(textView2, layoutParams2);
        if (mp.A09) {
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(17);
            if (!TextUtils.isEmpty(mp.A04)) {
                Ni ni = new Ni(this.A03);
                int r3 = A0F;
                LinearLayout.LayoutParams subtitleParams = new LinearLayout.LayoutParams(r3, r3);
                subtitleParams.setMargins(0, 0, A0A, 0);
                ni.setFullCircleCorners(true);
                new T8(ni, this.A03).A05(r3, r3).A07(mp.A04);
                linearLayout2.addView(ni, subtitleParams);
            }
            MV mv = new MV(this.A03);
            mv.setData(mp.A03, EnumC0486Ld.CHECKMARK);
            mv.setSelected(true);
            linearLayout2.addView(mv, new LinearLayout.LayoutParams(-2, -2));
            linearLayout.addView(linearLayout2);
        }
        return linearLayout;
    }

    private View A01(MP mp) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        if (mp.A0A) {
            ImageView imageView = new ImageView(getContext());
            int r0 = A08;
            imageView.setPadding(r0, r0, r0, r0);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageView.setImageBitmap(C0487Le.A01(EnumC0486Ld.CROSS));
            imageView.setOnClickListener(new MN(this));
            int r1 = A0D;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(r1, r1);
            int r2 = A07;
            layoutParams.setMargins(r2, r2, r2, r2);
            linearLayout.addView(imageView, layoutParams);
        }
        return linearLayout;
    }

    private View getFooterView() {
        ImageView imageView = new ImageView(getContext());
        imageView.setImageBitmap(C0487Le.A01(EnumC0486Ld.SETTINGS));
        imageView.setColorFilter(-13272859);
        int r0 = A06;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(r0, r0);
        layoutParams.gravity = 17;
        TextView managePrefsText = new TextView(getContext());
        LV.A0X(managePrefsText, false, 16);
        managePrefsText.setTextColor(-13272859);
        int r1 = A0A;
        managePrefsText.setPadding(r1, r1, r1, r1);
        managePrefsText.setText(this.A02.A0J());
        LinearLayout.LayoutParams settingsIconParams = new LinearLayout.LayoutParams(-2, -2);
        settingsIconParams.gravity = 17;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setOnClickListener(new MO(this));
        linearLayout.addView(imageView, layoutParams);
        linearLayout.addView(managePrefsText, settingsIconParams);
        return linearLayout;
    }
}
