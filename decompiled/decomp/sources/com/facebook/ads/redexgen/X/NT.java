package com.facebook.ads.redexgen.X;

import android.content.DialogInterface;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class NT implements DialogInterface.OnClickListener {
    public static byte[] A04;
    public final /* synthetic */ NW A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ Map A03;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 67);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{-84, -74, -94, -73, -70, -78, -94, -74, -73, -88, -77, -7, -9, -6, -22};
    }

    public NT(NW nw, Map map, String str, String str2) {
        this.A00 = nw;
        this.A03 = map;
        this.A01 = str;
        this.A02 = str2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int r7) {
        this.A03.put(A00(0, 11, 0), A00(11, 4, 66));
        this.A00.A06(this.A01, this.A02, this.A03);
    }
}
