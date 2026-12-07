package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.ads.internal.protocol.AdErrorType;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC0849Zw implements C2A {
    public static byte[] A05;
    public final InterfaceC00471y A00;
    public final YA A01;
    public final String A02 = UUID.randomUUID().toString();
    public final Handler A03;
    public final AnonymousClass25 A04;

    static {
        A03();
    }

    public static String A02(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 36);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A05 = new byte[]{-65, -46, -53, -63, -55, -62, -36, -62, -43, -47, -49, -66, -48, -36, -56, -62, -42, -46, -41, -35, -24, -50, -37, -37, -40, -37, -24, -52, -40, -51, -50, -24, -44, -50, -30, -83, -82, -84, -71, -101, -98, -71, -93, -98, -71, -91, -97, -77, -24, -23, -25, -12, -38, -25, -25, -28, -25, -12, -30, -38, -24, -24, -42, -36, -38, -12, -32, -38, -18};
    }

    public abstract void A05();

    public AbstractC0849Zw(YA ya, AnonymousClass26 anonymousClass26) {
        this.A01 = ya;
        DynamicLoaderFactory.makeLoader(ya).getInitApi().onAdLoadInvoked(ya);
        C0852Zz c0852Zz = new C0852Zz(ya, this);
        this.A00 = c0852Zz;
        this.A03 = new Handler(Looper.getMainLooper());
        this.A04 = anonymousClass26.A4c(c0852Zz, this);
    }

    public final void A04() {
        if (!IP.A0q(this.A01)) {
            return;
        }
        LP.A00(new C0850Zx(this));
    }

    public final void A06(int r5, AdErrorType adErrorType, String str) {
        Bundle bundle = new Bundle();
        String strA02 = A02(48, 21, 113);
        if (str != null) {
            bundle.putString(strA02, str);
        } else {
            bundle.putString(strA02, adErrorType.getDefaultErrorMessage());
        }
        bundle.putInt(A02(17, 18, 101), adErrorType.getErrorCode());
        AC7(r5, this.A02, bundle);
    }

    @Override // com.facebook.ads.redexgen.X.C2A
    public final void AC7(int r6, String str, Bundle bundle) {
        Message messageObtain = Message.obtain((Handler) null, r6);
        messageObtain.getData().putString(A02(35, 13, 54), str);
        if (bundle != null) {
            messageObtain.getData().putBundle(A02(0, 17, 89), bundle);
        }
        Runnable callbackApiRunnable = new C0851Zy(this, messageObtain);
        this.A03.post(callbackApiRunnable);
    }
}
