package com.facebook.ads.redexgen.X;

import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class Ri extends C4Q<C0639Rg> {
    public final int A00;
    public final YA A01;
    public final T3 A02;
    public final List<String> A03;

    public Ri(YA ya, List<String> screenshotUrls, int r3, T3 t3) {
        this.A03 = screenshotUrls;
        this.A00 = r3;
        this.A01 = ya;
        this.A02 = t3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C4Q
    /* JADX INFO: renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final C0639Rg A0C(ViewGroup viewGroup, int r4) {
        C0640Rh c0640Rh = new C0640Rh(this.A01);
        if (IP.A13(this.A01)) {
            c0640Rh.setOnClickListener(new PT(this));
        }
        return new C0639Rg(c0640Rh);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C4Q
    /* JADX INFO: renamed from: A03, reason: merged with bridge method [inline-methods] */
    public final void A0E(C0639Rg c0639Rg, int r7) {
        String str = this.A03.get(r7);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -1);
        int leftMargin = this.A00;
        int r0 = leftMargin * 4;
        if (r7 == 0) {
            leftMargin = r0;
        }
        marginLayoutParams.setMargins(leftMargin, 0, r7 >= A0D() + (-1) ? this.A00 * 4 : this.A00, 0);
        c0639Rg.A0l().setLayoutParams(marginLayoutParams);
        c0639Rg.A0l().A00(str);
    }

    @Override // com.facebook.ads.redexgen.X.C4Q
    public final int A0D() {
        return this.A03.size();
    }
}
