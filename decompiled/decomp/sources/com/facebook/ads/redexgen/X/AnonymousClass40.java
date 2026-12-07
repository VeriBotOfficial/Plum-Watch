package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.40, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AnonymousClass40 {
    public static byte[] A03;
    public static String[] A04 = {"QoGKHhEqLDc7cPbroRD", "LQzzwNJ4o6QHlfYkxXGOUA5ejYw8qpDj", "6ipC3ASGLl4rMOedI", "OPBJh0aCf", "l4bQelOwEyQeTpTSi", "DWBJmVB67PV4ItRyT2e9caL16z1NK91I", "0G1mJvoVA", "nRnK55wdJbrp31Rh0MWe0TNMbF4aeg8Y"};
    public final InterfaceC00963z A01;
    public final C00953y A00 = new C00953y();
    public final List<View> A02 = new ArrayList();

    public static String A01(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 78);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        if (A04[5].charAt(2) != 'B') {
            throw new RuntimeException();
        }
        A04[1] = "YzFnrN17WwgSKMGcQI3u7PJ5Pdf81qGi";
        A03 = new byte[]{-81, -93, -21, -20, -25, -25, -24, -15, -93, -17, -20, -10, -9, -67, -23, -25, -18, -34, -29, -36, -107, -23, -28, -107, -22, -29, -35, -34, -39, -38, -107, -42, -107, -21, -34, -38, -20, -107, -23, -35, -42, -23, -107, -20, -42, -24, -107, -29, -28, -23, -107, -35, -34, -39, -39, -38, -29, -35, -48, -52, -34, -121, -48, -38, -121, -43, -42, -37, -121, -56, -121, -54, -49, -48, -45, -53, -109, -121, -54, -56, -43, -43, -42, -37, -121, -49, -48, -53, -52, -121};
    }

    static {
        A02();
    }

    public AnonymousClass40(InterfaceC00963z interfaceC00963z) {
        this.A01 = interfaceC00963z;
    }

    private int A00(int r5) {
        if (r5 < 0) {
            return -1;
        }
        int offset = this.A01.A6I();
        int limit = r5;
        while (limit < offset) {
            int r0 = r5 - (limit - this.A00.A03(limit));
            if (r0 == 0) {
                while (this.A00.A08(limit)) {
                    limit++;
                }
                return limit;
            }
            limit += r0;
        }
        return -1;
    }

    private void A03(View view) {
        this.A02.add(view);
        this.A01.ABG(view);
    }

    private boolean A04(View view) {
        if (this.A02.remove(view)) {
            this.A01.ABn(view);
            return true;
        }
        return false;
    }

    public final int A05() {
        return this.A01.A6I() - this.A02.size();
    }

    public final int A06() {
        return this.A01.A6I();
    }

    public final int A07(View view) {
        int r2 = this.A01.A8d(view);
        if (r2 == -1 || this.A00.A08(r2)) {
            return -1;
        }
        int index = this.A00.A03(r2);
        return r2 - index;
    }

    public final View A08(int r6) {
        int size = this.A02.size();
        for (int r3 = 0; r3 < size; r3++) {
            View view = this.A02.get(r3);
            AbstractC01154u abstractC01154uA6L = this.A01.A6L(view);
            int count = abstractC01154uA6L.A0I();
            if (count == r6 && !abstractC01154uA6L.A0b() && !abstractC01154uA6L.A0c()) {
                return view;
            }
        }
        return null;
    }

    public final View A09(int r3) {
        return this.A01.A6H(A00(r3));
    }

    public final View A0A(int r2) {
        return this.A01.A6H(r2);
    }

    public final void A0B() {
        this.A00.A04();
        for (int size = this.A02.size() - 1; size >= 0; size--) {
            this.A01.ABn(this.A02.get(size));
            this.A02.remove(size);
        }
        this.A01.AEW();
    }

    public final void A0C(int r3) {
        int r1 = A00(r3);
        this.A00.A09(r1);
        this.A01.A52(r1);
    }

    public final void A0D(int r4) {
        int r2 = A00(r4);
        View view = this.A01.A6H(r2);
        if (view == null) {
            return;
        }
        if (this.A00.A09(r2)) {
            A04(view);
        }
        this.A01.AEa(r2);
        if (A04[4].length() == 16) {
            throw new RuntimeException();
        }
        A04[7] = "KJlsfCUfVwwQNNRDjM0AzdkkAy1m1QjD";
    }

    public final void A0E(View view) {
        int r1 = this.A01.A8d(view);
        if (r1 >= 0) {
            this.A00.A06(r1);
            A03(view);
            return;
        }
        throw new IllegalArgumentException(A01(57, 33, 25) + view);
    }

    public final void A0F(View view) {
        int r1 = this.A01.A8d(view);
        if (r1 < 0) {
            return;
        }
        if (this.A00.A09(r1)) {
            A04(view);
        }
        this.A01.AEa(r1);
    }

    public final void A0G(View view) {
        int r1 = this.A01.A8d(view);
        if (r1 >= 0) {
            if (this.A00.A08(r1)) {
                this.A00.A05(r1);
                A04(view);
                return;
            }
            throw new RuntimeException(A01(14, 43, 39) + view);
        }
        throw new IllegalArgumentException(A01(57, 33, 25) + view);
    }

    public final void A0H(View view, int r7, ViewGroup.LayoutParams layoutParams, boolean z) {
        int r4;
        if (r7 < 0) {
            r4 = this.A01.A6I();
        } else {
            r4 = A00(r7);
        }
        C00953y c00953y = this.A00;
        if (A04[5].charAt(2) != 'B') {
            throw new RuntimeException();
        }
        A04[1] = "KHr0McsaN13zWmBdzhmfm62h5mt8zSB0";
        c00953y.A07(r4, z);
        if (z) {
            A03(view);
        }
        this.A01.A3a(view, r4, layoutParams);
    }

    public final void A0I(View view, int r4, boolean z) {
        int r1;
        if (r4 < 0) {
            r1 = this.A01.A6I();
        } else {
            r1 = A00(r4);
        }
        this.A00.A07(r1, z);
        if (z) {
            A03(view);
        }
        this.A01.addView(view, r1);
    }

    public final void A0J(View view, boolean z) {
        A0I(view, -1, z);
    }

    public final boolean A0K(View view) {
        return this.A02.contains(view);
    }

    public final boolean A0L(View view) {
        int r1 = this.A01.A8d(view);
        if (r1 == -1) {
            A04(view);
            if (A04[5].charAt(2) != 'B') {
                throw new RuntimeException();
            }
            A04[0] = "HipCYWSrBpzIS13Odtj";
            return true;
        }
        if (this.A00.A08(r1)) {
            this.A00.A09(r1);
            A04(view);
            this.A01.AEa(r1);
            return true;
        }
        return false;
    }

    public final String toString() {
        return this.A00.toString() + A01(0, 14, 53) + this.A02.size();
    }
}
