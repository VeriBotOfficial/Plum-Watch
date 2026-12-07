package com.facebook.ads.redexgen.X;

import android.graphics.PointF;
import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class EE extends AbstractC0826Yw {
    public static String[] A02 = {"C44Ajl3kvJruV1G0pt7gVRuztfjSJyFq", "J5x5lFquh7whloqA7FngbvBzLsCb", "NWBvU5bW0Pue", "3", "BTAVkHunqM91yRRN2KcoYuZCergWfboL", "2NY5ANPTvwBPWrnTgdotgLNYCmp8", "bg7eF9CjngMlwdFplTojabi", "lLeEucKPPYu6Z0yxrpg2o1MG4v3W39r2"};
    public C4M A00;
    public C4M A01;

    private int A00(AbstractC00994c abstractC00994c, View view, C4M c4m) {
        int containerCenter;
        int r2 = c4m.A0F(view) + (c4m.A0D(view) / 2);
        if (abstractC00994c.A1X()) {
            int r1 = c4m.A0A();
            int childCenter = c4m.A0B();
            containerCenter = r1 + (childCenter / 2);
        } else {
            int childCenter2 = c4m.A06();
            containerCenter = childCenter2 / 2;
        }
        return r2 - containerCenter;
    }

    private View A01(AbstractC00994c abstractC00994c, C4M c4m) {
        int childCenter;
        int r5 = abstractC00994c.A0W();
        if (r5 == 0) {
            return null;
        }
        View view = null;
        if (abstractC00994c.A1X()) {
            int r6 = c4m.A0A();
            int r3 = c4m.A0B();
            if (A02[3].length() != 1) {
                throw new RuntimeException();
            }
            A02[4] = "QSrTWOl4jyYASaYHeqwJw7nAVlZS9nVf";
            int childCount = r3 / 2;
            childCenter = r6 + childCount;
        } else {
            int childCount2 = c4m.A06();
            childCenter = childCount2 / 2;
        }
        int i = Integer.MAX_VALUE;
        for (int absClosest = 0; absClosest < r5; absClosest++) {
            View viewA0t = abstractC00994c.A0t(absClosest);
            int r1 = c4m.A0F(viewA0t);
            int childCount3 = c4m.A0D(viewA0t);
            int childCount4 = Math.abs((r1 + (childCount3 / 2)) - childCenter);
            if (childCount4 < i) {
                i = childCount4;
                view = viewA0t;
            }
        }
        return view;
    }

    private View A02(AbstractC00994c abstractC00994c, C4M c4m) {
        int r6 = abstractC00994c.A0W();
        if (r6 == 0) {
            return null;
        }
        View closestChild = null;
        int childStart = Integer.MAX_VALUE;
        for (int r4 = 0; r4 < r6; r4++) {
            View viewA0t = abstractC00994c.A0t(r4);
            int childCount = c4m.A0F(viewA0t);
            if (childCount < childStart) {
                childStart = childCount;
                if (A02[3].length() != 1) {
                    throw new RuntimeException();
                }
                A02[3] = "0";
                closestChild = viewA0t;
            }
        }
        return closestChild;
    }

    private C4M A03(AbstractC00994c abstractC00994c) {
        C4M c4m = this.A00;
        if (c4m == null || c4m.A02 != abstractC00994c) {
            this.A00 = C4M.A00(abstractC00994c);
        }
        return this.A00;
    }

    private C4M A04(AbstractC00994c abstractC00994c) {
        C4M c4m = this.A01;
        if (c4m == null || c4m.A02 != abstractC00994c) {
            this.A01 = C4M.A01(abstractC00994c);
        }
        return this.A01;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0087  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.ads.redexgen.X.AbstractC0826Yw
    public final int A0C(AbstractC00994c abstractC00994c, int r11, int r12) {
        int centerPosition;
        boolean reverseLayout;
        int r8 = abstractC00994c.A0Z();
        if (r8 == 0) {
            return -1;
        }
        View viewA02 = null;
        if (abstractC00994c.A25()) {
            viewA02 = A02(abstractC00994c, A04(abstractC00994c));
        } else if (abstractC00994c.A24()) {
            C4M c4mA03 = A03(abstractC00994c);
            if (A02[3].length() != 1) {
                throw new RuntimeException();
            }
            A02[4] = "gb7KateBwDTMhlVKT6fWGE4qrSBelOuo";
            viewA02 = A02(abstractC00994c, c4mA03);
        }
        if (viewA02 == null || (centerPosition = abstractC00994c.A0p(viewA02)) == -1) {
            return -1;
        }
        if (abstractC00994c.A24()) {
            reverseLayout = r11 > 0;
        } else {
            reverseLayout = r12 > 0;
        }
        boolean z = false;
        if (abstractC00994c instanceof InterfaceC01094o) {
            int itemCount = r8 - 1;
            PointF pointFA4L = ((InterfaceC01094o) abstractC00994c).A4L(itemCount);
            if (A02[3].length() != 1) {
                String[] strArr = A02;
                strArr[6] = "yuw4mNpzW34AqVSRehlxNeo";
                strArr[2] = "wkUUhZpWZ02e";
                if (pointFA4L != null) {
                    z = pointFA4L.x >= 0.0f || pointFA4L.y < 0.0f;
                }
            } else {
                A02[0] = "mSLQWLSJnMsLfeZB8hd0gvJZQvTgwPgU";
                if (pointFA4L != null) {
                    z = pointFA4L.x >= 0.0f || pointFA4L.y < 0.0f;
                }
            }
        }
        if (z) {
            return reverseLayout ? centerPosition - 1 : centerPosition;
        }
        return reverseLayout ? centerPosition + 1 : centerPosition;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0826Yw
    public final View A0D(AbstractC00994c abstractC00994c) {
        if (abstractC00994c.A25()) {
            return A01(abstractC00994c, A04(abstractC00994c));
        }
        if (abstractC00994c.A24()) {
            return A01(abstractC00994c, A03(abstractC00994c));
        }
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0826Yw
    public final ZB A0E(AbstractC00994c abstractC00994c) {
        if (!(abstractC00994c instanceof InterfaceC01094o)) {
            return null;
        }
        return new EF(this, super.A00.getContext());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0826Yw
    public final int[] A0H(AbstractC00994c abstractC00994c, View view) {
        int[] r3 = new int[2];
        if (abstractC00994c.A24()) {
            r3[0] = A00(abstractC00994c, view, A03(abstractC00994c));
        } else {
            r3[0] = 0;
        }
        boolean zA25 = abstractC00994c.A25();
        String[] strArr = A02;
        if (strArr[1].length() != strArr[5].length()) {
            throw new RuntimeException();
        }
        A02[0] = "E62MX6H1I4NpqQbgkpQnwXfK7jhgOp7C";
        if (zA25) {
            r3[1] = A00(abstractC00994c, view, A04(abstractC00994c));
        } else {
            r3[1] = 0;
        }
        return r3;
    }
}
