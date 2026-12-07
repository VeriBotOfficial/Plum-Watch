package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class ST extends AbstractC0608Qa {
    public static byte[] A01;
    public final /* synthetic */ AbstractC0579Ow A00;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 51);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{90, 81, 88, 80, 87, 92, 93, 102, 88, 93, 102, 80, 87, 93, 92, 65};
    }

    public ST(AbstractC0579Ow abstractC0579Ow) {
        this.A00 = abstractC0579Ow;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0608Qa
    public final void A03() {
        if (!this.A00.A08.A07()) {
            this.A00.A08.A05();
            if (!TextUtils.isEmpty(this.A00.A05.A11())) {
                Map<String, String> mapA05 = new NL().A03(this.A00.A0B).A02(this.A00.A08).A04(this.A00.A05.A0N()).A05();
                mapA05.put(A00(0, 16, 10), A00(0, 0, 11) + this.A00.A01);
                this.A00.A07.A9S(this.A00.A05.A11(), mapA05);
                C1R.A07(this.A00.A05.A0x(), this.A00.A06);
                this.A00.A06.A0E().A2g();
                if (!this.A00.A03) {
                    C2C.A00(this.A00.A05.A0M());
                }
                if (!this.A00.A04) {
                    this.A00.A09.A3z(this.A00.A0A.A74());
                }
            }
        }
    }
}
