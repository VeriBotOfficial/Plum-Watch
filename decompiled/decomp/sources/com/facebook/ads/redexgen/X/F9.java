package com.facebook.ads.redexgen.X;

import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class F9 extends AbstractC0882aT {
    public final YA A00;
    public final J6 A01;

    public F9(YA ya, C00210x c00210x, List<UJ> list, J6 j6) {
        super(c00210x, list, ya);
        this.A00 = ya;
        this.A01 = j6 == null ? new J6() : j6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C4Q
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final C0691Tj A0C(ViewGroup viewGroup, int r5) {
        return new C0691Tj(new C0503Lv(this.A00, this.A01));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View, com.facebook.ads.internal.api.AdNativeComponentView, com.facebook.ads.redexgen.X.Lv, java.lang.Object] */
    @Override // com.facebook.ads.redexgen.X.AbstractC0882aT, com.facebook.ads.redexgen.X.C4Q
    /* JADX INFO: renamed from: A0H */
    public final void A0E(C0691Tj c0691Tj, int r5) {
        super.A0E(c0691Tj, r5);
        ?? r2 = (C0503Lv) c0691Tj.A0l();
        A0F(r2.getImageCardView(), r5);
        if (((AbstractC0882aT) this).A01.get(r5) != null) {
            r2.setTitle(((AbstractC0882aT) this).A01.get(r5).getAdHeadline());
            r2.setSubtitle(((AbstractC0882aT) this).A01.get(r5).getAdLinkDescription());
            r2.setButtonText(((AbstractC0882aT) this).A01.get(r5).getAdCallToAction());
        }
        UJ uj = ((AbstractC0882aT) this).A01.get(r5);
        ArrayList arrayList = new ArrayList();
        arrayList.add(r2);
        uj.A1O(r2, r2, arrayList);
    }
}
