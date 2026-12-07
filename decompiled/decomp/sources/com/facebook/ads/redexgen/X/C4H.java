package com.facebook.ads.redexgen.X;

import android.view.View;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4H, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C4H {
    public int A00;
    public int A01;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public boolean A09;
    public boolean A0B = true;
    public int A02 = 0;
    public boolean A0A = false;
    public List<AbstractC01154u> A08 = null;

    private View A00() {
        int size = this.A08.size();
        for (int r4 = 0; r4 < size; r4++) {
            View view = this.A08.get(r4).A0H;
            C01004d c01004d = (C01004d) view.getLayoutParams();
            if (!c01004d.A02()) {
                int i = this.A01;
                int size2 = c01004d.A00();
                if (i == size2) {
                    A02(view);
                    return view;
                }
            }
        }
        return null;
    }

    private final View A01(View view) {
        int size = this.A08.size();
        View view2 = null;
        int r4 = Integer.MAX_VALUE;
        for (int i = 0; i < size; i++) {
            View view3 = this.A08.get(i).A0H;
            C01004d c01004d = (C01004d) view3.getLayoutParams();
            if (view3 != view && !c01004d.A02()) {
                int r1 = c01004d.A00();
                int size2 = this.A01;
                int r2 = r1 - size2;
                int size3 = this.A03;
                int r3 = r2 * size3;
                if (r3 >= 0 && r3 < r4) {
                    view2 = view3;
                    r4 = r3;
                    if (r3 == 0) {
                        break;
                    }
                }
            }
        }
        return view2;
    }

    private final void A02(View view) {
        View closest = A01(view);
        if (closest == null) {
            this.A01 = -1;
        } else {
            this.A01 = ((C01004d) closest.getLayoutParams()).A00();
        }
    }

    public final View A03(C01054k c01054k) {
        if (this.A08 != null) {
            return A00();
        }
        View viewA0G = c01054k.A0G(this.A01);
        this.A01 += this.A03;
        return viewA0G;
    }

    public final void A04() {
        A02(null);
    }

    public final boolean A05(C01124r c01124r) {
        int r1 = this.A01;
        return r1 >= 0 && r1 < c01124r.A03();
    }
}
