package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.60, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AnonymousClass60 {
    public final long A00;
    public final EnumC01455z A01;
    public final String A02;
    public final boolean A03;

    public AnonymousClass60(String str, boolean z, EnumC01455z enumC01455z) {
        this(str, z, enumC01455z, System.currentTimeMillis());
    }

    public AnonymousClass60(String str, boolean z, EnumC01455z enumC01455z, long j) {
        this.A02 = str;
        this.A03 = z;
        this.A01 = enumC01455z;
        this.A00 = j;
    }

    public static AnonymousClass60 A00() {
        return new AnonymousClass60("", true, EnumC01455z.A06, -1L);
    }

    public final long A01() {
        return this.A00;
    }

    public final EnumC01455z A02() {
        return this.A01;
    }

    public final String A03() {
        return this.A02;
    }

    public final boolean A04() {
        return this.A03;
    }
}
