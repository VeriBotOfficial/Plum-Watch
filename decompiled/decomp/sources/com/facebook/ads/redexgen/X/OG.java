package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class OG implements View.OnClickListener {
    public final /* synthetic */ C0668Sl A00;

    public OG(C0668Sl c0668Sl) {
        this.A00 = c0668Sl;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (K0.A02(this)) {
            return;
        }
        try {
            this.A00.A0P = true;
            if (!this.A00.A0O) {
                C0668Sl c0668Sl = this.A00;
                c0668Sl.A0c(((FH) c0668Sl.A0d).A0G().toString());
                if (this.A00.A0G.A0H() >= 0) {
                    this.A00.A09.postDelayed(this.A00.A0j, this.A00.A0G.A0H());
                }
            }
            C0668Sl c0668Sl2 = this.A00;
            c0668Sl2.A0f(c0668Sl2.A0O ? false : true);
        } catch (Throwable th) {
            K0.A00(th, this);
        }
    }
}
