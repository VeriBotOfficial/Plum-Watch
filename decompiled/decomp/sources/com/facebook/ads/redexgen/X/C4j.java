package com.facebook.ads.redexgen.X;

import android.util.SparseArray;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4j, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C4j {
    public static String[] A02 = {"hO0SXlIn7n5HXEBLx", "jESNVpuYnHPlnh4DZ", "CDLwN7DwmtArlNd144q1QIOvLDqs4yZF", "JntNhgZ58kYFXbwiJ6hzeVdvPNGn00kF", "yTsWpbzmHeCmcQEDkb0QkT5J3TV6CkfD", "Lh9pded4Clz2", "gnDNjs3GBImfOnnM5uEQWokXBd1c", "C4tnEN178k9sL9bIxtVolUttiI5dEdE5"};
    public SparseArray<C4i> A00 = new SparseArray<>();
    public int A01 = 0;

    private final long A00(long j, long j2) {
        if (j == 0) {
            return j2;
        }
        long j3 = j / 4;
        String[] strArr = A02;
        if (strArr[3].charAt(9) != strArr[7].charAt(9)) {
            throw new RuntimeException();
        }
        A02[4] = "GTVZcsVJP0WVKaHbsMtSVk9gu6Gyk4Ss";
        return (j3 * 3) + (j2 / 4);
    }

    private C4i A01(int r3) {
        C4i c4i = this.A00.get(r3);
        if (c4i == null) {
            C4i c4i2 = new C4i();
            this.A00.put(r3, c4i2);
            return c4i2;
        }
        return c4i;
    }

    private final void A02() {
        for (int r1 = 0; r1 < i; r1++) {
            this.A00.valueAt(r1).A03.clear();
        }
    }

    public final AbstractC01154u A03(int r5) {
        C4i c4i = this.A00.get(r5);
        if (c4i != null && !c4i.A03.isEmpty()) {
            ArrayList<AbstractC01154u> arrayList = c4i.A03;
            if (A02[4].charAt(1) != 'T') {
                throw new RuntimeException();
            }
            A02[6] = "6zOEmNGiTAHU1v9SGa3";
            return arrayList.remove(arrayList.size() - 1);
        }
        return null;
    }

    public final void A04() {
        this.A01--;
    }

    public final void A05(int r4, long j) {
        C4i c4iA01 = A01(r4);
        c4iA01.A01 = A00(c4iA01.A01, j);
    }

    public final void A06(int r4, long j) {
        C4i c4iA01 = A01(r4);
        c4iA01.A02 = A00(c4iA01.A02, j);
    }

    public final void A07(C4Q c4q) {
        this.A01++;
    }

    public final void A08(C4Q c4q, C4Q c4q2, boolean z) {
        if (c4q != null) {
            A04();
        }
        if (!z && this.A01 == 0) {
            A02();
        }
        if (c4q2 != null) {
            A07(c4q2);
        }
    }

    public final void A09(AbstractC01154u abstractC01154u) {
        int r1 = abstractC01154u.A0H();
        ArrayList<AbstractC01154u> arrayList = A01(r1).A03;
        int r2 = this.A00.get(r1).A00;
        int viewType = arrayList.size();
        if (r2 <= viewType) {
            return;
        }
        abstractC01154u.A0Q();
        String[] strArr = A02;
        String str = strArr[3];
        String str2 = strArr[7];
        int r3 = str.charAt(9);
        int viewType2 = str2.charAt(9);
        if (r3 != viewType2) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[1] = "TnDeXYrDbfmyODeGX";
        strArr2[5] = "ziritv0xfrad";
        arrayList.add(abstractC01154u);
    }

    public final boolean A0A(int r6, long j, long j2) {
        long j3 = A01(r6).A01;
        return j3 == 0 || j + j3 < j2;
    }

    public final boolean A0B(int r6, long j, long j2) {
        long j3 = A01(r6).A02;
        return j3 == 0 || j + j3 < j2;
    }
}
