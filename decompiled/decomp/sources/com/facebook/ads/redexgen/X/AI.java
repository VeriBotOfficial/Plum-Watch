package com.facebook.ads.redexgen.X;

import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class Ai extends ZB {
    public final /* synthetic */ C0234Ab A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.ZB
    public final int A0O(View view, int r10) {
        AbstractC00994c abstractC00994cA08 = A08();
        if (!abstractC00994cA08.A24()) {
            return 0;
        }
        C01004d c01004d = (C01004d) view.getLayoutParams();
        return A0N(abstractC00994cA08.A0k(view) - c01004d.leftMargin, abstractC00994cA08.A0n(view) + c01004d.rightMargin, abstractC00994cA08.A0e(), abstractC00994cA08.A0h() - abstractC00994cA08.A0f(), r10) + this.A00.A02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ai(C0234Ab c0234Ab, YA ya) {
        super(ya);
        this.A00 = c0234Ab;
    }

    @Override // com.facebook.ads.redexgen.X.ZB
    public final float A0J(DisplayMetrics displayMetrics) {
        return this.A00.A00 / displayMetrics.densityDpi;
    }

    @Override // com.facebook.ads.redexgen.X.ZB
    public final int A0K() {
        return -1;
    }

    @Override // com.facebook.ads.redexgen.X.ZB
    public final PointF A0P(int r2) {
        return this.A00.A4L(r2);
    }
}
