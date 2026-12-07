package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0e, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C00040e extends C2O implements J2 {
    public C02179j A00;
    public List<PC> A01;

    public C00040e(YA ya) {
        super(ya);
        this.A00 = new C02179j(this, 1, null, null, null);
    }

    public final void A23(C0609Qb c0609Qb) {
        C02179j c02179j = this.A00;
        if (c02179j != null) {
            c02179j.A0d(c0609Qb);
        }
    }

    public C02179j getCarouselCardBehaviorHelper() {
        return this.A00;
    }

    public void setCardsInfo(ArrayList arrayList) {
        this.A01 = arrayList;
        this.A00.A0e(arrayList);
    }
}
