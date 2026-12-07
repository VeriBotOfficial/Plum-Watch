package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC0515Mh implements View.OnClickListener {
    public final /* synthetic */ C0516Mj A00;

    public ViewOnClickListenerC0515Mh(C0516Mj c0516Mj) {
        this.A00 = c0516Mj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (K0.A02(this)) {
            return;
        }
        try {
            this.A00.A02.A8F();
        } catch (Throwable th) {
            K0.A00(th, this);
        }
    }
}
