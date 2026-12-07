package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import com.facebook.ads.AdError;
import com.facebook.ads.InterstitialAdExtendedListener;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0837Zh extends AnonymousClass28 implements InterstitialAdExtendedListener {
    public static byte[] A01;
    public final C0844Zq A00;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 77);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-68, -63, -57, -46, -72, -59, -59, -62, -59, -46, -74, -62, -73, -72, -46, -66, -72, -52, -103, -100, -101, -108, -84, -106, -101, -93, -114, -103, -106, -111, -114, -95, -106, -100, -101, -84, -95, -106, -102, -110, -84, -104, -110, -90, 15, 16, 14, 27, 1, 14, 14, 11, 14, 27, 9, 1, 15, 15, -3, 3, 1, 27, 7, 1, 21};
    }

    public C0837Zh(String str, C2A c2a, C0844Zq c0844Zq) {
        super(str, c2a);
        this.A00 = c0844Zq;
    }

    public final void onAdClicked(com.facebook.ads.Ad ad) {
        super.A00.AC7(1024, this.A01, null);
    }

    public final void onAdLoaded(com.facebook.ads.Ad ad) {
        Bundle bundle = new Bundle();
        bundle.putLong(A00(18, 26, 0), this.A00.A0E());
        super.A00.AC7(1020, this.A01, bundle);
    }

    public final void onError(com.facebook.ads.Ad ad, AdError adError) {
        Bundle bundle = new Bundle();
        bundle.putString(A00(44, 21, 111), adError.getErrorMessage());
        bundle.putInt(A00(0, 18, 38), adError.getErrorCode());
        super.A00.AC7(1023, this.A01, bundle);
    }

    public final void onInterstitialActivityDestroyed() {
        super.A00.AC7(1026, this.A01, null);
    }

    public final void onInterstitialDismissed(com.facebook.ads.Ad ad) {
        super.A00.AC7(1022, this.A01, null);
    }

    public final void onInterstitialDisplayed(com.facebook.ads.Ad ad) {
        super.A00.AC7(1021, this.A01, null);
    }

    public final void onLoggingImpression(com.facebook.ads.Ad ad) {
        super.A00.AC7(1025, this.A01, null);
    }

    public final void onRewardedAdCompleted() {
        super.A00.AC7(3000, this.A01, null);
    }

    public final void onRewardedAdServerFailed() {
        super.A00.AC7(3002, this.A01, null);
    }

    public final void onRewardedAdServerSucceeded() {
        super.A00.AC7(3001, this.A01, null);
    }
}
