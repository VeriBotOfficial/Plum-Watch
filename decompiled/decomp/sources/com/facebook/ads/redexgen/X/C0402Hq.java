package com.facebook.ads.redexgen.X;

import java.util.Comparator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0402Hq implements Comparator<C0403Hr> {
    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.Comparator
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compare(C0403Hr c0403Hr, C0403Hr c0403Hr2) {
        if (c0403Hr.A00 < c0403Hr2.A00) {
            return -1;
        }
        return c0403Hr2.A00 < c0403Hr.A00 ? 1 : 0;
    }
}
