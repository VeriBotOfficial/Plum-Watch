package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0649Rr extends AbstractC01154u implements InterfaceC0504Lw {
    public C1R A00;
    public AbstractC0608Qa A01;
    public C0609Qb A02;
    public C0609Qb A03;
    public final int A04;
    public final SparseBooleanArray A05;
    public final YA A06;
    public final C9G A07;

    public C0649Rr(C9G c9g, SparseBooleanArray sparseBooleanArray, C0609Qb c0609Qb, int r4, YA ya, C1R c1r) {
        super(c9g);
        this.A06 = ya;
        this.A07 = c9g;
        this.A05 = sparseBooleanArray;
        this.A02 = c0609Qb;
        this.A04 = r4;
        this.A00 = c1r;
    }

    private void A0A(InterfaceC0417If interfaceC0417If, LN ln, String str, PC pc) {
        if (this.A05.get(pc.A02())) {
            return;
        }
        C0609Qb c0609Qb = this.A03;
        if (c0609Qb != null) {
            c0609Qb.A0V();
            this.A03 = null;
        }
        this.A01 = new C0651Rt(this, str, pc, interfaceC0417If, pc.A04(), ln);
        C0609Qb c0609Qb2 = new C0609Qb(this.A07, 10, new WeakReference(this.A01), this.A06);
        this.A03 = c0609Qb2;
        c0609Qb2.A0Y(false);
        this.A03.A0W(100);
        this.A03.A0X(100);
        this.A07.setOnAssetsLoadedListener(new C0650Rs(this, pc));
    }

    public final void A0l(PC pc, InterfaceC0417If interfaceC0417If, C6Q c6q, LN ln, String str, int r12, int r13, int r14) {
        int leftMargin = pc.A02();
        this.A07.setTag(-1593835536, Integer.valueOf(leftMargin));
        this.A07.setupNativeCtaExtension(pc);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(r12, -2);
        int r1 = leftMargin == 0 ? r14 : r13;
        if (leftMargin < this.A04 - 1) {
            r14 = r13;
        }
        marginLayoutParams.setMargins(r1, 0, r14, 0);
        String strA07 = pc.A03().A0D().A07();
        String strA08 = pc.A03().A0D().A08();
        this.A07.setIsVideo(!TextUtils.isEmpty(strA08));
        if (this.A07.A17()) {
            this.A07.setVideoPlaceholderUrl(strA07);
            this.A07.setVideoUrl(c6q.A0S(strA08));
        } else {
            this.A07.setImageUrl(strA07);
        }
        this.A07.setLayoutParams(marginLayoutParams);
        this.A07.setCTAInfo(pc.A03().A0F(), pc.A04());
        this.A07.A18(pc.A04());
        A0A(interfaceC0417If, ln, str, pc);
    }

    public final void A0m(C0609Qb c0609Qb) {
        this.A02 = c0609Qb;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0504Lw
    public final void AF5(NR nr) {
        this.A07.setAdDetailsClickListener(nr);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0504Lw
    public final void AF7() {
        this.A07.A12();
    }
}
