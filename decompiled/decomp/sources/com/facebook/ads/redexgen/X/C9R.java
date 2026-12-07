package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9R, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9R implements Comparable<C9R> {
    public int A00;
    public long A01;
    public Object A02;
    public final C02249q A03;

    public C9R(C02249q c02249q) {
        this.A03 = c02249q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C9R c9r) {
        Object obj = this.A02;
        if ((obj == null) != (c9r.A02 == null)) {
            return obj != null ? -1 : 1;
        }
        if (obj == null) {
            return 0;
        }
        int r1 = this.A00 - c9r.A00;
        if (r1 != 0) {
            return r1;
        }
        int comparePeriodIndex = C0409Hx.A07(this.A01, c9r.A01);
        return comparePeriodIndex;
    }

    public final void A01(int r1, long j, Object obj) {
        this.A00 = r1;
        this.A01 = j;
        this.A02 = obj;
    }
}
