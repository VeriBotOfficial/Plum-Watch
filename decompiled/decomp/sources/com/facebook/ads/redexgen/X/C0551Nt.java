package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0551Nt {
    public static float A00(C1D c1d) {
        int height = c1d.A0D().A01();
        int width = c1d.A0D().A00();
        if (width > 0) {
            return height / width;
        }
        return -1.0f;
    }

    public static int A01(double d) {
        int availableWidth = (int) (((double) (C0476Kt.A00().widthPixels - (AbstractC0553Nv.A07 * 2))) / d);
        return availableWidth;
    }

    public static int A02(int bottomMargin) {
        int ctaMargin = LV.A01(16);
        int ctaTextHeight = C0533Na.A0A;
        int ctaSpacing = ctaTextHeight * 2;
        int ctaTextHeight2 = AbstractC0553Nv.A07;
        int ctaMargin2 = ctaMargin + ctaSpacing + (ctaTextHeight2 * 2);
        int ctaTextHeight3 = C0476Kt.A00().heightPixels;
        return (ctaTextHeight3 - bottomMargin) - ctaMargin2;
    }

    public static ViewOnClickListenerC0550Ns A03(T3 t3, String str) {
        return new ViewOnClickListenerC0550Ns(t3, str);
    }

    public static boolean A04(double d) {
        return d < 0.9d;
    }

    public static boolean A05(double d, int r4) {
        return A02(r4) < A01(d);
    }

    public static boolean A06(int r1, int r2, double d) {
        return r1 == 2 || A05(d, r2);
    }
}
