package com.facebook.ads.redexgen.X;

import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ZW<K, V> extends AbstractC00602m<K, V> {
    public final /* synthetic */ ZV A00;

    public ZW(ZV zv) {
        this.A00 = zv;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00602m
    public final int A04() {
        return ((C00632p) this.A00).A00;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00602m
    public final int A05(Object obj) {
        return this.A00.A08(obj);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00602m
    public final int A06(Object obj) {
        return this.A00.A07(obj);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00602m
    public final Map<K, V> A07() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00602m
    public final Object A0B(int r3, int r4) {
        return this.A00.A02[(r3 << 1) + r4];
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00602m
    public final V A0C(int r2, V value) {
        return this.A00.A0C(r2, value);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00602m
    public final void A0D() {
        this.A00.clear();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00602m
    public final void A0E(int r2) {
        this.A00.A0A(r2);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00602m
    public final void A0F(K key, V value) {
        this.A00.put(key, value);
    }
}
