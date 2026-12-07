package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class EF extends ZB {
    public final /* synthetic */ EE A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EF(EE ee, Context context) {
        super(context);
        this.A00 = ee;
    }

    @Override // com.facebook.ads.redexgen.X.ZB, com.facebook.ads.redexgen.X.AbstractC01104p
    public final void A0I(View view, C01124r c01124r, C01084n c01084n) {
        EE ee = this.A00;
        int[] r1 = ee.A0H(((AbstractC0826Yw) ee).A00.getLayoutManager(), view);
        int time = r1[0];
        int dy = r1[1];
        int dx = A0M(Math.max(Math.abs(time), Math.abs(dy)));
        if (dx > 0) {
            c01084n.A04(time, dy, dx, ((ZB) this).A04);
        }
    }

    @Override // com.facebook.ads.redexgen.X.ZB
    public final float A0J(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }

    @Override // com.facebook.ads.redexgen.X.ZB
    public final int A0L(int r3) {
        return Math.min(100, super.A0L(r3));
    }
}
