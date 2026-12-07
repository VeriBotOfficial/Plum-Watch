package com.facebook.ads.redexgen.X;

import android.os.Message;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0851Zy extends AbstractRunnableC0455Jv {
    public final /* synthetic */ Message A00;
    public final /* synthetic */ AbstractC0849Zw A01;

    public C0851Zy(AbstractC0849Zw abstractC0849Zw, Message message) {
        this.A01 = abstractC0849Zw;
        this.A00 = message;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0455Jv
    public final void A01() {
        this.A01.A04.A8M(this.A00);
    }
}
