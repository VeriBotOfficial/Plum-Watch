package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import android.view.View;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4M, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class C4M {
    public static byte[] A03;
    public int A00;
    public final Rect A01;
    public final AbstractC00994c A02;

    static {
        A04();
    }

    public static String A03(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 54);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A03 = new byte[]{84, 83, 75, 92, 81, 84, 89, 29, 82, 79, 84, 88, 83, 73, 92, 73, 84, 82, 83};
    }

    public abstract int A06();

    public abstract int A07();

    public abstract int A08();

    public abstract int A09();

    public abstract int A0A();

    public abstract int A0B();

    public abstract int A0C(View view);

    public abstract int A0D(View view);

    public abstract int A0E(View view);

    public abstract int A0F(View view);

    public abstract int A0G(View view);

    public abstract int A0H(View view);

    public abstract void A0J(int r1);

    public C4M(AbstractC00994c abstractC00994c) {
        this.A00 = Integer.MIN_VALUE;
        this.A01 = new Rect();
        this.A02 = abstractC00994c;
    }

    public /* synthetic */ C4M(AbstractC00994c abstractC00994c, ZA za) {
        this(abstractC00994c);
    }

    public static ZA A00(AbstractC00994c abstractC00994c) {
        return new ZA(abstractC00994c);
    }

    public static Z9 A01(AbstractC00994c abstractC00994c) {
        return new Z9(abstractC00994c);
    }

    public static C4M A02(AbstractC00994c abstractC00994c, int r2) {
        switch (r2) {
            case 0:
                return A00(abstractC00994c);
            case 1:
                return A01(abstractC00994c);
            default:
                throw new IllegalArgumentException(A03(0, 19, 11));
        }
    }

    public final int A05() {
        if (Integer.MIN_VALUE == this.A00) {
            return 0;
        }
        return A0B() - this.A00;
    }

    public final void A0I() {
        this.A00 = A0B();
    }
}
