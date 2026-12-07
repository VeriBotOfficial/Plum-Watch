package com.facebook.ads.redexgen.X;

import android.content.Context;
import com.facebook.ads.NativeAdScrollView;
import com.facebook.ads.NativeAdView;
import com.facebook.ads.NativeAdViewAttributes;
import com.facebook.ads.NativeAdsManager;
import com.facebook.ads.internal.api.NativeAdScrollViewApi;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5X, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C5X implements NativeAdScrollViewApi {
    public static byte[] A07;
    public final int A00;
    public final NativeAdScrollView.AdViewProvider A01;
    public final NativeAdView.Type A02;
    public final NativeAdViewAttributes A03;
    public final NativeAdsManager A04;
    public final C0806Yb A05;
    public final YA A06;

    static {
        A07();
    }

    public static String A06(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 33);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A07 = new byte[]{-61, -21, -23, -22, -106, -26, -24, -27, -20, -33, -38, -37, -106, -41, -106, -60, -41, -22, -33, -20, -37, -73, -38, -52, -33, -37, -19, -92, -54, -17, -26, -37, -94, -106, -73, -38, -52, -33, -37, -19, -58, -24, -27, -20, -33, -38, -37, -24, -106, -27, -24, -106, -41, -106, -28, -41, -22, -33, -20, -37, -73, -38, -52, -33, -37, -19, -66, -37, -33, -35, -34, -22, -70, -26, -106, -87, -68, -79, -66, -83, -119, -84, -69, -107, -87, -74, -87, -81, -83, -70, 104, -74, -73, -68, 104, -76, -73, -87, -84, -83, -84};
    }

    public C5X(NativeAdScrollView nativeAdScrollView, Context context, NativeAdsManager nativeAdsManager, NativeAdScrollView.AdViewProvider adViewProvider, int r9, NativeAdView.Type type, NativeAdViewAttributes nativeAdViewAttributes, int r12) {
        if (nativeAdsManager.isLoaded()) {
            if (type != null || adViewProvider != null || r9 > 0) {
                this.A06 = C5Q.A02(context);
                this.A04 = nativeAdsManager;
                this.A03 = nativeAdViewAttributes;
                this.A01 = adViewProvider;
                this.A02 = type;
                this.A00 = r12;
                C0807Yc c0807Yc = new C0807Yc(this);
                C0806Yb c0806Yb = new C0806Yb(context);
                this.A05 = c0806Yb;
                if (type == null) {
                    if (r9 > 0) {
                        c0806Yb.A00(((int) C0477Ku.A02) * r9);
                    }
                } else {
                    c0806Yb.A00((int) (C0477Ku.A02 * type.getHeight()));
                }
                c0806Yb.setAdapter(c0807Yc);
                setInset(20);
                c0807Yc.A0D();
                nativeAdScrollView.addView(c0806Yb);
                return;
            }
            throw new IllegalArgumentException(A06(0, 74, 85));
        }
        throw new IllegalStateException(A06(74, 27, 39));
    }

    public final void setInset(int r5) {
        if (r5 > 0) {
            float f = C0477Ku.A02;
            float density = r5;
            int insetDp = Math.round(density * f);
            this.A05.setPadding(insetDp, 0, insetDp, 0);
            float density2 = r5 / 2;
            this.A05.setPageMargin(Math.round(density2 * f));
            this.A05.setClipToPadding(false);
        }
    }
}
