package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class FF extends AbstractC0911aw {
    public static byte[] A02;
    public static final String A03;
    public final Uri A00;
    public final Map<String, String> A01;

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 79);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{122, 93, 85, 80, 89, 88, 28, 72, 83, 28, 83, 76, 89, 82, 28, 80, 85, 82, 87, 28, 73, 78, 80, 6, 28, 43, 46, 41, 44};
    }

    static {
        A01();
        A03 = FF.class.getSimpleName();
    }

    public FF(YA ya, InterfaceC0417If interfaceC0417If, String str, Uri uri, Map<String, String> mExtraData, C00110n c00110n, boolean z) {
        super(ya, interfaceC0417If, str, c00110n, z);
        this.A00 = uri;
        this.A01 = mExtraData;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00060g
    public final EnumC00050f A0A() {
        try {
            KZ.A0B(new KZ(), ((AbstractC00060g) this).A00, C0462Kc.A00(this.A00.getQueryParameter(A00(25, 4, 8))), ((AbstractC00060g) this).A02);
            return null;
        } catch (Exception unused) {
            String str = A00(0, 25, 115) + this.A00.toString();
            return EnumC00050f.A02;
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0911aw
    public final void A0D() {
        EnumC00050f enumC00050fA0A = null;
        if (((AbstractC0911aw) this).A02) {
            enumC00050fA0A = A0A();
        }
        A0E(this.A01, enumC00050fA0A);
    }
}
