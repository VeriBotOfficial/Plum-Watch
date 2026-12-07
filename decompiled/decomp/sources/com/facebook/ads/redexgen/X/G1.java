package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class G1 implements InterfaceC0954bk {
    public final List<InterfaceC0955bl> A00 = new ArrayList();

    @Override // com.facebook.ads.redexgen.X.InterfaceC0954bk
    public final InterfaceC0955bl A5m(int r2) {
        return this.A00.get(r2);
    }

    @Override // java.lang.Iterable
    public final Iterator<InterfaceC0955bl> iterator() {
        return this.A00.iterator();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0954bk
    public final int size() {
        return this.A00.size();
    }
}
