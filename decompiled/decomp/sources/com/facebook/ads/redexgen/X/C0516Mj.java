package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0516Mj extends LinearLayout {
    public static final int A03 = (int) (C0477Ku.A02 * 40.0f);
    public static final int A04 = (int) (C0477Ku.A02 * 20.0f);
    public static final int A05 = (int) (C0477Ku.A02 * 10.0f);
    public final C2K A00;
    public final YA A01;
    public final MT A02;

    public C0516Mj(YA ya, C2K c2k, MT mt, EnumC0486Ld enumC0486Ld) {
        this(ya, c2k, mt, null, enumC0486Ld);
    }

    public C0516Mj(YA ya, C2K c2k, MT mt, String str, EnumC0486Ld enumC0486Ld) {
        super(ya);
        this.A01 = ya;
        this.A00 = c2k;
        this.A02 = mt;
        setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        if (!TextUtils.isEmpty(str)) {
            View viewA01 = A01(str);
            viewA01.setPadding(0, 0, 0, 0);
            View view = new View(getContext());
            view.setLayoutParams(new LinearLayout.LayoutParams(-1, 1));
            LV.A0M(view, -10459280);
            addView(viewA01, layoutParams);
            addView(view);
        }
        if (!TextUtils.isEmpty(c2k.A03())) {
            View viewA00 = A00(enumC0486Ld, c2k.A03());
            int r0 = A05;
            viewA00.setPadding(0, r0, 0, r0);
            addView(viewA00, layoutParams);
        }
        C0522Mp c0522MpA03 = A03();
        c0522MpA03.setPadding(0, A05, 0, 0);
        addView(c0522MpA03, layoutParams);
    }

    private View A00(EnumC0486Ld enumC0486Ld, String str) {
        ImageView imageView = new ImageView(getContext());
        imageView.setColorFilter(-10459280);
        int r0 = A04;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(r0, r0);
        layoutParams.gravity = 16;
        imageView.setImageBitmap(C0487Le.A01(enumC0486Ld));
        TextView textView = new TextView(getContext());
        LV.A0X(textView, true, 14);
        textView.setTextColor(-10459280);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        textView.setText(str);
        textView.setPadding(A05, 0, 0, 0);
        textView.setFocusable(true);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.addView(imageView, layoutParams);
        linearLayout.addView(textView, layoutParams2);
        return linearLayout;
    }

    private View A01(String str) {
        ImageView imageView = new ImageView(getContext());
        imageView.setColorFilter(-10459280);
        imageView.setImageBitmap(C0487Le.A01(EnumC0486Ld.BACK_ARROW));
        int r1 = A05;
        imageView.setPadding(0, r1, r1 * 2, r1);
        int r8 = A03;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(r8, r8);
        imageView.setOnClickListener(new ViewOnClickListenerC0515Mh(this));
        TextView titleView = new TextView(getContext());
        titleView.setGravity(17);
        titleView.setText(str);
        LV.A0X(titleView, true, 16);
        titleView.setTextColor(-14934495);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.setMargins(0, 0, r8, 0);
        layoutParams2.gravity = 17;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.addView(imageView, layoutParams);
        linearLayout.addView(titleView, layoutParams2);
        return linearLayout;
    }

    private C0522Mp A03() {
        C0522Mp c0522Mp = new C0522Mp(this.A01);
        for (C2K c2k : this.A00.A05()) {
            MV mv = new MV(this.A01);
            mv.setData(c2k.A04(), null);
            mv.setOnClickListener(new Mi(this, mv, c2k));
            c0522Mp.addView(mv);
        }
        return c0522Mp;
    }
}
