package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class ES {
    public static byte[] A03;
    public static String[] A04 = {"UShKNNFg87kJKFq9zZ4MXrM1TZqBqByP", "bNbNgwYs44UALuoZhh", "UOZFjFwmfZ6Uk9K0z0C", "pvrkJysKsIVU", "ICsDSmeasSqv6BvMkmxncpzNQ0k3b5KN", "yTEFvUo2j", "amPx4bchTjSSxZ8pJApIWlQt7YwmxhXF", "zL4iYMzloDmr1aHfk19k2KMtR5ocnLoy"};
    public InterfaceC0258Ba A00;
    public final InterfaceC0260Bc A01;
    public final InterfaceC0258Ba[] A02;

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 47);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        String[] strArr = A04;
        if (strArr[6].charAt(23) != strArr[7].charAt(23)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A04;
        strArr2[2] = "BFR1v4rNBeEaqGbowcf";
        strArr2[5] = "QYASgTnFJ";
        A03 = new byte[]{-52, -61, 6, 18, 24, 15, 7, -61, 21, 8, 4, 7, -61, 23, 11, 8, -61, 22, 23, 21, 8, 4, 16, -47, -17, 16, 15, 6, -63, 16, 7, -63, 21, 9, 6, -63, 2, 23, 2, 10, 13, 2, 3, 13, 6, -63, 6, 25, 21, 19, 2, 4, 21, 16, 19, 20, -63, -55};
    }

    static {
        A01();
    }

    public ES(InterfaceC0258Ba[] interfaceC0258BaArr, InterfaceC0260Bc interfaceC0260Bc) {
        this.A02 = interfaceC0258BaArr;
        this.A01 = interfaceC0260Bc;
    }

    public final InterfaceC0258Ba A02(InterfaceC0259Bb interfaceC0259Bb, Uri uri) throws InterruptedException, IOException {
        InterfaceC0258Ba interfaceC0258Ba = this.A00;
        if (interfaceC0258Ba != null) {
            return interfaceC0258Ba;
        }
        for (InterfaceC0258Ba interfaceC0258Ba2 : this.A02) {
            try {
                if (interfaceC0258Ba2.AFg(interfaceC0259Bb)) {
                    this.A00 = interfaceC0258Ba2;
                    interfaceC0259Bb.AEm();
                    break;
                }
                continue;
            } catch (EOFException unused) {
            } catch (Throwable th) {
                interfaceC0259Bb.AEm();
                throw th;
            }
            interfaceC0259Bb.AEm();
        }
        InterfaceC0258Ba interfaceC0258Ba3 = this.A00;
        if (interfaceC0258Ba3 != null) {
            interfaceC0258Ba3.A8e(this.A01);
            return this.A00;
        }
        throw new C0736Vd(A00(24, 34, 114) + C0409Hx.A0S(this.A02) + A00(0, 24, 116), uri);
    }

    public final void A03() {
        if (this.A00 != null) {
            this.A00 = null;
        }
    }
}
