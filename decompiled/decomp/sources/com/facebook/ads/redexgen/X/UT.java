package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class UT extends AbstractC00130p {
    public static byte[] A01;
    public final /* synthetic */ UJ A00;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 109);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{23, 42, 61, 50, 63, 46, -23, 42, 45, 60, -23, 54, 42, 55, 42, 48, 46, 59, -23, 61, 49, 46, 50, 59, -23, 56, 64, 55, -23, 50, 54, 57, 59, 46, 60, 60, 50, 56, 55, 60, -9};
    }

    public UT(UJ uj) {
        this.A00 = uj;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00130p
    public final void A0B(C0896ah c0896ah) {
        this.A00.A1T(c0896ah);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00130p
    public final void A0C() {
        if (this.A00.A0G != null) {
            this.A00.A0G.AAN();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00130p
    public final void A0D() {
        throw new IllegalStateException(A00(0, 41, 92));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00130p
    public final void A0F(InterfaceC00120o interfaceC00120o) {
        if (this.A00.A0A != null) {
            this.A00.A0A.A0I();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00130p
    public final void A0G(JG jg) {
        this.A00.A11().A0E().A2i(LM.A01(this.A00.A00), jg.A03().getErrorCode(), jg.A04());
        if (this.A00.A0G != null) {
            this.A00.A0G.ABH(jg);
        }
    }
}
