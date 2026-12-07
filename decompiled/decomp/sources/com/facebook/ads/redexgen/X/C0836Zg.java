package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import com.facebook.ads.AdError;
import com.facebook.ads.S2SRewardedVideoAdExtendedListener;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0836Zg extends AnonymousClass28 implements S2SRewardedVideoAdExtendedListener {
    public static byte[] A02;
    public final C0841Zn A00;
    public final AnonymousClass27 A01;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 24);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{103, 96, 122, 113, 107, 124, 124, 97, 124, 113, 109, 97, 106, 107, 113, 101, 107, 119, 34, 37, 63, 52, 57, 61, 52, 61, 34, 47, 46, 36, 52, 47, 62, 57, 42, 63, 34, 36, 37, 52, 32, 46, 50, 62, 61, 60, 53, 45, 59, 60, 36, 51, 62, 59, 54, 51, 38, 59, 61, 60, 45, 38, 59, 63, 55, 45, 57, 55, 43, 74, 77, 75, 70, 92, 75, 75, 86, 75, 70, 84, 92, 74, 74, 88, 94, 92, 70, 82, 92, 64};
    }

    public C0836Zg(String str, C2A c2a, C0841Zn c0841Zn, AnonymousClass27 anonymousClass27) {
        super(str, c2a);
        this.A00 = c0841Zn;
        this.A01 = anonymousClass27;
    }

    public final void onAdClicked(com.facebook.ads.Ad ad) {
        super.A00.AC7(2104, super.A01, null);
    }

    public final void onAdLoaded(com.facebook.ads.Ad ad) {
        Bundle bundle = new Bundle();
        bundle.putLong(A00(43, 26, 106), this.A00.A0G());
        bundle.putInt(A00(18, 25, 115), this.A01.A00);
        super.A00.AC7(2100, super.A01, bundle);
    }

    public final void onError(com.facebook.ads.Ad ad, AdError adError) {
        Bundle bundle = new Bundle();
        bundle.putString(A00(69, 21, 1), adError.getErrorMessage());
        bundle.putInt(A00(0, 18, 54), adError.getErrorCode());
        super.A00.AC7(2103, super.A01, bundle);
    }

    public final void onLoggingImpression(com.facebook.ads.Ad ad) {
        super.A00.AC7(2105, super.A01, null);
    }

    public final void onRewardServerFailed() {
        super.A00.AC7(3002, super.A01, null);
    }

    public final void onRewardServerSuccess() {
        super.A00.AC7(3001, super.A01, null);
    }

    public final void onRewardedVideoActivityDestroyed() {
        super.A00.AC7(2106, super.A01, null);
    }

    public final void onRewardedVideoClosed() {
        super.A00.AC7(2110, super.A01, null);
    }

    public final void onRewardedVideoCompleted() {
        super.A00.AC7(3000, super.A01, null);
    }
}
