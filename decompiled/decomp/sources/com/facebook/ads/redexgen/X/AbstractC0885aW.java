package com.facebook.ads.redexgen.X;

import com.facebook.ads.RewardData;
import com.facebook.ads.internal.protocol.AdPlacementType;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC0885aW implements InterfaceC00120o {
    public int A00;
    public long A01;
    public RewardData A02;

    public abstract int A0G();

    public abstract C1C A0H();

    public abstract boolean A0I();

    public final void A00(int r1) {
        this.A00 = r1;
    }

    public final void A01(long j) {
        this.A01 = j;
    }

    public final void A02(RewardData rewardData) {
        this.A02 = rewardData;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00120o
    public final AdPlacementType A7W() {
        return AdPlacementType.REWARDED_VIDEO;
    }
}
