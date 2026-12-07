package com.facebook.ads.redexgen.X;

import android.content.res.Configuration;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8B, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8B extends SH {
    public AbstractC0553Nv A00;
    public final ImageView A01;
    public final C5H A02;
    public final AtomicBoolean A03;
    public final AtomicBoolean A04;
    public final AtomicBoolean A05;

    public C8B(YA ya, MM mm, InterfaceC0417If interfaceC0417If, AbstractC0881aS abstractC0881aS, C6Q c6q, InterfaceC0501Lt interfaceC0501Lt) {
        super(ya, mm, interfaceC0417If, abstractC0881aS, c6q, interfaceC0501Lt);
        this.A02 = new SC(this);
        this.A04 = new AtomicBoolean(false);
        this.A03 = new AtomicBoolean(false);
        this.A05 = new AtomicBoolean(false);
        ImageView imageView = new ImageView(getContext());
        this.A01 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAdjustViewBounds(true);
        new T8(imageView, super.A03).A05(super.A01.A0v().A0D().A00(), super.A01.A0v().A0D().A01()).A06(new SB(this)).A07(super.A01.A0v().A0D().A07());
    }

    private AbstractC0553Nv A01(int r10) {
        if (this.A01.getParent() != null) {
            LV.A0J(this.A01);
        }
        return C0554Nw.A00(new C0556Ny(super.A03, super.A04, this.A08, super.A01, this.A01, this.A0A, this.A06).A0E(this.A07.getToolbarHeight()).A0H(this.A07).A0D(r10).A0K(), null, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A05() {
        if (this.A04.get() && this.A03.get()) {
            A0P();
        }
    }

    private void A06(int r6) {
        LV.A0J(this.A00);
        AbstractC0553Nv abstractC0553NvA01 = A01(r6);
        this.A00 = abstractC0553NvA01;
        C1M colors = abstractC0553NvA01.getColors();
        AbstractC0553Nv abstractC0553Nv = this.A00;
        LV.A0M(this, colors.A07(abstractC0553Nv != null && (abstractC0553Nv.A10() || (this.A00 instanceof AbstractC0681Sy))));
        this.A07.setFullscreen(this.A00.A10());
        this.A07.A06(colors, T3.A08(super.A01));
        addView(this.A00, 0, SH.A0E);
        AbstractC0553Nv abstractC0553Nv2 = this.A00;
        setUpFullscreenMode(abstractC0553Nv2 != null && abstractC0553Nv2.A10());
    }

    @Override // com.facebook.ads.redexgen.X.SH
    public final void A0Q() {
        LV.A0L(this.A00);
        LV.A0L(this.A07);
        this.A03.set(true);
        A05();
        int r1 = super.A01.A0v().A0D().A03();
        if (r1 > 0) {
            AbstractC0553Nv abstractC0553Nv = this.A00;
            if (abstractC0553Nv != null) {
                abstractC0553Nv.A0y();
            }
            A0R(r1, new SA(this));
            return;
        }
        this.A05.set(true);
        AbstractC0500Ls abstractC0500Ls = this.A07;
        int unskippableSeconds = getCloseButtonStyle();
        abstractC0500Ls.setToolbarActionMode(unskippableSeconds);
    }

    @Override // com.facebook.ads.redexgen.X.SH
    public final void A0S(C5J c5j) {
        c5j.A0N(this.A02);
        int orientation = c5j.A0J().getResources().getConfiguration().orientation;
        A06(orientation);
        addView(this.A07, new FrameLayout.LayoutParams(-1, this.A07.getToolbarHeight()));
        LV.A0H(this.A00);
        LV.A0H(this.A07);
    }

    @Override // com.facebook.ads.redexgen.X.SH
    public final boolean A0T() {
        AbstractC0553Nv abstractC0553Nv = this.A00;
        return abstractC0553Nv != null && abstractC0553Nv.A11(false);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0502Lu
    public final void ACJ(boolean z) {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0502Lu
    public final void ACj(boolean z) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCloseButtonStyle() {
        AbstractC0553Nv abstractC0553Nv = this.A00;
        if (abstractC0553Nv != null) {
            return abstractC0553Nv.getCloseButtonStyle();
        }
        return 0;
    }

    @Override // com.facebook.ads.redexgen.X.SH, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!super.A01.A0v().A0N()) {
            A06(configuration.orientation);
        }
    }

    @Override // com.facebook.ads.redexgen.X.SH, com.facebook.ads.redexgen.X.InterfaceC0502Lu
    public final void onDestroy() {
        if (IP.A1X(super.A03)) {
            super.A03.A0A().AFz(this.A01);
        }
        AbstractC0553Nv abstractC0553Nv = this.A00;
        if (abstractC0553Nv != null) {
            abstractC0553Nv.A0u();
        }
        super.onDestroy();
    }
}
