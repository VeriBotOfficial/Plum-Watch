package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0873aK implements InterfaceC01355p {
    public static String[] A05 = {"SGxBKOT0PnlxeQ2jGccieZy3bFeI", "1PQaT", "uVEahNbfwTxCxKVGO7p", "rVPhbhRBlKfAg8fviAhE", "2ov", "KrP87Bn8e271VzBAE5Wi", "4No2VIB7eIWgh7ub8hExBeYUcY", "mEjh"};
    public final /* synthetic */ AbstractC0881aS A00;
    public final /* synthetic */ InterfaceC00281e A01;
    public final /* synthetic */ C00291f A02;
    public final /* synthetic */ YA A03;
    public final /* synthetic */ boolean A04;

    public C0873aK(C00291f c00291f, YA ya, boolean z, AbstractC0881aS abstractC0881aS, InterfaceC00281e interfaceC00281e) {
        this.A02 = c00291f;
        this.A03 = ya;
        this.A04 = z;
        this.A00 = abstractC0881aS;
        this.A01 = interfaceC00281e;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01355p
    public final void AAW() {
        if (IP.A1P(this.A03) && this.A04) {
            this.A02.A02.add(Oi.A01(this.A03, this.A00, 1, new C0874aL(this)));
            return;
        }
        InterfaceC00281e interfaceC00281e = this.A01;
        if (A05[2].length() != 19) {
            throw new RuntimeException();
        }
        String[] strArr = A05;
        strArr[5] = "X6BBoGIR5wPjpoFUlFYz";
        strArr[3] = "SlUPa0nBeexeGnx3tyWk";
        interfaceC00281e.AAQ();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01355p
    public final void AAX() {
        this.A01.AAP(AdError.CACHE_ERROR);
    }
}
