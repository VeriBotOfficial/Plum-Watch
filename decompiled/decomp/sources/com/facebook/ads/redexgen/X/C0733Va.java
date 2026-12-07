package com.facebook.ads.redexgen.X;

import android.text.Layout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Va, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0733Va extends FV implements Comparable<C0733Va> {
    public final int A00;

    public C0733Va(CharSequence charSequence, Layout.Alignment alignment, float f, int r4, int r5, float f2, int r7, float f3, boolean z, int r10, int r11) {
        super(charSequence, alignment, f, r4, r5, f2, r7, f3, z, r10);
        this.A00 = r11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C0733Va c0733Va) {
        int r1 = c0733Va.A00;
        int r0 = this.A00;
        if (r1 < r0) {
            return -1;
        }
        if (r1 > r0) {
            return 1;
        }
        return 0;
    }
}
