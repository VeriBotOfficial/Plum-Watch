package com.facebook.ads.redexgen.X;

import android.text.Layout;

/* JADX INFO: loaded from: assets/audience_network.dex */
public /* synthetic */ class G5 {
    public static final /* synthetic */ int[] A00;

    static {
        int[] r2 = new int[Layout.Alignment.values().length];
        A00 = r2;
        try {
            r2[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            A00[Layout.Alignment.ALIGN_CENTER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            A00[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
