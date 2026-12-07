package com.facebook.ads.redexgen.X;

import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0831Zb implements C2T {
    public Drawable A00;
    public final /* synthetic */ C2S A01;

    public C0831Zb(C2S c2s) {
        this.A01 = c2s;
    }

    @Override // com.facebook.ads.redexgen.X.C2T
    public final Drawable A6E() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.C2T
    public final C2S A6F() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.C2T
    public final boolean A7d() {
        return this.A01.getPreventCornerOverlap();
    }

    @Override // com.facebook.ads.redexgen.X.C2T
    public final boolean A87() {
        return this.A01.getUseCompatPadding();
    }

    @Override // com.facebook.ads.redexgen.X.C2T
    public final void AFA(Drawable drawable) {
        this.A00 = drawable;
        this.A01.setBackgroundDrawable(drawable);
    }

    @Override // com.facebook.ads.redexgen.X.C2T
    public final void AFM(int r2, int r3) {
        if (r2 > this.A01.A01) {
            super/*android.widget.FrameLayout*/.setMinimumWidth(r2);
        }
        if (r3 > this.A01.A00) {
            super/*android.widget.FrameLayout*/.setMinimumHeight(r3);
        }
    }

    @Override // com.facebook.ads.redexgen.X.C2T
    public final void AFT(int r6, int r7, int r8, int r9) {
        this.A01.A05.set(r6, r7, r8, r9);
        C2S c2s = this.A01;
        super/*android.widget.FrameLayout*/.setPadding(c2s.A04.left + r6, this.A01.A04.top + r7, this.A01.A04.right + r8, this.A01.A04.bottom + r9);
    }
}
