package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ne, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC0537Ne implements View.OnClickListener {
    public final /* synthetic */ C0539Ng A00;

    public ViewOnClickListenerC0537Ne(C0539Ng c0539Ng) {
        this.A00 = c0539Ng;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (K0.A02(this)) {
            return;
        }
        try {
            this.A00.A04();
        } catch (Throwable th) {
            K0.A00(th, this);
        }
    }
}
