package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0663Sf implements OY {
    public static byte[] A01;
    public final /* synthetic */ AnonymousClass96 A00;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 23);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-49, -53, -64, -40};
    }

    public C0663Sf(AnonymousClass96 anonymousClass96) {
        this.A00 = anonymousClass96;
    }

    @Override // com.facebook.ads.redexgen.X.OY
    public final void ADO(String str, JSONObject jSONObject) {
        if (str.equals(A00(0, 4, 72))) {
            this.A00.AFn();
            if (IP.A1X(this.A00.A07)) {
                this.A00.A07.A0A().AB1();
            }
        }
        this.A00.A0F.A0h(str, jSONObject);
    }
}
