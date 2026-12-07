package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC0828Yy extends C4Y {
    public static String[] A01 = {"ufm8s7LRmOM7", "sIBwdoM05ajejE", "0NxvrnR7UZDHrBy4xVhLU5lsqzWJ5R3x", "FsILnIqpIa8iE3wffvJrO4tNlZdDmpUd", "wKnqjXSh8f61FKWyknAGi8xlXXoDdiLA", "lpMPMGmveEx5YZPPZgDkriuB4nzdouJK", "fQPzW90JHWOApVaaQbndX59CGXgCnXlm", "Pp9SKBa6RS3IfLIGXA9e4oeVKGHa5CsE"};
    public boolean A00 = true;

    public abstract boolean A0R(AbstractC01154u abstractC01154u);

    public abstract boolean A0S(AbstractC01154u abstractC01154u);

    public abstract boolean A0T(AbstractC01154u abstractC01154u, int r2, int r3, int r4, int r5);

    public abstract boolean A0U(AbstractC01154u abstractC01154u, AbstractC01154u abstractC01154u2, int r3, int r4, int r5, int r6);

    @Override // com.facebook.ads.redexgen.X.C4Y
    public final boolean A0D(AbstractC01154u abstractC01154u) {
        return !this.A00 || abstractC01154u.A0b();
    }

    @Override // com.facebook.ads.redexgen.X.C4Y
    public final boolean A0E(AbstractC01154u abstractC01154u, C4X c4x, C4X c4x2) {
        if (c4x != null && (c4x.A01 != c4x2.A01 || c4x.A03 != c4x2.A03)) {
            return A0T(abstractC01154u, c4x.A01, c4x.A03, c4x2.A01, c4x2.A03);
        }
        return A0R(abstractC01154u);
    }

    @Override // com.facebook.ads.redexgen.X.C4Y
    public final boolean A0F(AbstractC01154u abstractC01154u, C4X c4x, C4X c4x2) {
        int r4 = c4x.A01;
        int r5 = c4x.A03;
        View view = abstractC01154u.A0H;
        int oldLeft = c4x2 == null ? view.getLeft() : c4x2.A01;
        int oldTop = c4x2 == null ? view.getTop() : c4x2.A03;
        if (!abstractC01154u.A0c() && (r4 != oldLeft || r5 != oldTop)) {
            view.layout(oldLeft, oldTop, view.getWidth() + oldLeft, view.getHeight() + oldTop);
            return A0T(abstractC01154u, r4, r5, oldLeft, oldTop);
        }
        return A0S(abstractC01154u);
    }

    @Override // com.facebook.ads.redexgen.X.C4Y
    public final boolean A0G(AbstractC01154u abstractC01154u, C4X c4x, C4X c4x2) {
        if (c4x.A01 != c4x2.A01 || c4x.A03 != c4x2.A03) {
            return A0T(abstractC01154u, c4x.A01, c4x.A03, c4x2.A01, c4x2.A03);
        }
        A0O(abstractC01154u);
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.C4Y
    public final boolean A0H(AbstractC01154u abstractC01154u, AbstractC01154u abstractC01154u2, C4X c4x, C4X c4x2) {
        int fromTop;
        int toLeft;
        int r6 = c4x.A01;
        int fromLeft = c4x.A03;
        if (abstractC01154u2.A0h()) {
            fromTop = c4x.A01;
            toLeft = c4x.A03;
        } else {
            fromTop = c4x2.A01;
            toLeft = c4x2.A03;
        }
        int toTop = A01[1].length();
        if (toTop != 14) {
            throw new RuntimeException();
        }
        A01[1] = "7F8ns227Orjao7";
        return A0U(abstractC01154u, abstractC01154u2, r6, fromLeft, fromTop, toLeft);
    }

    public final void A0N(AbstractC01154u abstractC01154u) {
        A0C(abstractC01154u);
    }

    public final void A0O(AbstractC01154u abstractC01154u) {
        A0C(abstractC01154u);
    }

    public final void A0P(AbstractC01154u abstractC01154u) {
        A0C(abstractC01154u);
    }

    public final void A0Q(AbstractC01154u abstractC01154u, boolean z) {
        A0C(abstractC01154u);
    }
}
