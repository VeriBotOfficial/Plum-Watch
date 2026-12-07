package com.facebook.ads.redexgen.X;

import android.graphics.drawable.ColorDrawable;
import com.facebook.ads.internal.api.AdCompanionView;
import com.facebook.ads.internal.api.AdCompanionViewApi;
import com.facebook.ads.internal.api.AdComponentViewApi;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0825Yv extends C5O implements AdCompanionViewApi {
    public static byte[] A05;
    public AbstractC0881aS A00;
    public AdCompanionView A01;
    public YA A02;
    public InterfaceC0417If A03;
    public AnonymousClass95 A04;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 21);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{-120, -108, -110, 83, -117, -122, -120, -118, -121, -108, -108, -112, 83, -122, -119, -104, 83, -114, -109, -103, -118, -105, -104, -103, -114, -103, -114, -122, -111, 83, -120, -111, -114, -120, -112, -118, -119};
    }

    public final void A02() {
        this.A04 = null;
    }

    public final void A03(YA ya, AbstractC0881aS abstractC0881aS) {
        AdCompanionView adCompanionView = this.A01;
        if (adCompanionView == null) {
            return;
        }
        this.A02 = ya;
        this.A00 = abstractC0881aS;
        C3H.A0A(adCompanionView, new ColorDrawable(0));
        this.A03 = this.A02.A09();
        AnonymousClass95 anonymousClass95 = new AnonymousClass95(this.A02, this.A03, this.A00, A00(0, 37, 16), 3);
        this.A04 = anonymousClass95;
        this.A01.addView(anonymousClass95);
    }

    public final AdComponentViewApi getAdComponentViewApi() {
        return this;
    }

    public final void initialize(AdCompanionView adCompanionView) {
        this.A01 = adCompanionView;
    }
}
