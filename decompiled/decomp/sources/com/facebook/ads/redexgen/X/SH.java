package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.view.FullScreenAdToolbar;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class SH extends FrameLayout implements InterfaceC0502Lu {
    public static String[] A0D = {"2Xyaln6pEv", "U0a3JqFqqkDVhXbmlhDLXicSxteMexx", "xzpI97Jg3aS17fwtqg1jZWsfReheMZxV", "0HUxaz9ggnFIA", "Uunhkc3", "kqN9", "fWeU9xYsODnan54TmlbSL1hNy6Lef7fu", "qbKhPFfRzVPGu"};
    public static final RelativeLayout.LayoutParams A0E = new RelativeLayout.LayoutParams(-1, -1);
    public boolean A00;
    public final AbstractC0881aS A01;
    public final C6Q A02;
    public final YA A03;
    public final InterfaceC0417If A04;
    public final C0424In A05;
    public final LN A06;
    public final AbstractC0500Ls A07;
    public final InterfaceC0501Lt A08;
    public final MM A09;
    public final C0609Qb A0A;
    public final LI A0B;
    public final AbstractC0608Qa A0C;

    public abstract void A0Q();

    public abstract void A0S(C5J c5j);

    public abstract boolean A0T();

    public SH(YA ya, MM mm, InterfaceC0417If interfaceC0417If, AbstractC0881aS abstractC0881aS, C6Q c6q, InterfaceC0501Lt interfaceC0501Lt) {
        super(ya);
        SL sl = new SL(this);
        this.A0C = sl;
        this.A06 = new LN();
        this.A00 = false;
        this.A03 = ya;
        this.A09 = mm;
        this.A04 = interfaceC0417If;
        this.A01 = abstractC0881aS;
        this.A02 = c6q;
        this.A08 = interfaceC0501Lt;
        this.A05 = new C0424In(abstractC0881aS.A11(), interfaceC0417If);
        C0609Qb c0609Qb = new C0609Qb(this, 1, new WeakReference(sl), ya);
        this.A0A = c0609Qb;
        c0609Qb.A0W(abstractC0881aS.A0C());
        c0609Qb.A0X(abstractC0881aS.A0D());
        this.A07 = A0N();
        LI r1 = new LI(this);
        this.A0B = r1;
        r1.A05(LH.A03);
    }

    private FullScreenAdToolbar A0N() {
        FullScreenAdToolbar fullScreenAdToolbar = new FullScreenAdToolbar(this.A03, this.A08, this.A05, 1, this.A01.A0p());
        fullScreenAdToolbar.setFullscreen(true);
        int r3 = this.A01.A0v().A0D().A03();
        fullScreenAdToolbar.setPageDetails(this.A01.A0z(), this.A01.A11(), r3, this.A01.A10());
        fullScreenAdToolbar.A06(this.A01.A0u().A01(), T3.A08(this.A01));
        if (r3 < 0) {
            C1D c1dA0v = this.A01.A0v();
            int unskippableSeconds = A0D[4].length();
            if (unskippableSeconds == 31) {
                throw new RuntimeException();
            }
            A0D[5] = "3phQ";
            if (c1dA0v.A0M()) {
                fullScreenAdToolbar.setToolbarActionMode(4);
            }
        }
        fullScreenAdToolbar.setToolbarListener(new SI(this));
        return fullScreenAdToolbar;
    }

    private void A0O() {
        if (this.A01.A0v().A0P()) {
            P3 p3A0B = new P1(this.A03, this.A01.A0v().A0E(), this.A01.A0z()).A08(this.A01.A0u().A01()).A0B();
            C0426Ip.A04(p3A0B, this.A05, EnumC0423Im.A0U);
            addView(p3A0B, A0E);
            p3A0B.A04(new SJ(this));
            return;
        }
        A0Q();
    }

    public final void A0P() {
        if (!this.A00) {
            this.A0A.A0U();
            this.A00 = true;
        }
    }

    public final void A0R(int r3, K8 k8) {
        new C0472Kn(r3, new SK(this, r3, k8)).A08();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0502Lu
    public final void A9C(Intent intent, Bundle bundle, C5J c5j) {
        this.A08.A3Q(this, A0E);
        A0S(c5j);
        A0O();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0502Lu
    public final void AEt(Bundle bundle) {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0502Lu
    public String getCurrentClientToken() {
        return this.A01.A11();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0502Lu
    public final boolean onActivityResult(int r2, int r3, Intent intent) {
        return false;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    public void onDestroy() {
        this.A0B.A03();
        if (!TextUtils.isEmpty(this.A01.A11())) {
            this.A04.A9J(this.A01.A11(), new NL().A03(this.A0A).A02(this.A06).A05());
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.A06.A06(this.A03, motionEvent, this, this);
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void setListener(InterfaceC0501Lt interfaceC0501Lt) {
    }

    public void setUpFullscreenMode(boolean z) {
        LH lh;
        if (Build.VERSION.SDK_INT < 19) {
            return;
        }
        if (z) {
            lh = LH.A04;
        } else {
            lh = LH.A03;
        }
        this.A0B.A05(lh);
    }
}
