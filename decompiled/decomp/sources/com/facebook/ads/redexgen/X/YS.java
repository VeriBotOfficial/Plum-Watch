package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class YS extends K8 {
    public static byte[] A01;
    public final /* synthetic */ C01365q A00;

    static {
        A02();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 18);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{62, 44, 44, 58, 43, 44};
    }

    public YS(C01365q c01365q) {
        this.A00 = c01365q;
    }

    @Override // com.facebook.ads.redexgen.X.K8
    public final void A06() {
        try {
            JSONArray jSONArray = this.A00.A05.getJSONArray(A00(0, 6, 77));
            for (int r3 = 0; r3 < jSONArray.length(); r3++) {
                C01345o assetData = C01345o.A00(jSONArray.getJSONObject(r3));
                this.A00.A09(assetData.A04, assetData);
            }
            this.A00.A02.A0W(new YU(this), new C6J(this.A00.A04, this.A00.A03));
        } catch (JSONException unused) {
            this.A00.A00.post(new YT(this));
        }
    }
}
