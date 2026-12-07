package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9v, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C02299v {
    public static final C02299v A02;
    public static final C02299v A03;
    public static final C02299v A04;
    public static final C02299v A05;
    public static final C02299v A06;
    public final long A00;
    public final long A01;

    static {
        C02299v c02299v = new C02299v(0L, 0L);
        A04 = c02299v;
        A02 = new C02299v(Long.MAX_VALUE, Long.MAX_VALUE);
        A06 = new C02299v(Long.MAX_VALUE, 0L);
        A05 = new C02299v(0L, Long.MAX_VALUE);
        A03 = c02299v;
    }

    public C02299v(long j, long j2) {
        HI.A03(j >= 0);
        HI.A03(j2 >= 0);
        this.A01 = j;
        this.A00 = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C02299v c02299v = (C02299v) obj;
        return this.A01 == c02299v.A01 && this.A00 == c02299v.A00;
    }

    public final int hashCode() {
        return (((int) this.A01) * 31) + ((int) this.A00);
    }
}
