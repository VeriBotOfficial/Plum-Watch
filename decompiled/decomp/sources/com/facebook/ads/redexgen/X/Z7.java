package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class Z7 implements InterfaceC00963z {
    public static byte[] A01;
    public static String[] A02 = {"m0v39bkLL0n2S0xNgN89hz2dGOcTpwho", "Je1TSnUfgjz87J45b10M9zAxXIUpZahJ", "5NPz60Ycb2xlrnlJbjQuqitLPDDjbzHA", "GN4TkK3T6zCNiBjoupvxTPY", "uEyRXI1LEgEguUOEBvXDLSZ", "uM6injuc1j2LJ4wHPsuMaMxVec9yzmkB", "WB5Y9xOLXhFok7BjZ8qu5ygjzkxXvdjS", "QTx8NC78KyDJtqbkFzNokRxLjqTFyIiz"};
    public final /* synthetic */ ED A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 37);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-39, -9, 2, 2, -5, -6, -74, -9, 10, 10, -9, -7, -2, -74, 5, 4, -74, -9, -74, -7, -2, -1, 2, -6, -74, 13, -2, -1, -7, -2, -74, -1, 9, -74, 4, 5, 10, -74, -6, -5, 10, -9, -7, -2, -5, -6, -48, -74, -75, -77, -66, -66, -73, -74, 114, -74, -73, -58, -77, -75, -70, 114, -63, -64, 114, -77, -64, 114, -77, -66, -60, -73, -77, -74, -53, 114, -74, -73, -58, -77, -75, -70, -73, -74, 114, -75, -70, -69, -66, -74, 114};
    }

    static {
        A01();
    }

    public Z7(ED ed) {
        this.A00 = ed;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00963z
    public final void A3a(View view, int r7, ViewGroup.LayoutParams layoutParams) {
        AbstractC01154u abstractC01154uA0F = ED.A0F(view);
        if (abstractC01154uA0F != null) {
            if (abstractC01154uA0F.A0e() || abstractC01154uA0F.A0h()) {
                abstractC01154uA0F.A0P();
            } else {
                throw new IllegalArgumentException(A00(0, 48, 113) + abstractC01154uA0F + this.A00.A1I());
            }
        }
        this.A00.attachViewToParent(view, r7, layoutParams);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00963z
    public final void A52(int r6) {
        AbstractC01154u abstractC01154uA0F;
        View view = A6H(r6);
        if (view != null && (abstractC01154uA0F = ED.A0F(view)) != null) {
            if (!abstractC01154uA0F.A0e() || abstractC01154uA0F.A0h()) {
                abstractC01154uA0F.A0T(256);
            } else {
                throw new IllegalArgumentException(A00(48, 43, 45) + abstractC01154uA0F + this.A00.A1I());
            }
        }
        this.A00.detachViewFromParent(r6);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00963z
    public final View A6H(int r2) {
        return this.A00.getChildAt(r2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00963z
    public final int A6I() {
        return this.A00.getChildCount();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00963z
    public final AbstractC01154u A6L(View view) {
        return ED.A0F(view);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00963z
    public final int A8d(View view) {
        return this.A00.indexOfChild(view);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00963z
    public final void ABG(View view) {
        AbstractC01154u abstractC01154uA0F = ED.A0F(view);
        if (abstractC01154uA0F != null) {
            abstractC01154uA0F.A07(this.A00);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00963z
    public final void ABn(View view) {
        AbstractC01154u abstractC01154uA0F = ED.A0F(view);
        if (abstractC01154uA0F != null) {
            abstractC01154uA0F.A08(this.A00);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00963z
    public final void AEW() {
        int r3 = A6I();
        for (int r2 = 0; r2 < r3; r2++) {
            View viewA6H = A6H(r2);
            this.A00.A1j(viewA6H);
            viewA6H.clearAnimation();
        }
        this.A00.removeAllViews();
        String[] strArr = A02;
        String str = strArr[3];
        String str2 = strArr[4];
        int length = str.length();
        int count = str2.length();
        if (length != count) {
            throw new RuntimeException();
        }
        A02[2] = "YVtNrV2twtC96zFGqk3M5li58NeZhLji";
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00963z
    public final void AEa(int r5) {
        View childAt = this.A00.getChildAt(r5);
        if (childAt != null) {
            this.A00.A1j(childAt);
            childAt.clearAnimation();
        }
        ED ed = this.A00;
        if (A02[2].charAt(25) == 'R') {
            throw new RuntimeException();
        }
        A02[2] = "BurwQQkBxJzMJJK1acCycPqXpvrCcXzS";
        ed.removeViewAt(r5);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC00963z
    public final void addView(View view, int r3) {
        this.A00.addView(view, r3);
        this.A00.A1i(view);
    }
}
