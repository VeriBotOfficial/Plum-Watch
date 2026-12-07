package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;
import com.facebook.ads.RewardedVideoAd;
import com.facebook.ads.RewardedVideoAdListener;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0843Zp extends AbstractC00130p {
    public static byte[] A01;
    public static String[] A02 = {"7kSkrPID5YMo1WnvaMIgpKB6WIhQPZTc", "kYnVnFR0h3Yv", "", "4OZGrpocgzJPR2XOpe36kiptmUtlR1IY", "AELVZqmE3v", "ezzX0t3o6v3ClFiCUOYeN27kq8G", "mBbxV2ZqaJcWXY", "eL94qTtIFL"};
    public final /* synthetic */ C0841Zn A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 61);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-28, -13, -20, -53, -41, -42, -36, -38, -41, -44, -44, -51, -38, -120, -47, -37, -120, -42, -35, -44, -44};
    }

    static {
        A01();
    }

    public C0843Zp(C0841Zn c0841Zn) {
        this.A00 = c0841Zn;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00130p
    public final void A06() {
        this.A00.A0A.onRewardServerFailed();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00130p
    public final void A07() {
        this.A00.A0A.onRewardServerSuccess();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00130p
    public final void A08() {
        if (this.A00.A03 == null) {
            this.A00.A0A.onRewardedVideoCompleted();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00130p
    public final void A09() {
        if (this.A00.A03 == null) {
            this.A00.A0A.onRewardedVideoActivityDestroyed();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00130p
    public final void A0A() {
        if (this.A00.A03 != null) {
            C01335n c01335n = (C01335n) this.A00.A03.buildShowAdConfig();
            c01335n.A02(System.currentTimeMillis() - this.A00.A02);
            this.A00.A03.show(c01335n.build());
        } else {
            this.A00.A0A.onRewardedVideoClosed();
            this.A00.A07.A05();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00130p
    public final void A0C() {
        this.A00.A09.A0E().A2f();
        this.A00.A0A.onAdClicked(this.A00.A0B.A00());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00130p
    public final void A0D() {
        this.A00.A0A.onLoggingImpression(this.A00.A0B.A00());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00130p
    public final void A0F(InterfaceC00120o interfaceC00120o) {
        if (this.A00.A05 == null) {
            this.A00.A09.A07().A9M(A00(0, 3, 70), C01827x.A0N, new C01837y(A00(3, 18, 43)));
            return;
        }
        AbstractC0885aW abstractC0885aW = (AbstractC0885aW) interfaceC00120o;
        if (this.A00.A0B.A03 != null) {
            abstractC0885aW.A02(this.A00.A0B.A03);
        }
        AnonymousClass27 anonymousClass27 = this.A00.A0B;
        int r3 = abstractC0885aW.A0G();
        String[] strArr = A02;
        if (strArr[4].length() != strArr[7].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[4] = "61YjDYRNNN";
        strArr2[7] = "vT3ubuaNP5";
        anonymousClass27.A00 = r3;
        this.A00.A08 = true;
        C0841Zn c0841Zn = this.A00;
        c0841Zn.A04 = c0841Zn.A05.A0F();
        if (this.A00.A04 != null) {
            int r2 = 0;
            if (!this.A00.A04.A0h()) {
                r2 = ((AbstractC0881aS) this.A00.A04).A0t();
            }
            if (r2 > 0) {
                C0463Kd chainer = new C0463Kd();
                if (chainer.A09(this.A00.A09, this.A00.A0B.A06, r2)) {
                    chainer.A08(this.A00.A09, true);
                    C0841Zn c0841Zn2 = this.A00;
                    c0841Zn2.A03 = chainer.A07(c0841Zn2.A09, this.A00.A0B.A0C, this.A00.A0B.A06);
                } else {
                    C0841Zn c0841Zn3 = this.A00;
                    String[] strArr3 = A02;
                    if (strArr3[4].length() != strArr3[7].length()) {
                        String[] strArr4 = A02;
                        strArr4[4] = "df15N9yr5s";
                        strArr4[7] = "rrfEFjVt4q";
                        chainer.A08(c0841Zn3.A09, false);
                    } else {
                        String[] strArr5 = A02;
                        strArr5[1] = "7AaEv1vCH3bw";
                        strArr5[5] = "Y1uo0lYkjhkOAjcvNvodbhiOq3C";
                        chainer.A08(c0841Zn3.A09, false);
                    }
                }
            }
        }
        if (this.A00.A03 != null) {
            ((AbstractC0881aS) this.A00.A04).A16(true);
            RewardedVideoAd.RewardedVideoLoadAdConfig loadAdConfig = this.A00.A03.buildLoadAdConfig().withFailOnCacheFailureEnabled(true).withRewardData(this.A00.A04.A0J()).withAdExperience(this.A00.A0B.A02).withAdListener(new RewardedVideoAdListener() { // from class: com.facebook.ads.redexgen.X.22
                public final void onAdClicked(com.facebook.ads.Ad ad) {
                }

                public final void onAdLoaded(com.facebook.ads.Ad ad) {
                    this.A00.A00.A0A.onAdLoaded(this.A00.A00.A0B.A00());
                }

                public final void onError(com.facebook.ads.Ad ad, AdError adError) {
                    this.A00.A00.A03 = null;
                    ((AbstractC0881aS) this.A00.A00.A04).A16(false);
                    this.A00.A00.A0A.onAdLoaded(this.A00.A00.A0B.A00());
                }

                public final void onLoggingImpression(com.facebook.ads.Ad ad) {
                }

                public final void onRewardedVideoClosed() {
                    this.A00.A00.A0A.onRewardedVideoClosed();
                    this.A00.A00.A07.A05();
                }

                public final void onRewardedVideoCompleted() {
                    this.A00.A00.A0A.onRewardedVideoCompleted();
                }
            }).build();
            this.A00.A03.loadAd(loadAdConfig);
            return;
        }
        this.A00.A0A.onAdLoaded(this.A00.A0B.A00());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00130p
    public final void A0G(JG jg) {
        this.A00.A0E(true);
        this.A00.A0B.A0B.A0E().A2i(LM.A01(this.A00.A01), jg.A03().getErrorCode(), jg.A04());
        this.A00.A0A.onError(this.A00.A0B.A00(), C0465Kf.A00(jg));
    }
}
