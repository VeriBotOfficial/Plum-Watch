package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8v, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C02048v {
    public final int A00;
    public final C02018s A01;

    public C02048v(int r1, C02018s c02018s) {
        this.A00 = r1;
        this.A01 = c02018s;
    }

    public final int A00() {
        return this.A00;
    }

    public final int A01() throws IOException {
        return this.A01.A05();
    }

    public final C8j A02(int r7, byte[] bArr, int r9, int[] r10, int r11) throws IOException {
        return this.A01.A06(r7, bArr, r9, r10, r11);
    }

    public final void A03() throws IOException {
        this.A01.A07();
    }

    public final void A04() throws IOException {
        this.A01.A08();
    }

    public final boolean A05(byte[] bArr) throws IOException {
        return this.A01.A09(bArr);
    }
}
