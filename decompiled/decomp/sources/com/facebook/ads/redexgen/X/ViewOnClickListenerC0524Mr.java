package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC0524Mr implements View.OnClickListener {
    public final /* synthetic */ C0529Mw A00;

    public ViewOnClickListenerC0524Mr(C0529Mw c0529Mw) {
        this.A00 = c0529Mw;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (K0.A02(this)) {
            return;
        }
        try {
            if (this.A00.A04 == null) {
                return;
            }
            this.A00.A04.AAr();
        } catch (Throwable th) {
            K0.A00(th, this);
        }
    }
}
