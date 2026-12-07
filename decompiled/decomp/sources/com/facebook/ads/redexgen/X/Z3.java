package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class Z3 implements InterfaceC01184x {
    public final /* synthetic */ AbstractC00994c A00;

    public Z3(AbstractC00994c abstractC00994c) {
        this.A00 = abstractC00994c;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01184x
    public final View A6H(int r2) {
        return this.A00.A0t(r2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01184x
    public final int A6J(View view) {
        return this.A00.A0j(view) + ((C01004d) view.getLayoutParams()).bottomMargin;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01184x
    public final int A6K(View view) {
        return this.A00.A0o(view) - ((C01004d) view.getLayoutParams()).topMargin;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01184x
    public final int A7S() {
        return this.A00.A0X() - this.A00.A0d();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01184x
    public final int A7T() {
        return this.A00.A0g();
    }
}
