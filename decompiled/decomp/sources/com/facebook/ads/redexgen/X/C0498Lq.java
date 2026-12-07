package com.facebook.ads.redexgen.X;

import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Lq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0498Lq extends LinearLayout {
    public static byte[] A04;
    public static final int A05;
    public static final int A06;
    public static final int A07;
    public static final int A08;
    public static final int A09;
    public final ImageView A00;
    public final ImageView A01;
    public final C2G A02;
    public final YA A03;

    public static String A02(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 91);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A04 = new byte[]{118, 83};
    }

    static {
        A03();
        A08 = (int) (C0477Ku.A02 * 50.0f);
        A05 = (int) (C0477Ku.A02 * 10.0f);
        A06 = (int) (C0477Ku.A02 * 20.0f);
        A09 = (int) (C0477Ku.A02 * 4.0f);
        A07 = (int) (C0477Ku.A02 * 12.0f);
    }

    public C0498Lq(YA ya, int r3) {
        super(ya);
        this.A03 = ya;
        this.A02 = C2H.A00(ya.A01());
        setOrientation(0);
        this.A00 = new ImageView(ya);
        this.A01 = new ImageView(ya);
        A04(r3);
    }

    private void A04(int r9) {
        EnumC0486Ld enumC0486Ld;
        A05(this.A00, EnumC0486Ld.AD_CHOICES_ICON);
        if (r9 == 2) {
            int r7 = A05;
            setPadding(r7, r7 / 3, r7, r7 / 3);
            TextView textView = new TextView(this.A03);
            textView.setText(A02(0, 2, 108));
            textView.setTextColor(-1);
            textView.setPadding(0, r7 / 2, r7 / 2, r7 / 2);
            LV.A0X(textView, true, 13);
            LinearLayout.LayoutParams textViewParams = new LinearLayout.LayoutParams(-2, -2);
            textViewParams.gravity = 16;
            addView(textView, textViewParams);
            int r0 = A07;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(r0, r0);
            layoutParams.gravity = 16;
            addView(this.A00, layoutParams);
            return;
        }
        int r1 = A05;
        setPadding(r1, r1, r1, r1);
        if (r9 == 1) {
            enumC0486Ld = EnumC0486Ld.AN_INFO_ICON;
        } else {
            enumC0486Ld = EnumC0486Ld.DEFAULT_INFO_ICON;
        }
        A05(this.A01, enumC0486Ld);
        int r3 = A06;
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(r3, r3);
        layoutParams2.gravity = 17;
        addView(this.A01, layoutParams2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(r3, r3);
        layoutParams3.setMargins(A09, 0, 0, 0);
        layoutParams3.gravity = 17;
        addView(this.A00, layoutParams3);
    }

    public static void A05(ImageView imageView, EnumC0486Ld enumC0486Ld) {
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageBitmap(C0487Le.A01(enumC0486Ld));
        imageView.setColorFilter(-1);
    }

    public void setAdDetails(C1X c1x, String str, C0424In c0424In, InterfaceC0501Lt interfaceC0501Lt) {
        setOnClickListener(new ViewOnClickListenerC0497Lp(this, c0424In, interfaceC0501Lt, str, c1x));
    }

    @Override // android.view.View
    public void setBackgroundColor(int r3) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(A08);
        gradientDrawable.setColor(r3);
        LV.A0S(this, gradientDrawable);
    }

    public void setIconColors(int r2) {
        this.A00.setColorFilter(r2);
        this.A01.setColorFilter(r2);
    }
}
