package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.facebook.ads.AdError;
import com.facebook.ads.AdSettings;
import com.facebook.ads.internal.protocol.AdErrorType;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0852Zz implements InterfaceC00471y {
    public static byte[] A04;
    public static String[] A05 = {"iEaWyjzULIZCFnp1nESlU5XZjwcvRjHd", "KbGYZiX8Pduw0KfpYwrRe1NWFWC1OMxy", "fhu9engps4P6WEn4zln6smGq5lQXex4h", "tbT6PfDqIL055", "rKa5gX4b0", "TAsNWcfBygYGmj6nueBPL3we7Mc4FYi0", "mn5595Nd0", "gAb4cPpeQcskkpTdmUE6rt9G8rZq3FNo"};
    public EnumC00461x A00 = EnumC00461x.A03;
    public EnumC00461x A01 = EnumC00461x.A03;
    public final AbstractC0849Zw A02;
    public final YA A03;

    public static String A00(int r4, int r5, int r6) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, r4, r4 + r5);
        int r7 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A05;
            if (strArr[7].charAt(1) != strArr[5].charAt(1)) {
                throw new RuntimeException();
            }
            A05[0] = "d2XCtNqKB2PlkmIVLWNasBjUSsZJOiBr";
            if (r7 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[r7] = (byte) ((bArrCopyOfRange[r7] - r6) - 29);
            r7++;
        }
    }

    public static void A01() {
        A04 = new byte[]{-73, 11, 6, -73, 118, 104, -95, -73, -67, 104, -85, -87, -74, 104, -85, -80, -87, -74, -81, -83, 104, -111, -74, -68, -83, -81, -70, -87, -68, -79, -73, -74, 104, -115, -70, -70, -73, -70, 104, -75, -73, -84, -83, 104, -86, -63, 104, -69, -83, -68, -68, -79, -74, -81, 104, -119, -84, -101, -83, -68, -68, -79, -74, -81, -69, 118, -69, -83, -68, -111, -74, -68, -83, -81, -70, -87, -68, -79, -73, -74, -115, -70, -70, -73, -70, -107, -73, -84, -83, 112, 113, 112, 108, 107, -97, -114, -109, -113, -104, -115, -113, 120, -113, -98, -95, -103, -100, -107, -103, -59, -62, -64, 115, -41, -14, -17, -18, -25, -96, -23, -18, -12, -27, -14, -18, -31, -20, -96, -12, -14, -31, -18, -13, -23, -12, -23, -17, -18, -82, -15, 0, -7, -67, -64, -78, -75, 121, 122, -63, -74, -67, -59, 118, 119, 15, 3, -4, 15, -69, 4, 14, -69, -4, 7, 13, 0, -4, -1, 20, -69, -25, -22, -36, -33, -28, -23, -30, -57, -69, -25, -22, -36, -33, -32, -33, -69, 10, 13, -69, -18, -29, -22, -14, -28, -23, -30, -45, -57, -64, -45, 127, -56, -46, 127, -64, -53, -47, -60, -64, -61, -40, 127, -78, -89, -82, -74, -88, -83, -90, -14, -26, -33, -14, -98, -25, -15, -98, -20, -19, -14, -98, -54, -51, -65, -62, -61, -62};
    }

    static {
        A01();
    }

    public C0852Zz(YA ya, AbstractC0849Zw abstractC0849Zw) {
        this.A03 = ya;
        this.A02 = abstractC0849Zw;
    }

    private void A02(EnumC00461x enumC00461x, EnumC00461x enumC00461x2) {
        String strA00 = A00(113, 26, 99);
        StringBuilder sb = new StringBuilder();
        String errorTitle = A00(108, 5, 54);
        StringBuilder sbAppend = sb.append(errorTitle).append(enumC00461x);
        String errorTitle2 = A00(0, 4, 122);
        String string = sbAppend.append(errorTitle2).append(enumC00461x2).toString();
        InterfaceC01817w interfaceC01817wA07 = this.A03.A07();
        int r4 = C01827x.A0e;
        C01837y c01837y = new C01837y(strA00, string);
        String errorTitle3 = A00(139, 3, 115);
        interfaceC01817wA07.A9M(errorTitle3, r4, c01837y);
        String errorTitle4 = strA00 + ' ' + string;
        this.A03.A0E().AGX(errorTitle4);
    }

    private void A03(String str, String str2, boolean z) {
        AdSettings.IntegrationErrorMode integrationErrorModeA00 = C00431u.A00(this.A03);
        String str3 = String.format(Locale.US, AdErrorType.INCORRECT_API_CALL_ERROR.getDefaultErrorMessage(), str, str2);
        String strA00 = A00(139, 3, 115);
        String strA01 = A00(91, 17, 13);
        if (!z) {
            Log.e(strA01, str3);
            this.A03.A07().A9M(strA00, C01827x.A0c, new C01837y(str3));
            this.A03.A0E().AGW(str3);
            return;
        }
        switch (C00451w.A00[integrationErrorModeA00.ordinal()]) {
            case 1:
                String errorMessage = str3 + A00(4, 87, 43);
                throw new C00481z(errorMessage);
            case 2:
                this.A02.A05();
                this.A02.A06(10, AdErrorType.INCORRECT_STATE_ERROR, str3);
                this.A03.A0E().AGW(str3);
                Log.e(strA01, str3);
                this.A03.A07().A9M(strA00, C01827x.A0c, new C01837y(str3));
                break;
        }
        Log.e(strA01, str3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00471y
    public final boolean A5Y() {
        boolean z = (this.A00 == EnumC00461x.A03 || this.A00 == EnumC00461x.A05) && this.A01 != EnumC00461x.A08;
        if (z) {
            this.A00 = EnumC00461x.A07;
        } else {
            A03(A00(142, 6, 52), A00(154, 42, 126), false);
        }
        return !z;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00471y
    public final boolean A5Z() {
        boolean z = this.A00 == EnumC00461x.A06 && (this.A01 != EnumC00461x.A08 || IP.A0h(this.A03));
        if (z) {
            this.A00 = EnumC00461x.A03;
            this.A01 = EnumC00461x.A08;
        } else {
            EnumC00461x enumC00461x = this.A00;
            EnumC00461x enumC00461x2 = EnumC00461x.A06;
            String strA00 = A00(148, 6, 49);
            if (enumC00461x != enumC00461x2) {
                A03(strA00, A00(219, 18, 97), true);
            } else {
                A03(strA00, A00(196, 23, 66), false);
            }
        }
        return !z;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00471y
    public final EnumC00461x A5r() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00471y
    public final void AFC(EnumC00461x enumC00461x) {
        this.A00 = enumC00461x;
        this.A01 = enumC00461x;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00471y
    public final void AFG(AdError adError) {
        this.A00 = EnumC00461x.A05;
        this.A01 = EnumC00461x.A05;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00471y
    public final void AFK() {
        if (this.A00 != EnumC00461x.A07) {
            A02(this.A00, EnumC00461x.A06);
        }
        this.A00 = EnumC00461x.A06;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00471y
    public final void AFU() {
        if (this.A01 != EnumC00461x.A08) {
            A02(this.A00, EnumC00461x.A09);
        }
        this.A01 = EnumC00461x.A09;
    }
}
