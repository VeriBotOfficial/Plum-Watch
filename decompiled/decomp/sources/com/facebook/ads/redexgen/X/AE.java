package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AE extends RX {
    public AE(YA ya) {
        super(ya);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public final void onMeasure(int r3, int r4) {
        int newWidthSpec = View.MeasureSpec.getMode(r3);
        if (newWidthSpec == 1073741824) {
            r4 = r3;
        } else {
            int newWidthSpec2 = View.MeasureSpec.getMode(r4);
            if (newWidthSpec2 == 1073741824) {
                r3 = r4;
            }
        }
        super.onMeasure(r3, r4);
    }
}
