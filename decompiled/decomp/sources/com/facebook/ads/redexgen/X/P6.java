package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class P6 {
    public final int[] A00(View view, int r6, int r7) {
        C01004d c01004d = (C01004d) view.getLayoutParams();
        int childHeightSpec = ViewGroup.getChildMeasureSpec(r6, view.getPaddingLeft() + view.getPaddingRight(), c01004d.width);
        int childWidthSpec = view.getPaddingTop();
        view.measure(childHeightSpec, ViewGroup.getChildMeasureSpec(r7, childWidthSpec + view.getPaddingBottom(), c01004d.height));
        int childWidthSpec2 = view.getMeasuredWidth();
        int childWidthSpec3 = view.getMeasuredHeight();
        return new int[]{childWidthSpec2 + c01004d.leftMargin + c01004d.rightMargin, childWidthSpec3 + c01004d.bottomMargin + c01004d.topMargin};
    }
}
