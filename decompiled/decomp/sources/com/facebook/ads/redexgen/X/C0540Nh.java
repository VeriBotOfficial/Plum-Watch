package com.facebook.ads.redexgen.X;

import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0540Nh extends LinearLayout {
    public static String[] A05 = {"JiUd07qZ", "phaLMHqUBlp6P5RZzzm", "VtPMRXbuUkVLmtGCwM", "RgvNiIo52t", "FYi9K2JmgPw1hqWSXD3EPgcEPQmLRiB", "yPPKnDMDveXTdnfoUUkFxo3t2NtgVDwK", "Cr", "5lHXxybE2bQiDNmNKuHItJ8Sueck67l"};
    public int A00;
    public List<GradientDrawable> A01;
    public final int A02;
    public final int A03;
    public final int A04;

    public C0540Nh(YA ya, C1M c1m, int r12) {
        super(ya);
        this.A00 = -1;
        setOrientation(0);
        setGravity(17);
        float f = C0477Ku.A02;
        int r6 = (int) (8.0f * f);
        int i = (int) (6.0f * f);
        this.A02 = (int) (1.0f * f);
        int r1 = c1m.A04(false);
        this.A04 = r1;
        this.A03 = C00522d.A01(r1, 128);
        this.A01 = new ArrayList();
        for (int margin = 0; margin < r12; margin++) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setSize(r6, r6);
            gradientDrawable.setStroke(this.A02, 0);
            ImageView imageView = new ImageView(ya);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(0, 0, i, 0);
            layoutParams.gravity = 17;
            imageView.setLayoutParams(layoutParams);
            imageView.setImageDrawable(gradientDrawable);
            this.A01.add(gradientDrawable);
            addView(imageView);
        }
        A00(0);
    }

    public final void A00(int r6) {
        int r3;
        int borderColor;
        if (this.A00 == r6) {
            return;
        }
        this.A00 = r6;
        if (A05[2].length() == 22) {
            throw new RuntimeException();
        }
        String[] strArr = A05;
        strArr[4] = "BJqXxH8n0fuaHx3JVwGHjWVcPjmBGjI";
        strArr[7] = "ZUGfW6Md7SIL60yz7Eq8Bq3LU56iFcm";
        for (int r4 = 0; r4 < i; r4++) {
            if (r4 == r6) {
                r3 = this.A04;
                borderColor = this.A04;
            } else {
                r3 = this.A03;
                borderColor = 0;
            }
            GradientDrawable gradientDrawable = this.A01.get(r4);
            int i = this.A02;
            gradientDrawable.setStroke(i, borderColor);
            this.A01.get(r4).setColor(r3);
            this.A01.get(r4).invalidateSelf();
        }
    }
}
