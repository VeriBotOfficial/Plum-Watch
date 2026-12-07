package com.facebook.ads.redexgen.X;

import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9D, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9D extends AbstractC0681Sy implements MB {
    public static byte[] A0F;
    public static String[] A0G = {"QUFYIN7o4MSHfMbcaqgxGqdg8oING", "Qixa92rp7KQSHPhBId3L5m9SXc6gxNRP", "TUKhftCqFUFv9xNbjbPA3CLhBIkdW", "aNiMBj1VMT3xct4Co4hWzqTsg", "QYSCqyZ4CS", "VjIbmM2G6pRRrYhuKIf6SOzC6eQUF7eo", "KFJXOgKoK7JNlCBWMf", "dachHr6cLZKwbIDqTeRsc0FgbmZCJ"};
    public View A00;
    public View A01;
    public YA A02;
    public C0472Kn A03;
    public AbstractC0500Ls A04;
    public PS A05;
    public JT A06;
    public boolean A07;
    public boolean A08;
    public final InterfaceC0501Lt A09;
    public final InterfaceC0538Nf A0A;
    public final C0539Ng A0B;
    public final RX A0C;
    public final C0438Jb A0D;
    public final AtomicBoolean A0E;

    public static String A03(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0F, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 13);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        A0F = new byte[]{-53, -60, -39, -56, -30, -42, -41, -60, -43, -41, -52, -47, -54, -30, -60, -47, -52, -48, -60, -41, -52, -46, -47, -42, -30, -45, -49, -60, -36, -56, -57, -51, -48, -44, -58, -32, -45, -58, -40, -62, -45, -59, -32, -44, -60, -45, -58, -58, -49, -32, -44, -55, -48, -40, -49, -53, -75, -57, -45, -71, -62, -72, -45, -73, -75, -58, -72, -45, -57, -68, -61, -53, -62};
    }

    static {
        A08();
    }

    public C9D(C0557Nz c0557Nz) {
        super(c0557Nz, false);
        this.A0E = new AtomicBoolean(false);
        this.A08 = false;
        this.A07 = false;
        this.A02 = c0557Nz.A05();
        this.A04 = c0557Nz.A08();
        View view = new View(this.A02);
        this.A01 = view;
        LV.A0K(view);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(0, 0);
        layoutParams.addRule(13);
        addView(this.A01, layoutParams);
        A05();
        InterfaceC0501Lt interfaceC0501LtA09 = c0557Nz.A09();
        this.A09 = interfaceC0501LtA09;
        C0547Np.A00(c0557Nz.A05(), this, getAdInfo().A0D().A07());
        RX rxA01 = A01(c0557Nz);
        this.A0C = rxA01;
        getAdDetailsView().bringToFront();
        C0438Jb c0438JbA02 = A02(c0557Nz);
        this.A0D = c0438JbA02;
        A13();
        this.A05 = new PS(this.A02, c0557Nz.A06(), getAdDataBundle());
        C0679Sw c0679Sw = new C0679Sw(this);
        this.A0A = c0679Sw;
        this.A0B = new C0539Ng(c0557Nz, getAdDataBundle(), rxA01, c0438JbA02, getAdDetailsView(), interfaceC0501LtA09, c0679Sw);
        if (IP.A19(getAdContextWrapper())) {
            NO.A00(rxA01.getVideoImplView(), IP.A1A(getAdContextWrapper()), new O1(this));
        }
    }

    private RX A01(C0557Nz c0557Nz) {
        RX rx = (RX) c0557Nz.A02();
        int r6 = A12(c0557Nz.A08());
        ImageView imageView = (ImageView) c0557Nz.A03();
        int r5 = AbstractC0681Sy.A0D;
        int r2 = AbstractC0681Sy.A0D;
        int toolbarHeight = AbstractC0681Sy.A0D;
        imageView.setPadding(r5, r2, toolbarHeight, AbstractC0681Sy.A0D);
        int toolbarHeight2 = AbstractC0681Sy.A0E;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(toolbarHeight2, AbstractC0681Sy.A0E);
        int toolbarHeight3 = AbstractC0681Sy.A0C;
        layoutParams.setMargins(0, r6, toolbarHeight3, 0);
        layoutParams.addRule(11);
        layoutParams.addRule(10);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams2.addRule(13);
        addView(rx, layoutParams2);
        rx.addView(imageView, layoutParams);
        return rx;
    }

    private C0438Jb A02(C0557Nz c0557Nz) {
        C0438Jb c0438JbA0A = c0557Nz.A0A();
        c0438JbA0A.A06(-1, AbstractC0681Sy.A09);
        c0438JbA0A.setPadding(AbstractC0681Sy.A0H, AbstractC0681Sy.A0H, AbstractC0681Sy.A0H, AbstractC0681Sy.A0H);
        RelativeLayout.LayoutParams progressBarLayoutParams = new RelativeLayout.LayoutParams(-1, AbstractC0681Sy.A0G);
        progressBarLayoutParams.addRule(12);
        addView(c0438JbA0A, progressBarLayoutParams);
        return c0438JbA0A;
    }

    private void A04() {
        if (getAnimationPlugin() != null) {
            getAnimationPlugin().A0E();
            this.A0C.A0d(getAnimationPlugin());
        }
    }

    private void A05() {
        AbstractC0500Ls abstractC0500Ls = this.A04;
        if (abstractC0500Ls == null) {
            return;
        }
        this.A06 = new JT(abstractC0500Ls, 400, -abstractC0500Ls.getToolbarHeight(), 0);
    }

    private void A06() {
        new C0424In(getAdDataBundle().A11(), getAdEventManager()).A04(EnumC0423Im.A0r, null);
        if (!getAdInfo().A0O()) {
            return;
        }
        this.A0E.set(true);
        LV.A0T(this);
        LV.A0H(this.A0C);
        LV.A0Z(this.A0C, this.A0D, this.A0B, this.A00);
        LV.A0L(this.A04);
        PS ps = this.A05;
        T3 ctaButton = getCtaButton();
        String[] strArr = A0G;
        if (strArr[2].length() != strArr[0].length()) {
            throw new RuntimeException();
        }
        A0G[3] = "FxfG3zWETYKhpCEsP1aqGpvXk";
        Pair<PR, View> pairA03 = ps.A03(ctaButton);
        this.A00 = (View) pairA03.second;
        switch (O2.A00[((PR) pairA03.first).ordinal()]) {
            case 1:
                getAdDetailsView().setVisibility(0);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.setMargins(0, A12(this.A04), 0, 0);
                layoutParams.addRule(2, getAdDetailsView().getId());
                addView(this.A00, layoutParams);
                break;
            case 2:
                LV.A0Z(getAdDetailsView());
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams2.setMargins(AbstractC0681Sy.A0F, AbstractC0681Sy.A0F, AbstractC0681Sy.A0F, AbstractC0681Sy.A0F);
                addView(this.A00, layoutParams2);
                break;
        }
        if (getAdInfo().A0G().A00() >= 0) {
            this.A07 = true;
            AbstractC0500Ls abstractC0500Ls = this.A04;
            if (abstractC0500Ls != null) {
                abstractC0500Ls.setToolbarActionMode(2);
                this.A04.setProgressImmediate(0.0f);
            }
            C0472Kn c0472Kn = new C0472Kn((int) getAdInfo().A0G().A00(), 20.0f, 20L, new Handler(Looper.getMainLooper()), new C0678Sv(this));
            this.A03 = c0472Kn;
            c0472Kn.A08();
        }
    }

    private void A07() {
        JT jt = this.A06;
        if (jt != null) {
            jt.A3U(true, false);
        }
        if (getAdDetailsAnimation() != null) {
            getAdDetailsAnimation().A3U(true, false);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0553Nv
    public final void A0B(AnonymousClass75 anonymousClass75) {
        super.A0B(anonymousClass75);
        A06();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0553Nv
    public final void A0C(AnonymousClass71 anonymousClass71) {
        super.A0C(anonymousClass71);
        int videoLengthMs = anonymousClass71.A00();
        int duration = this.A0C.getDuration() - videoLengthMs;
        if (getAnimationPlugin() != null) {
            int videoLengthMs2 = A0G[1].charAt(18);
            if (videoLengthMs2 != 51) {
                throw new RuntimeException();
            }
            A0G[5] = "xiBnzSw2W6K3rvYkwdUGMYXv5m3ZqRWR";
            if (duration < 3000 && getAnimationPlugin().A0J()) {
                getAnimationPlugin().A0F();
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0553Nv
    public final void A0u() {
        super.A0u();
        A04();
        this.A04 = null;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0681Sy, com.facebook.ads.redexgen.X.AbstractC0553Nv
    public final void A0z(C1D c1d, String str, double d, Bundle bundle) {
        super.A0z(c1d, str, d, bundle);
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (!bundle.getBoolean(A03(0, 31, 118), false)) {
            A07();
        }
        if (bundle.getBoolean(A03(55, 18, 103), false)) {
            A06();
        }
        if (bundle.getBoolean(A03(31, 24, 116), false)) {
            C0539Ng c0539Ng = this.A0B;
            if (A0G[1].charAt(18) != '3') {
                throw new RuntimeException();
            }
            String[] strArr = A0G;
            strArr[2] = "jjtMTZWEM7Dg1szUnnnmuTjwvMhej";
            strArr[0] = "cexdZia4vusGbXInA5fVVHDcQrSB4";
            c0539Ng.A07(this);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0553Nv
    public final boolean A10() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004a  */
    @Override // com.facebook.ads.redexgen.X.AbstractC0553Nv
    public final boolean A11(boolean z) {
        boolean zA0O;
        if (!z || this.A08) {
            zA0O = getAdInfo().A0O();
            if (A0G[5].charAt(17) != 'k') {
                A0G[1] = "YRUjLZqfjvY5EOxU383ujQcW8j7gUgor";
                if (!zA0O && !this.A0E.get()) {
                    this.A0C.A0a(EnumC0587Pe.A08);
                    return true;
                }
            }
        } else {
            boolean z2 = this.A0E.get();
            String[] strArr = A0G;
            if (strArr[7].length() != strArr[4].length()) {
                String[] strArr2 = A0G;
                strArr2[2] = "IfEmWBIDBUNw5tL7YhS4lNzldGhzw";
                strArr2[0] = "8CoNQoXVMdzgwU1krh95bRLsSKKH4";
                if (!z2) {
                    this.A0B.A07(this);
                    return true;
                }
                zA0O = getAdInfo().A0O();
                if (A0G[5].charAt(17) != 'k') {
                    A0G[1] = "YRUjLZqfjvY5EOxU383ujQcW8j7gUgor";
                    return !zA0O ? false : false;
                }
            }
        }
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0681Sy
    public final void A13() {
        super.A13();
        if (getAnimationPlugin() != null) {
            getAnimationPlugin().A9D(this.A0C);
        }
    }

    public final boolean A14() {
        return getAdInfo().A0O();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0553Nv
    public int getCloseButtonStyle() {
        if (this.A07) {
            return 2;
        }
        if (A14() && !this.A0E.get()) {
            return 1;
        }
        return super.getCloseButtonStyle();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0681Sy, com.facebook.ads.redexgen.X.AbstractC0553Nv, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }
}
