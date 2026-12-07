package com.facebook.ads.redexgen.X;

import android.content.Context;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Uc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0710Uc implements InterfaceC0429Is {
    public final Context A00;

    public C0710Uc(Context context) {
        this.A00 = context;
    }

    public final void A01(boolean z, String str, String str2, String str3, long j) {
        ExecutorC0483La.A06.execute(new C0711Ud(this, str, z, str2, str3, j));
    }
}
