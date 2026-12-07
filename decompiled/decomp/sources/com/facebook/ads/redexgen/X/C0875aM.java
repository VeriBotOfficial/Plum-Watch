package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;
import java.util.EnumSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0875aM implements InterfaceC00281e {
    public final /* synthetic */ int A00;
    public final /* synthetic */ AbstractC0881aS A01;
    public final /* synthetic */ C0879aQ A02;
    public final /* synthetic */ InterfaceC00281e A03;
    public final /* synthetic */ C00291f A04;
    public final /* synthetic */ YA A05;
    public final /* synthetic */ EnumSet A06;

    public C0875aM(C00291f c00291f, YA ya, AbstractC0881aS abstractC0881aS, C0879aQ c0879aQ, int r5, InterfaceC00281e interfaceC00281e, EnumSet enumSet) {
        this.A04 = c00291f;
        this.A05 = ya;
        this.A01 = abstractC0881aS;
        this.A02 = c0879aQ;
        this.A00 = r5;
        this.A03 = interfaceC00281e;
        this.A06 = enumSet;
    }

    private final void A00() {
        if (this.A00 + 1 >= this.A02.A0q()) {
            return;
        }
        C00291f c00291f = this.A04;
        YA ya = this.A05;
        EnumSet enumSet = this.A06;
        C0879aQ c0879aQ = this.A02;
        c00291f.A0A(ya, enumSet, c0879aQ, c0879aQ.A0t(this.A00 + 1), this.A00 + 1, this.A03);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00281e
    public final void AAP(AdError adError) {
        if (this.A00 == 0) {
            this.A03.AAP(adError);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00281e
    public final void AAQ() {
        this.A05.A00().AF6(this.A01.A11(), this.A02.A0u());
        if (this.A00 == 0) {
            this.A03.AAQ();
        }
        A00();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00281e
    public final void AEL() {
        if (this.A00 == 0) {
            this.A03.AEL();
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00281e
    public final void AG1() {
        if (this.A00 == 0) {
            this.A03.AG1();
        }
    }
}
