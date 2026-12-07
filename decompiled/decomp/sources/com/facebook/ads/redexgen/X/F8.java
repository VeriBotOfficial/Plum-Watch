package com.facebook.ads.redexgen.X;

import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class F8 extends AbstractC0882aT {
    public final YA A00;

    public F8(C00210x c00210x, List<UJ> list, YA ya) {
        super(c00210x, list, ya);
        this.A00 = ya;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C4Q
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final C0691Tj A0C(ViewGroup viewGroup, int r4) {
        return new C0691Tj(new M0(this.A00));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.view.View, com.facebook.ads.internal.api.AdNativeComponentView, com.facebook.ads.redexgen.X.M0] */
    @Override // com.facebook.ads.redexgen.X.AbstractC0882aT, com.facebook.ads.redexgen.X.C4Q
    /* JADX INFO: renamed from: A0H */
    public final void A0E(C0691Tj c0691Tj, int r6) {
        super.A0E(c0691Tj, r6);
        ?? r3 = (M0) c0691Tj.A0l();
        MC imageView = (MC) r3.getImageCardView();
        imageView.setImageDrawable(null);
        A0F(imageView, r6);
        UJ uj = ((AbstractC0882aT) this).A01.get(r6);
        uj.A11().A0G(this.A00);
        uj.A1N(r3, r3);
    }
}
