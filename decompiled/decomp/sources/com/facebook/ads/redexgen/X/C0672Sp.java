package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0672Sp extends K8 {
    public static String[] A02 = {"rNojiCX4xbNIivpzxAZD5CGLpZSsB0cf", "gTQMgTVmh4ndJptIt2sMORjeQpSXRBHW", "eFvAsOcf4OUvtKLZ0zJ9A4a6xINuf65M", "zedo6J0UAAprXKggsrFcNuadwxMeMHbQ", "7", "DS8lWC61Mxa3ewGRcwm3azNk9qEARxSc", "rDtiV9g6xH5YbmosdU0JJzpAD7mTk2Ku", "p7bHcfGz1j3c8F8Ipm9kGqYxxb8HylgU"};
    public final /* synthetic */ C0668Sl A00;
    public final /* synthetic */ boolean A01;

    public C0672Sp(C0668Sl c0668Sl, boolean z) {
        this.A00 = c0668Sl;
        this.A01 = z;
    }

    @Override // com.facebook.ads.redexgen.X.K8
    public final void A06() {
        AbstractC0500Ls abstractC0500LsA08 = this.A00.A0L.A08();
        if (abstractC0500LsA08 != null) {
            abstractC0500LsA08.setPageDetailsVisible((this.A01 || abstractC0500LsA08.A07()) ? false : true);
            int closeButtonStyle = this.A00.getCloseButtonStyle();
            String[] strArr = A02;
            if (strArr[2].charAt(24) != strArr[7].charAt(24)) {
                throw new RuntimeException();
            }
            A02[5] = "wL2nmppPftTmZMu9Z6aXcUYY8F6iliST";
            abstractC0500LsA08.setToolbarActionMode(closeButtonStyle);
        }
    }
}
