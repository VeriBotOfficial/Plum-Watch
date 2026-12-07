package com.facebook.ads.redexgen.X;

import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ib, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0413Ib {
    public double A00;
    public EnumC0419Ih A01;
    public Ii A02;
    public String A03;
    public String A04;
    public Map<String, String> A05;
    public boolean A06;

    public final C0413Ib A00(double d) {
        this.A00 = d;
        return this;
    }

    public final C0413Ib A01(EnumC0419Ih enumC0419Ih) {
        this.A01 = enumC0419Ih;
        return this;
    }

    public final C0413Ib A02(Ii ii) {
        this.A02 = ii;
        return this;
    }

    public final C0413Ib A03(String str) {
        this.A03 = str;
        return this;
    }

    public final C0413Ib A04(String str) {
        this.A04 = str;
        return this;
    }

    public final C0413Ib A05(Map<String, String> mData) {
        this.A05 = mData;
        return this;
    }

    public final C0413Ib A06(boolean z) {
        this.A06 = z;
        return this;
    }

    public final C0414Ic A07(C7S c7s) {
        return new C0414Ic(c7s, this.A04, this.A00, this.A03, this.A05, this.A01, this.A02, this.A06);
    }
}
