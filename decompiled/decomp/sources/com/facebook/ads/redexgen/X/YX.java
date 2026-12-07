package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import com.facebook.ads.NativeAdBase;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class YX implements InterfaceC00441v {
    public static byte[] A03;
    public C01215a A00;
    public YA A01;
    public final NativeAdBase.MediaCacheFlag A02;

    static {
        A03();
    }

    public static String A02(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 87);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A03 = new byte[]{59, 52, 33, 60, 35, 48, 100, 127, 122, 127, 126, 102, 127};
    }

    public YX(C01215a c01215a, YA ya, NativeAdBase.MediaCacheFlag mediaCacheFlag) {
        this.A00 = c01215a;
        this.A01 = ya;
        this.A02 = mediaCacheFlag;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00441v
    public final void ABH(JG jg) {
        C0459Jz.A00(new C0805Ya(this, jg));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00441v
    public final void ACD(List<C0896ah> list) {
        C6Q manager = new C6Q(this.A01);
        String firstRequestId = A02(6, 7, 70);
        for (C0896ah c0896ah : list) {
            if (A02(6, 7, 70).equals(firstRequestId)) {
                firstRequestId = c0896ah.A0G();
            }
            if (this.A02.equals(NativeAdBase.MediaCacheFlag.ALL)) {
                if (c0896ah.A0E().A0G() != null) {
                    manager.A0b(new C6O(c0896ah.A0E().A0G().getUrl(), c0896ah.A0E().A0G().getHeight(), c0896ah.A0E().A0G().getWidth(), c0896ah.A0G(), A02(0, 6, 2)));
                }
                if (c0896ah.A0E().A0F() != null) {
                    manager.A0b(new C6O(c0896ah.A0E().A0F().getUrl(), c0896ah.A0E().A0F().getHeight(), c0896ah.A0E().A0F().getWidth(), c0896ah.A0G(), A02(0, 6, 2)));
                }
                if (!TextUtils.isEmpty(c0896ah.A0E().A0d())) {
                    manager.A0a(new C6M(c0896ah.A0E().A0d(), c0896ah.A0G(), A02(0, 6, 2), c0896ah.A0E().A0A()));
                }
            }
        }
        manager.A0W(new YY(this, list), new C6J(firstRequestId, A02(0, 6, 2)));
    }
}
