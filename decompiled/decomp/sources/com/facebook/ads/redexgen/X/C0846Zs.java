package com.facebook.ads.redexgen.X;

import android.view.View;
import com.facebook.ads.AdError;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.InterstitialAdListener;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0846Zs extends AbstractC00130p {
    public static byte[] A01;
    public static String[] A02 = {"", "lR4UvBki6PSdVcLREjEHAbqRd1OmLUQf", "DjKPGQUWmMf7x", "ODfaPUPPzX7KhktdCz15RADFZIjUcUTH", "SOtQhTlfKwNvvZXzwoqU2I3z2iEV30z7", "BHtVd6ktyCMEATMZK8J5wjGrCvXYI9tG", "P8UTzFKpwpJ94", "IxNcf87J3g"};
    public final /* synthetic */ C0844Zq A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 126);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{99, 114, 107, 29, 17, 16, 10, 12, 17, 18, 18, 27, 12, 94, 23, 13, 94, 16, 11, 18, 18};
    }

    static {
        A01();
    }

    public C0846Zs(C0844Zq c0844Zq) {
        this.A00 = c0844Zq;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00130p
    public final void A02() {
        if (this.A00.A01 == null) {
            this.A00.A06 = false;
            this.A00.A09.onInterstitialActivityDestroyed();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00130p
    public final void A04() {
        if (this.A00.A01 != null) {
            this.A00.A01.show();
            return;
        }
        this.A00.A06 = false;
        if (this.A00.A03 != null) {
            this.A00.A03.A0O(new Zt(this));
            this.A00.A03.A0J();
            this.A00.A03 = null;
        }
        this.A00.A09.onInterstitialDismissed(this.A00.A0A.A01());
        this.A00.A05.A05();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00130p
    public final void A05() {
        this.A00.A09.onInterstitialDisplayed(this.A00.A0A.A01());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00130p
    public final void A06() {
        this.A00.A09.onRewardedAdServerFailed();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00130p
    public final void A07() {
        this.A00.A09.onRewardedAdServerSucceeded();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00130p
    public final void A08() {
        this.A00.A09.onRewardedAdCompleted();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00130p
    public final void A0C() {
        this.A00.A08.A0E().A2f();
        this.A00.A09.onAdClicked(this.A00.A0A.A01());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00130p
    public final void A0D() {
        this.A00.A09.onLoggingImpression(this.A00.A0A.A01());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00130p
    public final void A0E(View view) {
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0098  */
    /* JADX WARN: Code duplicated, block: B:18:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:24:0x0137  */
    @Override // com.facebook.ads.redexgen.X.AbstractC00130p
    public final void A0F(InterfaceC00120o interfaceC00120o) {
        C0463Kd c0463Kd;
        if (this.A00.A03 != null) {
            this.A00.A07 = true;
            C0844Zq c0844Zq = this.A00;
            c0844Zq.A02 = c0844Zq.A03.A0F();
            boolean z = this.A00.A02 instanceof AbstractC0881aS;
            String[] strArr = A02;
            if (strArr[6].length() != strArr[2].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[1] = "VeASnUkJuhfeOmGjJqk9CbDFf3FFhRFx";
            strArr2[5] = "TZLIDWk0RuIbUDThQePy8NEYvQ7OtG1H";
            if (z) {
                final AbstractC0881aS abstractC0881aS = (AbstractC0881aS) this.A00.A02;
                int r5 = abstractC0881aS.A0t();
                String[] strArr3 = A02;
                if (strArr3[0].length() != strArr3[3].length()) {
                    String[] strArr4 = A02;
                    strArr4[6] = "g2LThTD3HDKTh";
                    strArr4[2] = "DwNNkt8z8VoEk";
                    if (r5 > 0) {
                        c0463Kd = new C0463Kd();
                        if (c0463Kd.A09(this.A00.A08, this.A00.A0A.A07(), abstractC0881aS.A0t())) {
                            c0463Kd.A08(this.A00.A08, true);
                            C0844Zq c0844Zq2 = this.A00;
                            c0844Zq2.A01 = c0463Kd.A06(c0844Zq2.A08, this.A00.A0A.A09(), this.A00.A0A.A07());
                        } else {
                            c0463Kd.A08(this.A00.A08, false);
                        }
                    }
                } else if (r5 > 0) {
                    c0463Kd = new C0463Kd();
                    if (c0463Kd.A09(this.A00.A08, this.A00.A0A.A07(), abstractC0881aS.A0t())) {
                        c0463Kd.A08(this.A00.A08, true);
                        C0844Zq c0844Zq3 = this.A00;
                        c0844Zq3.A01 = c0463Kd.A06(c0844Zq3.A08, this.A00.A0A.A09(), this.A00.A0A.A07());
                    } else {
                        c0463Kd.A08(this.A00.A08, false);
                    }
                }
                if (this.A00.A01 == null) {
                    this.A00.A09.onAdLoaded(this.A00.A0A.A01());
                    return;
                }
                abstractC0881aS.A16(true);
                InterstitialAd.InterstitialLoadAdConfig loadAdConfig = this.A00.A01.buildLoadAdConfig().withAdListener(new InterstitialAdListener() { // from class: com.facebook.ads.redexgen.X.21
                    public final void onAdClicked(com.facebook.ads.Ad ad) {
                    }

                    public final void onAdLoaded(com.facebook.ads.Ad ad) {
                        this.A01.A00.A09.onAdLoaded(this.A01.A00.A0A.A01());
                    }

                    public final void onError(com.facebook.ads.Ad ad, AdError adError) {
                        this.A01.A00.A01 = null;
                        abstractC0881aS.A16(false);
                        this.A01.A00.A09.onAdLoaded(this.A01.A00.A0A.A01());
                    }

                    public final void onInterstitialDismissed(com.facebook.ads.Ad ad) {
                        this.A01.A00.A06 = false;
                        if (this.A01.A00.A03 != null) {
                            this.A01.A00.A03.A0O(new C0847Zu(this));
                            this.A01.A00.A03.A0J();
                            this.A01.A00.A03 = null;
                        }
                        this.A01.A00.A09.onInterstitialDismissed(this.A01.A00.A0A.A01());
                        this.A01.A00.A05.A05();
                    }

                    public final void onInterstitialDisplayed(com.facebook.ads.Ad ad) {
                    }

                    public final void onLoggingImpression(com.facebook.ads.Ad ad) {
                    }
                }).withCacheFlags(this.A00.A0A.A0A()).withRewardData(this.A00.A0A.A03()).build();
                this.A00.A01.loadAd(loadAdConfig);
                return;
            }
            this.A00.A09.onAdLoaded(this.A00.A0A.A01());
            return;
        }
        this.A00.A08.A07().A9M(A00(0, 3, 124), C01827x.A0N, new C01837y(A00(3, 18, 0)));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00130p
    public final void A0G(JG jg) {
        this.A00.A08.A0E().A2i(LM.A01(this.A00.A00), jg.A03().getErrorCode(), jg.A04());
        this.A00.A09.onError(this.A00.A0A.A01(), C0465Kf.A00(jg));
    }
}
