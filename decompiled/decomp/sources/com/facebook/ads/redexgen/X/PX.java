package com.facebook.ads.redexgen.X;

import android.util.AttributeSet;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class PX extends RelativeLayout implements InterfaceC0592Pk {
    public RX A00;

    public PX(YA ya) {
        super(ya);
    }

    public PX(YA ya, AttributeSet attributeSet, int r5) {
        super(ya, attributeSet, r5);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
        setLayoutParams(params);
    }

    public void A07() {
    }

    public void A08() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0592Pk
    public final void A9D(RX rx) {
        this.A00 = rx;
        A07();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0592Pk
    public final void AG0(RX rx) {
        A08();
        this.A00 = null;
    }

    public RX getVideoView() {
        return this.A00;
    }
}
