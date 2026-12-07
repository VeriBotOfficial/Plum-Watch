package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Lp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC0497Lp implements View.OnClickListener {
    public final /* synthetic */ C1X A00;
    public final /* synthetic */ C0424In A01;
    public final /* synthetic */ C0498Lq A02;
    public final /* synthetic */ InterfaceC0501Lt A03;
    public final /* synthetic */ String A04;

    public ViewOnClickListenerC0497Lp(C0498Lq c0498Lq, C0424In c0424In, InterfaceC0501Lt interfaceC0501Lt, String str, C1X c1x) {
        this.A02 = c0498Lq;
        this.A01 = c0424In;
        this.A03 = interfaceC0501Lt;
        this.A04 = str;
        this.A00 = c1x;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (K0.A02(this)) {
            return;
        }
        try {
            this.A01.A04(EnumC0423Im.A0A, null);
            if (this.A02.A02.A0O(this.A02.A03.A01(), true)) {
                this.A03.A98(this.A04, this.A00);
            } else if (!TextUtils.isEmpty(this.A00.A00())) {
                KZ.A0L(new KZ(), this.A02.A03, C0462Kc.A00(this.A00.A00()), this.A04);
            }
        } catch (Throwable th) {
            K0.A00(th, this);
        }
    }
}
