package com.facebook.ads.redexgen.X;

import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0657Rz extends C4Q<C0649Rr> {
    public int A00;
    public int A01;
    public int A02;
    public AbstractC0500Ls A03;
    public InterfaceC0501Lt A04;
    public String A05;
    public List<PC> A06;
    public final SparseBooleanArray A07 = new SparseBooleanArray();
    public final AbstractC0881aS A08;
    public final C6Q A09;
    public final YA A0A;
    public final InterfaceC0417If A0B;
    public final LN A0C;
    public final S0 A0D;
    public final C0438Jb A0E;
    public final C0609Qb A0F;

    public C0657Rz(YA ya, List<PC> list, AbstractC0881aS abstractC0881aS, InterfaceC0417If interfaceC0417If, C6Q c6q, C0609Qb c0609Qb, LN ln, InterfaceC0501Lt interfaceC0501Lt, String str, S0 s0, C0438Jb c0438Jb, AbstractC0500Ls abstractC0500Ls) {
        this.A0A = ya;
        this.A0B = interfaceC0417If;
        this.A09 = c6q;
        this.A0F = c0609Qb;
        this.A0C = ln;
        this.A04 = interfaceC0501Lt;
        this.A08 = abstractC0881aS;
        this.A06 = list;
        this.A05 = str;
        this.A0D = s0;
        this.A0E = c0438Jb;
        this.A03 = abstractC0500Ls;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C4Q
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final C0649Rr A0C(ViewGroup viewGroup, int r11) {
        InterfaceC0501Lt interfaceC0501Lt = this.A04;
        if (interfaceC0501Lt == null || this.A00 == 0) {
            return null;
        }
        return new C0649Rr(NX.A01(new C0556Ny(this.A0A, this.A0B, interfaceC0501Lt, this.A08, null, this.A0F, this.A0C).A0I(this.A0E).A0H(this.A03).A0K(), this.A05, this.A0D), this.A07, this.A0F, this.A06.size(), this.A0A, this.A08.A0x());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C4Q
    /* JADX INFO: renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final void A0E(C0649Rr c0649Rr, int r11) {
        c0649Rr.A0l(this.A06.get(r11), this.A0B, this.A09, this.A0C, this.A05, this.A00, this.A02, this.A01);
    }

    @Override // com.facebook.ads.redexgen.X.C4Q
    public final int A0D() {
        return this.A06.size();
    }

    public final void A0F(int r1, int r2, int r3) {
        this.A00 = r1;
        this.A02 = r2;
        this.A01 = r3;
    }
}
