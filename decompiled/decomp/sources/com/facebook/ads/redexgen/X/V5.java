package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class V5 implements InterfaceC0366Gc {
    public final int A00;
    public final InterfaceC0366Gc A01;
    public final C0397Hl A02;

    public V5(InterfaceC0366Gc interfaceC0366Gc, C0397Hl c0397Hl, int r4) {
        this.A01 = (InterfaceC0366Gc) HI.A01(interfaceC0366Gc);
        this.A02 = (C0397Hl) HI.A01(c0397Hl);
        this.A00 = r4;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0366Gc
    public final Uri A85() {
        return this.A01.A85();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0366Gc
    public final long ADb(C0370Gg c0370Gg) throws IOException {
        this.A02.A02(this.A00);
        return this.A01.ADb(c0370Gg);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0366Gc
    public final void close() throws IOException {
        this.A01.close();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0366Gc
    public final int read(byte[] bArr, int r4, int r5) throws IOException {
        this.A02.A02(this.A00);
        return this.A01.read(bArr, r4, r5);
    }
}
