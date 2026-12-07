package com.facebook.ads.redexgen.X;

import android.view.View;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0864aB implements InterfaceC00200w {
    public static byte[] A02;
    public static String[] A03 = {"7FIKHU9lgq27", "AgQqvAltXhi1bYF8zppFCZ", "CRAmwsbXNtyv0vmCJJ9qOPCwxUiND3E6", "ItQqdqoRYHMWKQzbVRTeHzNwEAi", "W2szVhKnaW", "HNVKE5hkEvipBMdeuLWXlSQ07SgK2Jmi", "9NOG2BA2dnlUEqMWgY53wMXC47FXKBrl", "EneshuO9jiHnlHF2bjWwp7WA0EKVaMOF"};
    public final /* synthetic */ C0336Ex A00;
    public final /* synthetic */ Runnable A01;

    public static String A00(int r4, int r5, int r6) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, r4, r4 + r5);
        for (int r7 = 0; r7 < bArrCopyOfRange.length; r7++) {
            byte b = (byte) ((bArrCopyOfRange[r7] - r6) - 16);
            if (A03[2].charAt(4) == 'y') {
                throw new RuntimeException();
            }
            String[] strArr = A03;
            strArr[5] = "2VG06oAYTcRzKBDE7gWFCU36hzL5px1b";
            strArr[7] = "j1xG2z3v9jq0UO66H2WqYNbpklLAu6IG";
            bArrCopyOfRange[r7] = b;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{116, 118, 118, -95, 119, -97, -97, 116, -124, -93, -80, -80, -89, -76, 98, -85, -81, -78, -76, -89, -75, -75, -85, -79, -80, 98, -88, -85, -76, -89, -90, -118, -119, 93, 124, -119, -119, -128, -115, 103, -118, -126, -126, -124, -119, -126, 100, -120, -117, -115, -128, -114, -114, -124, -118, -119};
    }

    static {
        A01();
    }

    public C0864aB(C0336Ex c0336Ex, Runnable runnable) {
        this.A00 = c0336Ex;
        this.A01 = runnable;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00200w
    public final void AAi(C0899ak c0899ak) {
        this.A00.A01.A0E().A3q();
        this.A00.A06.A0C();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00200w
    public final void AAj(C0899ak c0899ak, View view) {
        this.A00.A01.A0E().A3p(c0899ak == ((AbstractC0862a9) this.A00).A00);
        if (c0899ak != ((AbstractC0862a9) this.A00).A00) {
            return;
        }
        this.A00.A0E().removeCallbacks(this.A01);
        InterfaceC00120o interfaceC00120o = ((AbstractC0862a9) this.A00).A01;
        ((AbstractC0862a9) this.A00).A01 = c0899ak;
        this.A00.A00 = view;
        if (!this.A00.A0C) {
            this.A00.A06.A0F(c0899ak);
        } else {
            this.A00.A06.A0E(view);
            this.A00.A0M(interfaceC00120o);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00200w
    public final void AAk(C0899ak c0899ak) {
        JU.A05(A00(31, 25, 11), A00(8, 23, 50), A00(0, 8, 46));
        this.A00.A01.A0E().A3s();
        this.A00.A06.A0D();
        this.A00.A0K();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00200w
    public final void ABm(C0899ak c0899ak, JG jg) {
        this.A00.A01.A0E().A3r(c0899ak == ((AbstractC0862a9) this.A00).A00, jg.A03().getErrorCode());
        if (c0899ak != ((AbstractC0862a9) this.A00).A00) {
            return;
        }
        this.A00.A0E().removeCallbacks(this.A01);
        this.A00.A0M(c0899ak);
        this.A00.ABH(jg);
    }
}
