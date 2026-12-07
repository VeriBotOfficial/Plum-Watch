package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Io, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnAttachStateChangeListenerC0425Io implements View.OnAttachStateChangeListener {
    public final /* synthetic */ EnumC0423Im A00;
    public final /* synthetic */ C0424In A01;

    public ViewOnAttachStateChangeListenerC0425Io(C0424In c0424In, EnumC0423Im enumC0423Im) {
        this.A01 = c0424In;
        this.A00 = enumC0423Im;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.A01.A04(this.A00, null);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
