package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0k, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C00090k {
    public static byte[] A00;
    public static String[] A01 = {"4Fi3cRKjKwjo", "pfwDmZC0EgnSHGG3akphHDiSxRpjxWfc", "OwKyFlCBYoW0NHpoiuFf2exuC", "FTixXnraWBf7yQ9sseM6khJqknPB2", "87lno6sBf8EnLpq9v2WrftgOrdI4V", "hcLSbPhFObKmfxN2jEGb0Jf71EM4", "MV7VLhl", "AE1L1nhQpeYYJvXkfFkincgpQRIdvuit"};

    public static String A02(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 56);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A00 = new byte[]{101, 64, 4, 77, 87, 4, 77, 74, 82, 69, 72, 77, 64, 69, 80, 65, 64, 4, 83, 77, 80, 76, 75, 81, 80, 4, 80, 75, 79, 65, 74, 10, 10, 27, 2, 39, 38, 55, 38, 32, 55, 42, 44, 45, 28, 48, 55, 49, 42, 45, 36, 48, 35, 36, 60, 43, 38, 35, 46, 43, 62, 35, 37, 36, 21, 40, 47, 34, 43, 60, 35, 37, 56, 98, 115, 96, 97, 123, 124, 117};
    }

    static {
        A05();
    }

    public static C0i A00(JSONObject jSONObject) {
        return C0i.A00(jSONObject.optString(A02(52, 21, 114)));
    }

    public static C0912ax A01(YA ya, JSONObject jSONObject, String str) {
        return new C0912ax(jSONObject, ya, str);
    }

    public static Collection<String> A03(YA ya, JSONObject jSONObject) {
        JSONArray jSONArray = null;
        try {
            String detectionStringJSON = jSONObject.optString(A02(35, 17, 123));
            if (!TextUtils.isEmpty(detectionStringJSON)) {
                JSONArray detectionStringsArray = new JSONArray(detectionStringJSON);
                jSONArray = detectionStringsArray;
            }
        } catch (JSONException e) {
            ya.A07().A9M(A02(73, 7, 42), C01827x.A2B, new C01837y(e));
        }
        return A04(jSONArray);
    }

    public static Collection<String> A04(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        HashSet hashSet = new HashSet();
        for (int i = 0; i < jSONArray.length(); i++) {
            hashSet.add(jSONArray.optString(i));
        }
        return hashSet;
    }

    public static boolean A06(YA ya, InterfaceC00080j interfaceC00080j, InterfaceC0417If interfaceC0417If) {
        C0i c0iA77 = interfaceC00080j.A77();
        if (c0iA77 != null) {
            C0i invalidationBehavior = C0i.A03;
            if (c0iA77 != invalidationBehavior) {
                boolean packageInstalled = false;
                Collection<String> collectionA6g = interfaceC00080j.A6g();
                if (collectionA6g == null || collectionA6g.isEmpty()) {
                    return false;
                }
                Iterator<String> it = collectionA6g.iterator();
                while (it.hasNext()) {
                    if (L3.A04(ya, it.next())) {
                        packageInstalled = true;
                        break;
                    }
                }
                C0i invalidationBehavior2 = C0i.A02;
                if (packageInstalled != (c0iA77 == invalidationBehavior2)) {
                    return false;
                }
                String strA6N = interfaceC00080j.A6N();
                boolean zIsEmpty = TextUtils.isEmpty(strA6N);
                String[] strArr = A01;
                String clientToken = strArr[7];
                if (clientToken.charAt(25) != strArr[1].charAt(25)) {
                    throw new RuntimeException();
                }
                A01[2] = "Y0XUyINdugWnNFuKX72emGLWk";
                if (!zIsEmpty) {
                    interfaceC0417If.A9T(strA6N, null);
                    return true;
                }
                ya.A07().A9M(A02(32, 3, 83), C01827x.A0Z, new C01837y(A02(0, 32, 28)));
                return true;
            }
        }
        return false;
    }
}
