package com.facebook.ads.redexgen.X;

import android.content.Context;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdListener;
import com.facebook.ads.NativeAdsManager;
import com.facebook.ads.internal.api.NativeAdsManagerApi;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5a, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C01215a implements NativeAdsManagerApi {
    public static final String A0A = NativeAdsManager.class.getSimpleName();
    public NativeAdsManager.Listener A01;
    public C0855a2 A02;
    public String A03;
    public final int A06;
    public final YA A07;
    public final String A08;
    public final List<NativeAd> A09;
    public int A00 = -1;
    public boolean A04 = false;
    public boolean A05 = false;

    public C01215a(Context context, String str, int r5) {
        this.A07 = C5Q.A02(context);
        this.A08 = str;
        this.A06 = Math.max(r5, 0);
        this.A09 = new ArrayList(r5);
    }

    public final NativeAdsManager.Listener A00() {
        return this.A01;
    }

    public final C0855a2 A01() {
        return this.A02;
    }

    public final void A02() {
        this.A09.clear();
    }

    public final void A03(int r1) {
        this.A00 = r1;
    }

    public final void A04(NativeAd nativeAd) {
        this.A09.add(nativeAd);
    }

    public final void A05(boolean z) {
        this.A04 = z;
    }

    public final void disableAutoRefresh() {
        this.A05 = true;
        C0855a2 c0855a2 = this.A02;
        if (c0855a2 != null) {
            c0855a2.A06();
        }
    }

    public final int getUniqueNativeAdCount() {
        return this.A09.size();
    }

    public final boolean isLoaded() {
        return this.A04;
    }

    public final void loadAds() {
        loadAds(NativeAdBase.MediaCacheFlag.ALL);
    }

    public final void loadAds(NativeAdBase.MediaCacheFlag mediaCacheFlag) {
        JL jl = JL.A05;
        int r6 = this.A06;
        C0855a2 c0855a2 = this.A02;
        C0855a2 c0855a3 = new C0855a2(this.A07, this.A08, jl, null, r6);
        this.A02 = c0855a3;
        if (this.A05) {
            c0855a3.A06();
        }
        this.A02.A09(this.A03);
        this.A02.A08(new YX(this, this.A07, mediaCacheFlag));
        this.A02.A07();
    }

    public final NativeAd nextNativeAd() {
        return nextNativeAd(null);
    }

    public final NativeAd nextNativeAd(NativeAdListener nativeAdListener) {
        if (this.A09.size() == 0) {
            return null;
        }
        int r3 = this.A00;
        this.A00 = r3 + 1;
        List<NativeAd> list = this.A09;
        int pos = list.size();
        NativeAdBase nativeAdBase = (NativeAd) list.get(r3 % pos);
        if (nativeAdListener != null) {
            ((UJ) nativeAdBase.getInternalNativeAd()).A1R(nativeAdBase, nativeAdListener);
        }
        int pos2 = this.A09.size();
        if (r3 >= pos2) {
            return new NativeAd(this.A07, nativeAdBase);
        }
        return nativeAdBase;
    }

    public final void setExtraHints(String str) {
        this.A03 = str;
    }

    public final void setListener(NativeAdsManager.Listener listener) {
        this.A01 = listener;
    }
}
