package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Uq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0723Uq implements InterfaceC0953bj<IV, C0412Ia> {
    public C0720Un A00;

    public C0723Uq(C0720Un c0720Un) {
        this.A00 = c0720Un;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.bg != com.instagram.common.viewpoint.core.ViewpointData<com.facebook.ads.internal.impressionsecondchannel.model.Impression, com.facebook.ads.internal.impressionsecondchannel.state.ImpressionState> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0953bj
    public final void A5X(C0950bg<IV, C0412Ia> c0950bg, InterfaceC0939bV interfaceC0939bV) {
        switch (IT.A00[interfaceC0939bV.A8A(c0950bg).ordinal()]) {
            case 1:
            case 2:
                this.A00.A02(c0950bg, interfaceC0939bV);
                break;
        }
    }
}
