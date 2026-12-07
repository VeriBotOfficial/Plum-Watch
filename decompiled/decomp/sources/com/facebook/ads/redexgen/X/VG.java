package com.facebook.ads.redexgen.X;

import android.content.Context;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class VG implements InterfaceC0365Gb {
    public final Context A00;
    public final InterfaceC0365Gb A01;
    public final InterfaceC0385Gy<? super InterfaceC0366Gc> A02;

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gy != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.DataSource> */
    public VG(Context context, InterfaceC0385Gy<? super InterfaceC0366Gc> interfaceC0385Gy, InterfaceC0365Gb interfaceC0365Gb) {
        this.A00 = context.getApplicationContext();
        this.A02 = interfaceC0385Gy;
        this.A01 = interfaceC0365Gb;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gy != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.DataSource> */
    public VG(Context context, String str, InterfaceC0385Gy<? super InterfaceC0366Gc> interfaceC0385Gy) {
        this(context, interfaceC0385Gy, new C2P(str, interfaceC0385Gy));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0365Gb
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final VH A4U() {
        return new VH(this.A00, this.A02, this.A01.A4U());
    }
}
