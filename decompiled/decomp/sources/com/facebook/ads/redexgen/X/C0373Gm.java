package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0373Gm extends IOException {
    public final int A00;
    public final C0370Gg A01;

    public C0373Gm(IOException iOException, C0370Gg c0370Gg, int r3) {
        super(iOException);
        this.A01 = c0370Gg;
        this.A00 = r3;
    }

    public C0373Gm(String str, C0370Gg c0370Gg, int r3) {
        super(str);
        this.A01 = c0370Gg;
        this.A00 = r3;
    }

    public C0373Gm(String str, IOException iOException, C0370Gg c0370Gg, int r4) {
        super(str, iOException);
        this.A01 = c0370Gg;
        this.A00 = r4;
    }
}
