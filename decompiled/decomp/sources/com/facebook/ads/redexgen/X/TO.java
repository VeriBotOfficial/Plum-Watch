package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.transition.ChangeBounds;
import android.transition.Explode;
import android.transition.TransitionSet;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class TO extends MR {
    public static final int A03 = (int) (C0477Ku.A02 * 8.0f);
    public final RelativeLayout A00;
    public final C2G A01;
    public final YA A02;

    public TO(YA ya, InterfaceC0417If interfaceC0417If, String str, C1X c1x, InterfaceC0502Lu interfaceC0502Lu, InterfaceC0501Lt interfaceC0501Lt) {
        super(ya, interfaceC0417If, str, c1x, interfaceC0502Lu, interfaceC0501Lt);
        this.A02 = ya;
        this.A01 = C2H.A00(ya.A01());
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        this.A00 = relativeLayout;
        addView(relativeLayout, new RelativeLayout.LayoutParams(-1, -1));
        LV.A0M(relativeLayout, -1728053248);
        relativeLayout.setOnClickListener(new MW(this));
    }

    public static RelativeLayout.LayoutParams A0B(boolean z) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, z ? -1 : -2);
        layoutParams.addRule(12);
        return layoutParams;
    }

    private void A0C() {
        if (Build.VERSION.SDK_INT >= 21) {
            TransitionSet transitionSet = new TransitionSet();
            transitionSet.setOrdering(0);
            transitionSet.addTransition(new ChangeBounds()).addTransition(new Explode());
            LV.A0V(this, transitionSet);
            return;
        }
        LV.A0T(this);
    }

    @Override // com.facebook.ads.redexgen.X.MR
    public final void A0L() {
        C2K c2kA0A = this.A01.A0A();
        C0514Mg c0514Mg = new C0514Mg(this.A02);
        c0514Mg.setInfo(EnumC0486Ld.HIDE_AD, this.A01.A0H(), this.A01.A0G());
        c0514Mg.setOnClickListener(new MX(this));
        C2K c2kA0B = this.A01.A0B();
        C0514Mg c0514Mg2 = new C0514Mg(this.A02);
        c0514Mg2.setInfo(EnumC0486Ld.REPORT_AD, this.A01.A0L(), this.A01.A0K());
        c0514Mg2.setOnClickListener(new MY(this));
        C0514Mg c0514Mg3 = new C0514Mg(this.A02);
        c0514Mg3.setInfo(EnumC0486Ld.AD_CHOICES_ICON, this.A01.A0M(), "");
        c0514Mg3.setOnClickListener(new MZ(this));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setClickable(true);
        linearLayout.setOrientation(1);
        int r2 = A03;
        linearLayout.setPadding(r2 * 2, r2, r2 * 2, r2);
        LV.A0M(linearLayout, -1);
        if (!c2kA0A.A05().isEmpty()) {
            linearLayout.addView(c0514Mg, layoutParams);
        }
        if (!c2kA0B.A05().isEmpty()) {
            linearLayout.addView(c0514Mg2, layoutParams);
        }
        linearLayout.addView(c0514Mg3, layoutParams);
        A0C();
        this.A00.removeAllViews();
        this.A00.addView(linearLayout, A0B(false));
    }

    @Override // com.facebook.ads.redexgen.X.MR
    public final void A0M() {
        LV.A0I(this);
        this.A00.removeAllViews();
        LV.A0J(this);
    }

    @Override // com.facebook.ads.redexgen.X.MR
    public final void A0N(C2K c2k, C2I r7) {
        String strA0E;
        int r0;
        if (r7 == C2I.A04) {
            return;
        }
        boolean z = r7 == C2I.A05;
        MP mp = new MP(this.A02, this.A0B);
        if (z) {
            strA0E = this.A01.A0F();
        } else {
            strA0E = this.A01.A0E();
        }
        MP mpA0E = mp.A0I(strA0E).A0H(this.A01.A0D()).A0F(c2k.A04()).A0E(z ? EnumC0486Ld.REPORT_AD : EnumC0486Ld.HIDE_AD);
        if (z) {
            r0 = -552389;
        } else {
            r0 = -13272859;
        }
        MQ adHiddenView = mpA0E.A0D(r0).A0G(this.A0A != null ? this.A0A.A01() : "").A0M();
        LV.A0M(adHiddenView, -1);
        LV.A0T(this);
        this.A00.removeAllViews();
        this.A00.addView(adHiddenView, A0B(true));
    }

    @Override // com.facebook.ads.redexgen.X.MR
    public final void A0O(C2K c2k, C2I r12) {
        String strA0H;
        boolean z = r12 == C2I.A05;
        YA ya = this.A02;
        MT mt = this.A0B;
        if (z) {
            strA0H = this.A01.A0L();
        } else {
            strA0H = this.A01.A0H();
        }
        C0516Mj c0516Mj = new C0516Mj(ya, c2k, mt, strA0H, z ? EnumC0486Ld.REPORT_AD : EnumC0486Ld.HIDE_AD);
        c0516Mj.setClickable(true);
        LV.A0M(c0516Mj, -1);
        int r2 = A03;
        c0516Mj.setPadding(r2 * 2, r2, r2 * 2, r2);
        A0C();
        this.A00.removeAllViews();
        this.A00.addView(c0516Mj, A0B(false));
    }

    @Override // com.facebook.ads.redexgen.X.MR
    public final boolean A0P() {
        return false;
    }
}
