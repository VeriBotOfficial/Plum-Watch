package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0673Sq implements N5 {
    public static byte[] A01;
    public static String[] A02 = {"BdhBL09M4Kf5pZVFq3hu", "RvApnOP5TrfSVKNiPYUqrJes", "fe7XFV8kXqba2R6pM5eLN8KkTFIqEiwl", "blbqgiQJp6cs", "NwOGI73VJjSa3U5NpZL78Ksqq7LFe", "B8ngslNEnR5wDlhREJljtiUu", "QAhn6ShnFRB2OsCPxSM", "0DHDykPyyqwhMMlodysb3VmSPsGurPgY"};
    public final /* synthetic */ C0668Sl A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 10);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{76, 74, 92, 75, 102, 87, 88, 79, 80, 94, 88, 77, 80, 86, 87, 102, 80, 88, 91};
    }

    static {
        A01();
    }

    public C0673Sq(C0668Sl c0668Sl) {
        this.A00 = c0668Sl;
    }

    @Override // com.facebook.ads.redexgen.X.N5
    public final void ACG(String str) {
        this.A00.A0U = false;
        this.A00.A0I.setProgress(100);
        LV.A0N(this.A00.A0I, 8);
        if (this.A00.A0G.A0l() && this.A00.A0J != null) {
            String strA0Q = this.A00.A0G.A0Q();
            if (!TextUtils.isEmpty(strA0Q)) {
                this.A00.A0J.loadUrl(strA0Q);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.N5
    public final void ACI(String str) {
        this.A00.A0U = true;
        LV.A0N(this.A00.A0I, 0);
        this.A00.A0H.setUrl(str);
        if (!this.A00.A0T && this.A00.A01 > 1) {
            this.A00.A0T = true;
            this.A00.A0e(A00(0, 19, 51));
        }
        C0668Sl.A03(this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.N5
    public final void ACa(int r5) {
        if (this.A00.A0U) {
            C0530Mx c0530Mx = this.A00.A0I;
            String[] strArr = A02;
            if (strArr[6].length() == strArr[3].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[2] = "QY4HeEjZ5INYif1SeRyocKWTC9N0iQjQ";
            strArr2[7] = "IhWprrJJT2Yl4c8tLv2o4taD3peu2qkx";
            c0530Mx.setProgress(r5);
        }
    }

    @Override // com.facebook.ads.redexgen.X.N5
    public final void ACf(String str) {
        this.A00.A0H.setTitle(str);
    }

    @Override // com.facebook.ads.redexgen.X.N5
    public final void ACh() {
        this.A00.A0L.A09().AAl(14);
    }
}
