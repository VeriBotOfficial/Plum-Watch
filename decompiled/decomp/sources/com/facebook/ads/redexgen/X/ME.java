package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class ME extends LinearLayout {
    public static final int A07 = (int) (C0477Ku.A02 * 15.0f);
    public static final int A08 = (int) (C0477Ku.A02 * 10.0f);
    public static final int A09 = (int) (C0477Ku.A02 * 44.0f);
    public int A00;
    public boolean A01;
    public final ImageView A02;
    public final LinearLayout A03;
    public final TextView A04;
    public final YA A05;
    public final NY A06;

    public ME(YA ya, int r6) {
        super(ya);
        this.A01 = false;
        this.A05 = ya;
        ImageView imageView = new ImageView(ya);
        this.A02 = imageView;
        int r2 = A08;
        imageView.setPadding(r2, r2, r2, r2);
        NY ny = new NY(ya);
        this.A06 = ny;
        ny.setProgress(0.0f);
        ny.setPadding(r2, r2, r2, r2);
        this.A04 = new TextView(ya);
        setOrientation(0);
        this.A03 = new LinearLayout(ya);
        this.A00 = r6;
        A00();
    }

    private void A00() {
        setToolbarActionMode(this.A00);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        setGravity(17);
        int r0 = A09;
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(r0, r0);
        LV.A0X(this.A04, true, 16);
        this.A04.setTextColor(-1);
        this.A04.setVisibility(8);
        this.A03.addView(this.A02, layoutParams2);
        this.A03.addView(this.A06, layoutParams2);
        addView(this.A03, layoutParams);
        LinearLayout.LayoutParams actionTextLayoutParams = new LinearLayout.LayoutParams(-2, -2);
        actionTextLayoutParams.gravity = 17;
        addView(this.A04, actionTextLayoutParams);
    }

    private void A01() {
        int r0;
        NY ny = this.A06;
        int r1 = this.A00;
        int r5 = 8;
        if (r1 == 2 || r1 == 6) {
            r0 = this.A01 ? 4 : 0;
        } else {
            r0 = 8;
        }
        ny.setVisibility(r0);
        ImageView imageView = this.A02;
        int r2 = this.A00;
        if (r2 == 5) {
            r5 = 4;
        } else if (r2 != 2 && r2 != 6) {
            r5 = 0;
        }
        imageView.setVisibility(r5);
    }

    public final void A02(C1M c1m, boolean z, boolean z2) {
        int r3 = c1m.A04(z);
        NY ny = this.A06;
        int accentColor = C00522d.A01(r3, 77);
        ny.A02(accentColor, r3, 110);
        this.A02.setColorFilter(r3);
        if (z2) {
            TextView textView = this.A04;
            int accentColor2 = C00522d.A01(-1, 110);
            textView.setTextColor(accentColor2);
            return;
        }
        this.A04.setTextColor(r3);
    }

    public final boolean A03() {
        return !this.A04.getText().toString().isEmpty();
    }

    public final boolean A04() {
        int r1 = this.A00;
        return (r1 == 2 || r1 == 4) ? false : true;
    }

    public int getToolbarActionMode() {
        return this.A00;
    }

    public void setActionClickListener(View.OnClickListener onClickListener) {
        setOnClickListener(onClickListener);
    }

    public void setInitialUnskippableSeconds(int r2) {
        if (r2 > 0) {
            setToolbarActionMode(2);
        }
    }

    public void setProgress(float f) {
        this.A06.setProgressWithAnimation(f);
    }

    public void setProgressClickListener(View.OnClickListener onClickListener) {
        this.A06.setOnClickListener(onClickListener);
    }

    public void setProgressImage(EnumC0486Ld enumC0486Ld) {
        this.A06.setImage(enumC0486Ld);
    }

    public void setProgressImmediate(float f) {
        this.A06.clearAnimation();
        this.A06.setProgress(f);
    }

    public void setProgressSpinnerInvisible(boolean z) {
        this.A01 = z;
        A01();
    }

    public void setToolbarActionMode(int r5) {
        EnumC0486Ld enumC0486Ld;
        this.A05.A0E().ADA(r5);
        this.A00 = r5;
        A01();
        setVisibility(0);
        if (Build.VERSION.SDK_INT >= 16) {
            this.A02.setImageAlpha(255);
        }
        ImageView imageView = this.A02;
        int r0 = A08;
        imageView.setPadding(r0, r0, r0, r0);
        switch (r5) {
            case 0:
                enumC0486Ld = EnumC0486Ld.CROSS;
                break;
            case 1:
                enumC0486Ld = EnumC0486Ld.SKIP_ARROW;
                break;
            case 2:
            default:
                enumC0486Ld = EnumC0486Ld.CROSS;
                break;
            case 3:
                enumC0486Ld = EnumC0486Ld.MINIMIZE_ARROW;
                break;
            case 4:
                enumC0486Ld = EnumC0486Ld.CROSS;
                this.A02.setVisibility(8);
                setVisibility(8);
                break;
            case 5:
                enumC0486Ld = EnumC0486Ld.CROSS;
                break;
            case 6:
                enumC0486Ld = EnumC0486Ld.CROSS;
                break;
            case 7:
                enumC0486Ld = EnumC0486Ld.CROSS;
                if (Build.VERSION.SDK_INT >= 16) {
                    this.A02.setImageAlpha(110);
                }
                ImageView imageView2 = this.A02;
                int r1 = A07;
                imageView2.setPadding(r1, r1, r1, r1);
                break;
        }
        this.A02.setImageBitmap(C0487Le.A01(enumC0486Ld));
        if (r5 == 1) {
            LV.A0G(1005, this.A02);
        } else {
            LV.A0G(1002, this.A02);
        }
    }

    public void setToolbarMessage(String str) {
        this.A04.setText(str);
        this.A04.setVisibility(TextUtils.isEmpty(str) ? 8 : 0);
    }

    public void setToolbarMessageEnabled(boolean z) {
        this.A04.setVisibility(z ? 0 : 4);
    }
}
