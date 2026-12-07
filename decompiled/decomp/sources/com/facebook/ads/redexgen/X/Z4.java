package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class Z4 implements InterfaceC01184x {
    public final /* synthetic */ AbstractC00994c A00;

    public Z4(AbstractC00994c abstractC00994c) {
        this.A00 = abstractC00994c;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01184x
    public final View A6H(int r2) {
        return this.A00.A0t(r2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01184x
    public final int A6J(View view) {
        return this.A00.A0n(view) + ((C01004d) view.getLayoutParams()).rightMargin;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01184x
    public final int A6K(View view) {
        return this.A00.A0k(view) - ((C01004d) view.getLayoutParams()).leftMargin;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01184x
    public final int A7S() {
        return this.A00.A0h() - this.A00.A0f();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01184x
    public final int A7T() {
        return this.A00.A0e();
    }
}
