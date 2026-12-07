package com.facebook.ads.redexgen.X;

import android.widget.FrameLayout;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdLayout;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class E0 extends C0808Yd {
    public PY A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final void A04(NativeAdLayout nativeAdLayout, YA ya, NativeAd nativeAd, J6 j6) {
        Ni ni = new Ni(ya);
        MediaView mediaView = new MediaView(ya);
        AdOptionsView adOptionsView = new AdOptionsView(ya, nativeAd, nativeAdLayout);
        j6.A09(adOptionsView, 28);
        this.A00 = new C0636Rd(ya, nativeAd, j6, UJ.A0L(nativeAd.getInternalNativeAd()).A17(), ni, mediaView, adOptionsView);
        LV.A0M(nativeAdLayout, j6.A00());
        nativeAd.registerViewForInteraction(nativeAdLayout, mediaView, ni, this.A00.getViewsForInteraction());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        nativeAdLayout.addView(this.A00.getView(), layoutParams);
    }

    @Override // com.facebook.ads.redexgen.X.C5O
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A00.unregisterView();
    }
}
