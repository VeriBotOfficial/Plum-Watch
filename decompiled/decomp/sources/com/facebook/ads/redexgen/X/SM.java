package com.facebook.ads.redexgen.X;

import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class SM extends AbstractC0579Ow {
    public static byte[] A0W;
    public static String[] A0X = {"zF", "YuhgBsbCJ4GENG72FYuTSQ3UxVCmrs0t", "RSfzcHToFNO8jc1tX2m0S0AZ0vbf9kKl", "p", "lGjhRdALEILVIUsiuWCm6MXJK2R8L6Co", "wXQvDYR5huLQKlTsBS5mG0rN7ygrQvR2", "AYgBJnzxyMi9rrwHO3oB8yOhTSWVLxNu", "3k2Jytm7iEKA6X2jmmGhgFSNDYaf4AHR"};
    public static final int A0Y;
    public static final int A0Z;
    public static final int A0a;
    public static final int A0b;
    public static final int A0c;
    public static final int A0d;
    public static final int A0e;
    public static final int A0f;
    public static final int A0g;
    public static final int A0h;
    public C1M A00;
    public C0472Kn A01;
    public EnumC0591Pj A02;
    public JX A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public final int A08;
    public final int A09;
    public final int A0A;
    public final int A0B;
    public final YA A0C;
    public final NR A0D;
    public final T3 A0E;
    public final P0 A0F;
    public final PS A0G;
    public final C0583Pa A0H;
    public final RX A0I;
    public final AnonymousClass76 A0J;
    public final AbstractC0559Ob A0K;
    public final AbstractC0545Nn A0L;
    public final MU A0M;
    public final MI A0N;
    public final MA A0O;
    public final M9 A0P;
    public final K2 A0Q;
    public final C0452Jr A0R;
    public final C0438Jb A0S;
    public final JT A0T;
    public final boolean A0U;
    public final boolean A0V;

    public static String A08(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0W, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 44);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0D() {
        A0W = new byte[]{-55, -43, -45, -108, -52, -57, -55, -53, -56, -43, -43, -47, -108, -57, -54, -39, -108, -49, -44, -38, -53, -40, -39, -38, -49, -38, -49, -57, -46, -108, -55, -46, -49, -55, -47, -53, -54, 27, 14, 32, 10, 27, 13, 14, 13, 8, 31, 18, 13, 14, 24};
    }

    static {
        A0D();
        A0b = (int) (C0477Ku.A02 * 48.0f);
        int r2 = C00522d.A01(-1, 77);
        A0Z = r2;
        A0g = (int) (C0477Ku.A02 * 26.0f);
        A0h = (int) (C0477Ku.A02 * 12.0f);
        A0d = (int) (C0477Ku.A02 * 12.0f);
        A0e = (int) (C0477Ku.A02 * 44.0f);
        A0c = (int) (C0477Ku.A02 * 8.0f);
        A0f = (int) (C0477Ku.A02 * 16.0f);
        A0a = C00522d.A01(r2, 90);
        A0Y = (int) (C0477Ku.A02 * 4.0f);
    }

    public SM(YA ya, InterfaceC0417If interfaceC0417If, AbstractC0881aS abstractC0881aS, C6Q c6q, MM mm, int r24, InterfaceC0501Lt interfaceC0501Lt, C0424In c0424In, int r27, int r28, int r29, boolean z, int r31, boolean z2, boolean z3, boolean z4, P0 p0) {
        C1M c1mA00;
        super(ya, mm, interfaceC0417If, abstractC0881aS, r24, z3, z4, interfaceC0501Lt);
        this.A04 = false;
        this.A05 = false;
        this.A07 = false;
        MA ma = new MA() { // from class: com.facebook.ads.redexgen.X.8x
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.AbstractC01858a
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(MD md) {
                this.A00.A07 = true;
            }
        };
        this.A0O = ma;
        MI r11 = new MI() { // from class: com.facebook.ads.redexgen.X.8q
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.AbstractC01858a
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(MJ mj) {
                if (!((AbstractC0579Ow) this.A00).A08.A07()) {
                    this.A00.A03();
                }
            }
        };
        this.A0N = r11;
        MU mu = new MU() { // from class: com.facebook.ads.redexgen.X.8l
            @Override // com.facebook.ads.redexgen.X.AbstractC01858a
            public final /* bridge */ /* synthetic */ void A03(C8Y c8y) {
            }
        };
        this.A0M = mu;
        M9 m9 = new M9() { // from class: com.facebook.ads.redexgen.X.8X
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.AbstractC01858a
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(AnonymousClass71 anonymousClass71) {
                this.A00.A0G(anonymousClass71);
                this.A00.A0F.ABO(anonymousClass71.A00());
            }
        };
        this.A0P = m9;
        AbstractC0559Ob abstractC0559Ob = new AbstractC0559Ob() { // from class: com.facebook.ads.redexgen.X.8E
            public static String[] A01 = {"WHlfg22LQewOceL2LP0nfjs", "MLczN6H9d0ts9YHCrKUbmxW9Pv4xX40Z", "bfgAoKxvo7gEuP52Z2EO408IJ8JPPLb2", "8W4TrLCVwT5pN341HhH6D3mP2byMMwpU", "ScQcjv0hvXE5sqpvLhFnJdo", "ew857MaMURY893GG0hi3zO6RFtTWvxkk", "kzrdBoT0QozH1fOZ2V6a3FXV0JrhAD1i", "6tn8KSSYbJPeTKsUVc3lRKjtLiYgy0EC"};

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.AbstractC01858a
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(AnonymousClass75 anonymousClass75) {
                this.A00.A0F.AB2(this.A00.A0I.getDuration());
                if (this.A00.A0P()) {
                    this.A00.A0L();
                    return;
                }
                SM sm = this.A00;
                String[] strArr = A01;
                if (strArr[6].charAt(31) == strArr[1].charAt(31)) {
                    throw new RuntimeException();
                }
                A01[2] = "b2r5SY6tJEDKh19k0rBQmCTxaUfC6Ghy";
                sm.A0F.AAf();
            }
        };
        this.A0K = abstractC0559Ob;
        C8C c8c = new C8C(this);
        this.A0L = c8c;
        this.A0C = ya;
        this.A0R = new C0452Jr(ya, c0424In);
        this.A0S = new C0438Jb(ya);
        this.A0A = r31;
        this.A0V = z2;
        this.A09 = r27;
        this.A0B = r28;
        this.A0F = p0;
        this.A08 = r29;
        this.A0U = z;
        this.A0G = new PS(ya, interfaceC0417If, super.A05);
        if (r28 == 1) {
            c1mA00 = super.A05.A0u().A01();
        } else {
            c1mA00 = super.A05.A0u().A00();
        }
        this.A00 = c1mA00;
        RX rx = new RX(ya);
        this.A0I = rx;
        rx.getEventBus().A03(ma, r11, mu, m9, abstractC0559Ob, c8c);
        this.A0J = new AnonymousClass76(ya, interfaceC0417If, rx, abstractC0881aS.A11());
        A0C();
        rx.setVideoURI(c6q.A0S(super.A05.A0v().A0D().A08()));
        A0B();
        C0682Sz c0682SzA05 = A05();
        this.A0D = c0682SzA05;
        JT jt = new JT(c0682SzA05, 400, 100, 0);
        this.A0T = jt;
        jt.A3U(true, false);
        this.A0Q = new K2(true);
        A0E();
        T3 cTAButton = c0682SzA05.getCTAButton();
        this.A0E = cTAButton;
        LV.A0G(1001, cTAButton);
        A0A();
        A09();
        c0682SzA05.bringToFront();
        if (IP.A1X(ya)) {
            ya.A0A().AGA(rx, super.A05.A11(), true);
        }
        if (IP.A1Y(ya)) {
            this.A0H = new C0583Pa(ya, interfaceC0417If, rx, super.A05.A11(), null);
        } else {
            this.A0H = null;
        }
    }

    private C0682Sz A05() {
        String strA08;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        if (super.A05.A0O().equals(A08(37, 14, 125))) {
            strA08 = EnumC0594Pm.A04.A02();
        } else {
            strA08 = A08(0, 37, 58);
        }
        C0682Sz c0682Sz = new C0682Sz(this.A0C, A0b, super.A05.A0v().A0E().A00() == C1I.A05, getColors(), super.A05.A0v().A0F().A06(), strA08, super.A07, super.A09, super.A0B, super.A08, super.A05.A0x());
        LV.A0G(1008, c0682Sz);
        c0682Sz.A0C(this.A0B);
        addView(c0682Sz, layoutParams);
        c0682Sz.setInfo(super.A05.A0v().A0E(), super.A05.A0v().A0F(), super.A05.A11(), super.A05.A0z().A01(), null);
        return c0682Sz;
    }

    private void A09() {
        this.A0S.A06(-1, A0Z);
        C0438Jb c0438Jb = this.A0S;
        int r0 = A0h;
        c0438Jb.setPadding(r0, r0, r0, r0);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, A0g);
        layoutParams.addRule(12);
        addView(this.A0S, layoutParams);
    }

    private void A0A() {
        C0452Jr c0452Jr = this.A0R;
        int r0 = A0d;
        c0452Jr.setPadding(r0, r0, r0, r0);
        int r1 = A0e;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(r1, r1);
        layoutParams.setMargins(0, AbstractC0500Ls.A00, A0c, 0);
        layoutParams.addRule(11);
        layoutParams.addRule(10);
        ViewGroup.LayoutParams videoViewParams = new RelativeLayout.LayoutParams(-1, -1);
        addView(this.A0I, videoViewParams);
        addView(this.A0R, layoutParams);
    }

    private void A0B() {
        postDelayed(new SP(this), IP.A0L(this.A0C));
    }

    private void A0C() {
        this.A0I.A0c(this.A0S);
        this.A0I.A0c(this.A0R);
        if (!TextUtils.isEmpty(super.A05.A0v().A0D().A07())) {
            C01506j c01506j = new C01506j(this.A0C);
            this.A0I.A0c(c01506j);
            c01506j.setImage(super.A05.A0v().A0D().A07());
        }
        this.A0I.A0c(new C6Z(this.A0C));
    }

    private final void A0E() {
        View expandableLayout = this.A0D.getExpandableLayout();
        if (expandableLayout != null) {
            JX jx = this.A03;
            if (jx != null) {
                this.A0Q.A0I(jx);
            }
            C1M c1mA01 = super.A05.A0u().A01();
            this.A0Q.A0I(new JV(this.A0D.getCTAButton(), 300, -1, c1mA01.A09(true)));
            int r2 = A0Z;
            int r0 = A0a;
            int r1 = A0Y;
            Drawable drawableA08 = LV.A08(r2, r0, r1);
            Drawable endDrawable = LV.A05(c1mA01.A08(true), r1);
            this.A0Q.A0I(new JY(this.A0D.getCTAButton(), 300, drawableA08, endDrawable));
            this.A0Q.A0I(new JW(expandableLayout, 150, false));
            this.A0Q.A9D(this.A0I);
            this.A0Q.A0H(2300);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0G(AnonymousClass71 anonymousClass71) {
        if (this.A0I.getState() == QY.A02 && IP.A1E(this.A0C)) {
            postDelayed(new SO(this, anonymousClass71), 5000L);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0579Ow
    public final void A0K() {
        C0472Kn c0472Kn = this.A01;
        if (c0472Kn != null) {
            c0472Kn.A07();
        }
        if (IP.A1X(this.A0C)) {
            this.A0C.A0A().AFz(this.A0I);
        }
        C0583Pa c0583Pa = this.A0H;
        if (c0583Pa != null) {
            c0583Pa.A0A();
        }
        RX rx = this.A0I;
        if (rx != null) {
            rx.getEventBus().A04(this.A0O, this.A0N, this.A0M, this.A0P, this.A0K, this.A0L);
            LV.A0H(this.A0I);
            this.A0I.A0V();
        }
        this.A0J.A0g();
        View[] viewArr = new View[3];
        viewArr[0] = this.A0I;
        C0438Jb c0438Jb = this.A0S;
        String[] strArr = A0X;
        if (strArr[0].length() == strArr[3].length()) {
            throw new RuntimeException();
        }
        A0X[2] = "4e1dr9g4n9kT22ZIdoKy0n8REVoGbgbF";
        viewArr[1] = c0438Jb;
        viewArr[2] = this.A0R;
        LV.A0Z(viewArr);
        super.A0B.A0V();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0579Ow
    public final void A0L() {
        this.A0C.A0E().A4C();
        this.A04 = true;
        LV.A0T(this);
        LV.A0H(this.A0I);
        LV.A0Z(this.A0I, this.A0S, this.A0R);
        Pair<PR, View> pairA03 = this.A0G.A03(this.A0E);
        View view = (View) pairA03.second;
        LV.A0G(1101, view);
        switch (C0580Ox.A00[((PR) pairA03.first).ordinal()]) {
            case 1:
                this.A0D.setVisibility(0);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.setMargins(0, AbstractC0500Ls.A00, 0, 0);
                layoutParams.addRule(2, this.A0D.getId());
                addView(view, layoutParams);
                break;
            case 2:
                LV.A0Z(this.A0D);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
                int r0 = A0f;
                layoutParams2.setMargins(r0, r0, r0, r0);
                addView(view, layoutParams2);
                break;
        }
        if (this.A08 == 0 && this.A0U) {
            if (this.A0V) {
                this.A0F.AG5();
            }
            C0472Kn c0472Kn = new C0472Kn(this.A0A, 100.0f, 100L, new Handler(Looper.getMainLooper()), new SN(this));
            this.A01 = c0472Kn;
            c0472Kn.A08();
            return;
        }
        this.A05 = true;
        this.A0F.ACw(true);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0579Ow
    public final void A0M() {
        this.A0I.A0b(EnumC0591Pj.A02, 20);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0579Ow
    public final void A0N(boolean z) {
        C0472Kn c0472Kn = this.A01;
        if (c0472Kn != null) {
            c0472Kn.A07();
        }
        if (this.A0I.A0i()) {
            return;
        }
        this.A02 = this.A0I.getVideoStartReason();
        this.A06 = z;
        this.A0I.A0e(false, 13);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0579Ow
    public final void A0O(boolean z) {
        EnumC0591Pj enumC0591Pj;
        C0472Kn c0472Kn = this.A01;
        if (c0472Kn != null && !c0472Kn.A06()) {
            C0472Kn c0472Kn2 = this.A01;
            if (A0X[5].charAt(17) != 'S') {
                throw new RuntimeException();
            }
            String[] strArr = A0X;
            strArr[7] = "pObqmm4LdTsqTcUgL7kozPbufRCkwYZC";
            strArr[6] = "5szeP9lNqMFVM0rzjOQcuK8NUDwg7u3G";
            c0472Kn2.A08();
        }
        if (this.A04 || this.A0I.getState() == QY.A06 || (enumC0591Pj = this.A02) == null) {
            return;
        }
        if (!this.A06 || z) {
            this.A0I.A0b(enumC0591Pj, 19);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0579Ow
    public final boolean A0P() {
        if (this.A08 != 2 && super.A05.A0v().A0O() && !this.A04) {
            return true;
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0579Ow
    public final boolean A0Q() {
        return this.A04;
    }

    public C1M getColors() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0579Ow
    public C0582Oz getFullScreenAdStyle() {
        return new C0582Oz(true, C0582Oz.A06, super.A05.A0u().A01(), T3.A08(super.A05), super.A05.A0u().A01().A07(true), super.A05.A0v().A0D().A07());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0579Ow
    public LN getTouchDataRecorder() {
        return super.A08;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0579Ow, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        C1M c1mA00;
        super.onConfigurationChanged(configuration);
        if (!this.A04) {
            if (configuration.orientation == 1) {
                c1mA00 = super.A05.A0u().A01();
            } else {
                AnonymousClass19 anonymousClass19A0u = super.A05.A0u();
                if (A0X[4].charAt(4) != 'R') {
                    throw new RuntimeException();
                }
                A0X[1] = "uYIsd2DhsQ91Wp0xmXJ9348eeMLtSRMf";
                c1mA00 = anonymousClass19A0u.A00();
            }
            this.A00 = c1mA00;
            this.A0E.setViewShowsOverMedia(true);
            this.A0E.setUpButtonColors(this.A00);
            this.A0D.A0C(configuration.orientation);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int r7, int r8, int r9, int r10) {
        super.onLayout(z, r7, r8, r9, r10);
        View expandableLayout = this.A0D.getExpandableLayout();
        if (expandableLayout != null && z && this.A03 == null) {
            JX jx = new JX(expandableLayout, 300, expandableLayout.getHeight(), 0);
            this.A03 = jx;
            this.A0Q.A0I(jx);
            this.A0Q.A0G();
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            A0O(false);
        } else {
            A0N(false);
        }
    }
}
