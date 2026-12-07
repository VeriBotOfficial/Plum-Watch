package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class FG extends AbstractC0911aw {
    public static byte[] A02;
    public static String[] A03 = {"EO73VH", "Qgz5bq7vpM6wgaeZrwJ0N", "K0RixItTLV229tIQ9volfY9Fr2yfBG4Z", "0XJd0xzB9RaoqzSBbOWrwbmO5Qd7B1Hm", "", "cDFQfUnzrKwrnb1BC8KnyL9IHyRAK9fC", "Q7Q0M0vYffDRrtcuJmKxnq", "hygqtGcON2Cep"};
    public static final String A04;
    public final Uri A00;
    public final Map<String, String> A01;

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 99);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        byte[] bArr = {14, 41, 49, 52, 45, 44, -24, 60, 55, -24, 55, 56, 45, 54, -24, 52, 49, 54, 51, -24, 61, 58, 52, 2, -24, -14, -17, -12, -15};
        if (A03[0].length() == 23) {
            throw new RuntimeException();
        }
        String[] strArr = A03;
        strArr[3] = "z2LBMWL3UZ6mgEOfq1wT6wdWGhdUBaxY";
        strArr[2] = "LNV6u0tAGiEAXpu6l5ZCQkq7c5KJBKxy";
        A02 = bArr;
    }

    static {
        A01();
        A04 = FG.class.getSimpleName();
    }

    public FG(YA ya, InterfaceC0417If interfaceC0417If, String str, Uri uri, Map<String, String> mExtraData, C00110n c00110n, boolean z) {
        super(ya, interfaceC0417If, str, c00110n, z);
        this.A00 = uri;
        this.A01 = mExtraData;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00060g
    public final EnumC00050f A0A() {
        if (A0F(this.A00)) {
            return null;
        }
        try {
            KZ.A0C(new KZ(), ((AbstractC00060g) this).A00, C0462Kc.A00(this.A00.getQueryParameter(A00(25, 4, 35))), ((AbstractC00060g) this).A02);
            return null;
        } catch (Exception unused) {
            String str = A00(0, 25, 101) + this.A00.toString();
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
