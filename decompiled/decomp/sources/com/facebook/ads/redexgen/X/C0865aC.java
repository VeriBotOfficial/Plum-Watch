package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdErrorType;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0865aC extends K8 {
    public static byte[] A03;
    public final /* synthetic */ C0899ak A00;
    public final /* synthetic */ C00411s A01;
    public final /* synthetic */ C0336Ex A02;

    static {
        A02();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 74);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A03 = new byte[]{32, 5, 0, 17, 21, 4, 19, 65, 21, 8, 12, 4, 14, 20, 21, 79};
    }

    public C0865aC(C0336Ex c0336Ex, C00411s c00411s, C0899ak c0899ak) {
        this.A02 = c0336Ex;
        this.A01 = c00411s;
        this.A00 = c0899ak;
    }

    @Override // com.facebook.ads.redexgen.X.K8
    public final void A06() {
        this.A02.A0P(this.A01);
        this.A02.A0M(this.A00);
        this.A02.ABH(new JG(AdErrorType.NETWORK_ERROR, A00(0, 16, 43)));
    }
}
