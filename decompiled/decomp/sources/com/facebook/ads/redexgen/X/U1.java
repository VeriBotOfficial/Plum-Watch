package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class U1 extends K8 {
    public static byte[] A01;
    public static String[] A02 = {"562InPUOhACtlwCEtN", "R5lwX4z8RDFVh5E8umVQyGbxSoVGO", "CYUCoKvLVtAS439EMb", "ChKnavF9Nqo0oetaNymcfBGaHAWTYXo2", "g5ZzVDftJQYE4wszTnHA7JY3RdMW3", "1hyLjyvULyVtl4OO", "Eld6CqAd7cnvJnvbiWS", "Re88eRXq7VTIVsZrXxwUq3yVYBRsOkYZ"};
    public final /* synthetic */ Context A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 11);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{86, -123, -123, 98, 126, -125, 104, 121, -128, 107, 122, -121, -120, 126, -124, -125};
    }

    static {
        A02();
    }

    public U1(Context context) {
        this.A00 = context;
    }

    @Override // com.facebook.ads.redexgen.X.K8
    public final void A06() {
        int returnMinSdkVersion;
        if (C0469Kk.A02 == EnumC0468Kj.A02) {
            return;
        }
        SharedPreferences sharedPreferencesA00 = C0453Jt.A00(this.A00);
        String strA00 = A00(0, 16, 10);
        int r0 = sharedPreferencesA00.getInt(strA00, -1);
        if (r0 != -1) {
            int unused = C0469Kk.A00 = r0;
            C0469Kk.A02 = EnumC0468Kj.A02;
            return;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            returnMinSdkVersion = C0469Kk.A03(this.A00);
        } else {
            returnMinSdkVersion = C0469Kk.A02(this.A00);
        }
        int unused2 = C0469Kk.A00 = returnMinSdkVersion;
        if (A02[7].charAt(31) == 'G') {
            throw new RuntimeException();
        }
        A02[3] = "Y4NBnL2AiN9ppE2ANDhRNdYoO8WQhPKC";
        sharedPreferencesA00.edit().putInt(strA00, returnMinSdkVersion).commit();
        C0469Kk.A02 = EnumC0468Kj.A02;
    }
}
