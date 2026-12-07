package com.facebook.ads.redexgen.X;

import android.widget.LinearLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0542Nk extends LinearLayout {
    public static final int A06 = (int) (C0477Ku.A02 * 4.0f);
    public int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final YA A04;
    public final C0543Nl[] A05;

    public C0542Nk(YA ya, int r5, int r6, int r7, int r8) {
        super(ya);
        this.A00 = A06;
        this.A04 = ya;
        setOrientation(0);
        this.A03 = r5;
        this.A01 = r7;
        this.A02 = r8;
        this.A05 = new C0543Nl[r6];
        for (int r2 = 0; r2 < r6; r2++) {
            this.A05[r2] = A00();
            addView(this.A05[r2]);
        }
        A01();
    }

    private C0543Nl A00() {
        C0543Nl c0543Nl = new C0543Nl(this.A04, this.A01, this.A02);
        int r0 = this.A03;
        LinearLayout.LayoutParams starRatingViewParams = new LinearLayout.LayoutParams(r0, r0);
        starRatingViewParams.gravity = 16;
        c0543Nl.setLayoutParams(starRatingViewParams);
        return c0543Nl;
    }

    private void A01() {
        int r2 = 0;
        while (true) {
            C0543Nl[] c0543NlArr = this.A05;
            int i = c0543NlArr.length;
            if (r2 < i) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) c0543NlArr[r2].getLayoutParams();
                int i2 = r2 == 0 ? 0 : this.A00;
                layoutParams.leftMargin = i2;
                r2++;
            } else {
                requestLayout();
                return;
            }
        }
    }

    private void A02(float f) {
        for (int r2 = 0; r2 < i; r2++) {
            float fillRatio = Math.min(1.0f, f - r2);
            if (fillRatio < 0.0f) {
                fillRatio = 0.0f;
            }
            this.A05[r2].setFillRatio(fillRatio);
        }
    }

    public void setItemSpacing(int r1) {
        this.A00 = r1;
        A01();
    }

    public void setRating(float f) {
        A02(f);
    }
}
