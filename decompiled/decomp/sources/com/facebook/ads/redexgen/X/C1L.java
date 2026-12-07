package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1L, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1L {
    public static byte[] A00;

    static {
        A02();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 74);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{43, 41, 58, 55, 61, 59, 45, 52, -39, -54, -37, -36, -46, -41, -48, 46, 33, 28, 29, 39, 23, 45, 42, 36};
    }

    public static List<C1D> A01(JSONArray jSONArray, JSONObject jSONObject, YA ya, C1P c1p) {
        ArrayList arrayList = new ArrayList();
        for (int r6 = 0; r6 < jSONArray.length(); r6++) {
            try {
                JSONObject jSONObject2 = jSONArray.getJSONObject(r6);
                if (r6 == 0) {
                    A03(jSONObject2, jSONObject);
                }
                C1D c1dA00 = C1D.A00(jSONObject2);
                c1p.A3J(c1dA00, jSONObject2);
                arrayList.add(c1dA00);
            } catch (JSONException e) {
                ya.A07().A9M(A00(8, 7, 31), C01827x.A2A, new C01837y(e));
            }
        }
        return arrayList;
    }

    public static void A03(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!next.equals(A00(15, 9, 110)) && !next.equals(A00(0, 8, 126)) && !jSONObject.has(next)) {
                jSONObject.put(next, jSONObject2.opt(next));
            }
        }
    }
}
