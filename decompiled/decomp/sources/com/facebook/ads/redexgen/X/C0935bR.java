package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0935bR {
    public final InterfaceC0939bV A00;
    public final String A01;
    public final Collection<C0950bg> A02;
    public final Collection<C0950bg> A03;
    public final List<Rect> A04;

    public C0935bR(String str, InterfaceC0939bV interfaceC0939bV, List<Rect> rects, Collection<C0950bg> collection, Collection<C0950bg> collection2) {
        this.A01 = str;
        this.A00 = interfaceC0939bV;
        this.A04 = new ArrayList(rects);
        this.A02 = collection;
        this.A03 = collection2;
    }
}
