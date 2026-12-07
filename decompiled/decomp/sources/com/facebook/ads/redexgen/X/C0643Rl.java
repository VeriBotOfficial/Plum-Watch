package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0643Rl extends AbstractC0608Qa {
    public final /* synthetic */ InterfaceC0417If A00;
    public final /* synthetic */ LN A01;
    public final /* synthetic */ PC A02;
    public final /* synthetic */ C0641Rj A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ Map A05;

    public C0643Rl(C0641Rj c0641Rj, String str, PC pc, InterfaceC0417If interfaceC0417If, Map map, LN ln) {
        this.A03 = c0641Rj;
        this.A04 = str;
        this.A02 = pc;
        this.A00 = interfaceC0417If;
        this.A05 = map;
        this.A01 = ln;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0608Qa
    public final void A03() {
        if (!this.A03.A02.A0Z() && !TextUtils.isEmpty(this.A04) && !this.A03.A08.get(this.A02.A02())) {
            this.A00.A9S(this.A04, new NL(this.A05).A03(this.A03.A03).A02(this.A01).A05());
            C1R.A07(this.A03.A00, this.A03.A09);
            this.A03.A08.put(this.A02.A02(), true);
        }
    }
}
