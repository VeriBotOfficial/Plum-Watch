package com.facebook.ads.redexgen.X;

import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ql, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0618Ql {
    public C0622Qp A00;
    public Set<String> A01;
    public Set<String> A02;
    public boolean A03;
    public boolean A04 = true;

    public final C0618Ql A00(C0622Qp c0622Qp) {
        this.A00 = c0622Qp;
        return this;
    }

    public final C0618Ql A01(Set<String> pinnedCertificates) {
        this.A01 = pinnedCertificates;
        return this;
    }

    public final C0618Ql A02(Set<String> pinnedPublicKeys) {
        this.A02 = pinnedPublicKeys;
        return this;
    }

    public final C0618Ql A03(boolean z) {
        this.A04 = z;
        return this;
    }

    public final C0618Ql A04(boolean z) {
        this.A03 = z;
        return this;
    }

    public final C0619Qm A05() {
        return new C0619Qm(this.A00, this.A04, this.A02, this.A01, this.A03);
    }
}
