package com.facebook.ads.redexgen.X;

import android.text.Layout;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class VR extends FV {
    public final long A00;
    public final long A01;

    public VR(long j, long j2, CharSequence charSequence) {
        this(j, j2, charSequence, null, Float.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE);
    }

    public VR(long j, long j2, CharSequence charSequence, Layout.Alignment alignment, float f, int r18, int r19, float f2, int r21, float f3) {
        super(charSequence, alignment, f, r18, r19, f2, r21, f3);
        this.A01 = j;
        this.A00 = j2;
    }

    public VR(CharSequence charSequence) {
        this(0L, 0L, charSequence);
    }

    public final boolean A00() {
        return super.A01 == Float.MIN_VALUE && this.A02 == Float.MIN_VALUE;
    }
}
