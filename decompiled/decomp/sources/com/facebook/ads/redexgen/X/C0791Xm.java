package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.bridge.gms.AdvertisingId;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0791Xm implements C7W {
    public final /* synthetic */ AdvertisingId A00;
    public final /* synthetic */ C0790Xl A01;

    public C0791Xm(C0790Xl c0790Xl, AdvertisingId advertisingId) {
        this.A01 = c0790Xl;
        this.A00 = advertisingId;
    }

    @Override // com.facebook.ads.redexgen.X.C7W
    public final boolean A8w() {
        return this.A00.isLimitAdTracking();
    }

    @Override // com.facebook.ads.redexgen.X.C7W
    public final String getId() {
        return this.A00.getId();
    }
}
