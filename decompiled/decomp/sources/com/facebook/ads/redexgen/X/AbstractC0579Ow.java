package com.facebook.ads.redexgen.X;

import android.content.res.Configuration;
import android.widget.RelativeLayout;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ow, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC0579Ow extends RelativeLayout {
    public boolean A00;
    public final int A01;
    public final AbstractC0608Qa A02;
    public final boolean A03;
    public final boolean A04;
    public final AbstractC0881aS A05;
    public final YA A06;
    public final InterfaceC0417If A07;
    public final LN A08;
    public final InterfaceC0501Lt A09;
    public final MM A0A;
    public final C0609Qb A0B;

    public abstract void A0K();

    public abstract void A0L();

    public abstract void A0M();

    public abstract void A0N(boolean z);

    public abstract void A0O(boolean z);

    public abstract boolean A0P();

    public abstract boolean A0Q();

    public abstract C0582Oz getFullScreenAdStyle();

    public AbstractC0579Ow(YA ya, MM mm, InterfaceC0417If interfaceC0417If, AbstractC0881aS abstractC0881aS, int r8, boolean z, boolean z2, InterfaceC0501Lt interfaceC0501Lt) {
        super(ya);
        this.A08 = new LN();
        this.A00 = false;
        ST st = new ST(this);
        this.A02 = st;
        this.A01 = r8;
        this.A06 = ya;
        this.A04 = z;
        this.A03 = z2;
        this.A09 = interfaceC0501Lt;
        this.A0A = mm;
        this.A05 = abstractC0881aS;
        this.A07 = interfaceC0417If;
        C0609Qb c0609Qb = new C0609Qb(this, 1, new WeakReference(st), ya);
        this.A0B = c0609Qb;
        c0609Qb.A0W(abstractC0881aS.A0C());
        c0609Qb.A0X(abstractC0881aS.A0D());
    }

    public final void A03() {
        if (!this.A00) {
            this.A0B.A0U();
            this.A00 = true;
        }
    }

    public AbstractC0881aS getAdDataBundle() {
        return this.A05;
    }

    public C0609Qb getAdViewabilityChecker() {
        return this.A0B;
    }

    public LN getTouchDataRecorder() {
        return this.A08;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }
}
