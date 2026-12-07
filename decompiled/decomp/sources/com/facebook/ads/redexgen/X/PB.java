package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class PB extends LinearLayout {
    public static final int A04 = (int) (C0477Ku.A02 * 32.0f);
    public static final int A05 = (int) (C0477Ku.A02 * 8.0f);
    public TextView A00;
    public TextView A01;
    public Ni A02;
    public final YA A03;

    public PB(YA ya) {
        super(ya);
        this.A03 = ya;
        A00(ya);
    }

    private final void A00(YA ya) {
        setGravity(16);
        Ni ni = new Ni(ya);
        this.A02 = ni;
        ni.setFullCircleCorners(true);
        int r0 = A04;
        LinearLayout.LayoutParams pageImageViewParams = new LinearLayout.LayoutParams(r0, r0);
        pageImageViewParams.setMargins(0, 0, A05, 0);
        addView(this.A02, pageImageViewParams);
        LinearLayout pageInfoView = new LinearLayout(ya);
        pageInfoView.setOrientation(1);
        this.A00 = new TextView(ya);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        LV.A0X(this.A00, true, 16);
        this.A00.setEllipsize(TextUtils.TruncateAt.END);
        this.A00.setSingleLine(true);
        TextView textView = new TextView(ya);
        this.A01 = textView;
        LV.A0X(textView, false, 14);
        pageInfoView.addView(this.A00);
        pageInfoView.addView(this.A01);
        addView(pageInfoView, layoutParams);
    }

    public final void A01() {
        this.A02.setImageBitmap(null);
        this.A00.setText("");
        this.A01.setText("");
    }

    public final void A02(int r2, int r3) {
        this.A00.setTextColor(r2);
        this.A01.setTextColor(r3);
    }

    public void setPageDetails(C1X c1x) {
        T8 t8 = new T8(this.A02, this.A03);
        int r0 = A04;
        t8.A05(r0, r0);
        t8.A07(c1x.A01());
        this.A00.setText(c1x.A02());
        this.A01.setText(c1x.A03());
    }
}
