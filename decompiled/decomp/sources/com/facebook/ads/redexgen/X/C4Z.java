package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4Z, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class C4Z {
    @Deprecated
    private final void A00(Rect rect, int r3, ED ed) {
        rect.set(0, 0, 0, 0);
    }

    public final void A01(Rect rect, View view, ED ed, C01124r c01124r) {
        A00(rect, ((C01004d) view.getLayoutParams()).A00(), ed);
    }
}
