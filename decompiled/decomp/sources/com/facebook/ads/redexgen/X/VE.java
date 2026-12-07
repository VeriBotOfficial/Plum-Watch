package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class VE implements InterfaceC0366Gc {
    public static byte[] A00;
    public static final InterfaceC0365Gb A01;
    public static final VE A02;

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 107);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{51, 2, 26, 26, 14, 87, 4, 24, 2, 5, 20, 18};
    }

    static {
        A01();
        A02 = new VE();
        A01 = new VF();
    }

    public VE() {
    }

    public /* synthetic */ VE(VF vf) {
        this();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0366Gc
    public final Uri A85() {
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0366Gc
    public final long ADb(C0370Gg c0370Gg) throws IOException {
        throw new IOException(A00(0, 12, 28));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0366Gc
    public final void close() throws IOException {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0366Gc
    public final int read(byte[] bArr, int r3, int r4) throws IOException {
        throw new UnsupportedOperationException();
    }
}
