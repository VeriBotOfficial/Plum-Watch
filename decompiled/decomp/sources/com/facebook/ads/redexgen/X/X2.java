package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class X2 implements InterfaceC0267Bm {
    @Override // com.facebook.ads.redexgen.X.InterfaceC0267Bm
    public final void A5j(Format format) {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0267Bm
    public final int AEq(InterfaceC0259Bb interfaceC0259Bb, int r4, boolean z) throws InterruptedException, IOException {
        int r1 = interfaceC0259Bb.AFb(r4);
        if (r1 == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        return r1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0267Bm
    public final void AEr(C0394Hh c0394Hh, int r2) {
        c0394Hh.A0Z(r2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0267Bm
    public final void AEs(long j, int r3, int r4, int r5, C0266Bl c0266Bl) {
    }
}
