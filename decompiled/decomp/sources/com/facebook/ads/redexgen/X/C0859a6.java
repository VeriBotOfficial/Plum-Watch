package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.text.TextUtils;
import com.facebook.ads.AdError;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.a6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0859a6 implements InterfaceC00220y {
    public static byte[] A02;
    public static String[] A03 = {"CodBKn6Rx4Nd2NCJ9VlYeJoUvBmT0K9p", "5Rf8WjvcJZOUdeEvkpnEyeT6h0OK8cqO", "9H9umRBAwWbsUQsHVAjP1GvoefoGWKiv", "nqryT6E7", "BkgpBj4q", "vUmBCwuwnOwC6wDkIlhiKnb32h6Srhe1", "47HB5bdSxtP74yDXUEGozfNjn4WOkRGN", "xids5JFtyjlo4uGEh5DI8Wwgi7h0jVQM"};
    public final /* synthetic */ C0335Ew A00;
    public final /* synthetic */ Runnable A01;

    public static String A00(int r4, int r5, int r6) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, r4, r4 + r5);
        for (int r7 = 0; r7 < bArrCopyOfRange.length; r7++) {
            int r8 = (bArrCopyOfRange[r7] ^ r6) ^ 34;
            String[] strArr = A03;
            if (strArr[5].charAt(5) == strArr[1].charAt(5)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A03;
            strArr2[5] = "sVZQ6Ml9fBzEITS5ybXWTtwXQoWqWbAN";
            strArr2[1] = "MwEMOJFXQFuJpU8zWQ85tYeWswvxAO3B";
            bArrCopyOfRange[r7] = (byte) r8;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{111, 56, 99, 98, 56, 56, 56, 58, 15, 42, 47, 62, 58, 43, 60, 110, 39, 61, 110, 32, 59, 34, 34, 110, 33, 32, 110, 34, 33, 47, 42, 7, 32, 58, 43, 60, 61, 58, 39, 58, 39, 47, 34, 15, 42, 93, 122, 96, 113, 102, 103, 96, 125, 96, 125, 117, 120, 52, 125, 121, 100, 102, 113, 103, 103, 125, 123, 122, 52, 114, 125, 102, 113, 112, 106, 101, 84, 106, 104, 127, 98, 125, 98, 127, 114, 47, 32, 42, 60, 33, 39, 42, 96, 39, 32, 58, 43, 32, 58, 96, 47, 45, 58, 39, 33, 32, 96, 24, 7, 11, 25, 110, 127, 102, 11, 10, 45, 10, 16, 1, 22, 23, 16, 13, 16, 13, 5, 8, 40, 11, 3, 3, 13, 10, 3, 45, 9, 20, 22, 1, 23, 23, 13, 11, 10};
    }

    static {
        A01();
    }

    public C0859a6(C0335Ew c0335Ew, Runnable runnable) {
        this.A00 = c0335Ew;
        this.A01 = runnable;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00220y
    public final void ABb(C0898aj c0898aj, String str, boolean z) {
        this.A00.A06.A0C();
        boolean z2 = !TextUtils.isEmpty(str);
        if (z && z2) {
            try {
                Intent intent = new Intent(A00(85, 26, 108));
                intent.setData(C0462Kc.A00(str));
                KN.A0B(this.A00.A0B, intent);
            } catch (KL e) {
                Throwable cause = e.getCause();
                KL cause2 = e;
                if (cause != null) {
                    cause2 = e.getCause();
                }
                this.A00.A0B.A07().A9M(A00(74, 11, 41), C01827x.A04, new C01837y(cause2));
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00220y
    public final void ABc(C0898aj c0898aj) {
        this.A00.A06.A04();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00220y
    public final void ABd(C0898aj c0898aj) {
        this.A00.A06.A05();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00220y
    public final void ABe(C0898aj c0898aj) {
        if (c0898aj != this.A00.A00) {
            return;
        }
        if (c0898aj == null) {
            this.A00.A0B.A07().A9M(A00(111, 3, 45), C01827x.A0X, new C01837y(A00(8, 37, 108)));
            ABf(c0898aj, AdError.internalError(2004));
            return;
        }
        this.A00.A0E().removeCallbacks(this.A01);
        this.A00.A01 = c0898aj;
        this.A00.A0H();
        this.A00.A06.A0F(c0898aj);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00220y
    public final void ABf(C0898aj c0898aj, AdError adError) {
        if (c0898aj != this.A00.A00) {
            return;
        }
        this.A00.A0E().removeCallbacks(this.A01);
        this.A00.A0M(c0898aj);
        this.A00.A0B.A0E().A4p(adError.getErrorCode(), adError.getErrorMessage());
        this.A00.A06.A0G(new JG(adError.getErrorCode(), adError.getErrorMessage()));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00220y
    public final void ABg(C0898aj c0898aj) {
        JU.A05(A00(114, 31, 70), A00(45, 29, 54), A00(0, 8, 121));
        this.A00.A06.A0D();
        this.A00.A0K();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00220y
    public final void ABh() {
        this.A00.A06.A08();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00220y
    public final void ABi() {
        this.A00.A06.A06();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00220y
    public final void ABj() {
        this.A00.A06.A07();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00220y
    public final void onInterstitialActivityDestroyed() {
        this.A00.A06.A02();
    }
}
