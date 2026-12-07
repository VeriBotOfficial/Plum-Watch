package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ny, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0556Ny {
    public boolean A00;
    public View A03;
    public UJ A04;
    public AbstractC0500Ls A05;
    public C0438Jb A06;
    public final View A07;
    public final AbstractC0881aS A08;
    public final YA A09;
    public final InterfaceC0417If A0A;
    public final LN A0B;
    public final InterfaceC0501Lt A0C;
    public final C0609Qb A0D;
    public int A02 = 0;
    public int A01 = 1;

    public C0556Ny(YA ya, InterfaceC0417If interfaceC0417If, InterfaceC0501Lt interfaceC0501Lt, AbstractC0881aS abstractC0881aS, View view, C0609Qb c0609Qb, LN ln) {
        this.A09 = ya;
        this.A0A = interfaceC0417If;
        this.A0C = interfaceC0501Lt;
        this.A08 = abstractC0881aS;
        this.A07 = view;
        this.A0D = c0609Qb;
        this.A0B = ln;
    }

    public final C0556Ny A0D(int r1) {
        this.A01 = r1;
        return this;
    }

    public final C0556Ny A0E(int r1) {
        this.A02 = r1;
        return this;
    }

    public final C0556Ny A0F(View view) {
        this.A03 = view;
        return this;
    }

    public final C0556Ny A0G(UJ uj) {
        this.A04 = uj;
        return this;
    }

    public final C0556Ny A0H(AbstractC0500Ls abstractC0500Ls) {
        this.A05 = abstractC0500Ls;
        return this;
    }

    public final C0556Ny A0I(C0438Jb c0438Jb) {
        this.A06 = c0438Jb;
        return this;
    }

    public final C0556Ny A0J(boolean z) {
        this.A00 = z;
        return this;
    }

    public final C0557Nz A0K() {
        return new C0557Nz(this);
    }
}
