package com.facebook.ads.redexgen.X;

import android.util.DisplayMetrics;
import android.view.View;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class JN {
    public static JL A00(DisplayMetrics displayMetrics) {
        int r2 = (int) (displayMetrics.widthPixels / displayMetrics.density);
        int screenWidth = displayMetrics.heightPixels;
        int screenHeight = (int) (screenWidth / displayMetrics.density);
        if (C0478Kv.A04(r2, screenHeight)) {
            return JL.A0H;
        }
        if (screenHeight > r2) {
            return JL.A0J;
        }
        return JL.A0G;
    }

    public static void A01(DisplayMetrics displayMetrics, View view, JJ jj) {
        int r3;
        int r1 = (int) (displayMetrics.widthPixels / displayMetrics.density);
        int screenWidth = jj.A03();
        if (r1 >= screenWidth) {
            r3 = displayMetrics.widthPixels;
        } else {
            int screenWidth2 = jj.A03();
            r3 = (int) Math.ceil(screenWidth2 * displayMetrics.density);
        }
        int screenWidth3 = jj.A02();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(r3, (int) Math.ceil(screenWidth3 * displayMetrics.density));
        layoutParams.addRule(14, -1);
        view.setLayoutParams(layoutParams);
    }
}
