package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewParent;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2z, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C00722z {
    public static String[] A05 = {"efs8eZdEWHsCfUb6qOzicmMnQm4SneBY", "GPD1kjm6fR3i7blABsL8PkfqVt5tQ0ec", "1ZMAOqgxiysbgCK2QhJ8YR6mzQdOOVTU", "tADzoHnDRwqyF4JfOWpRm", "", "2dCxtsKJi8key4A0", "YZUwpVg0T4azRRaUQd2X9mlkfrI9cQeh", "C6BrW2LKkOXM7XSn"};
    public ViewParent A00;
    public ViewParent A01;
    public boolean A02;
    public int[] A03;
    public final View A04;

    public C00722z(View view) {
        this.A04 = view;
    }

    private ViewParent A00(int r2) {
        switch (r2) {
            case 0:
                return this.A01;
            case 1:
                return this.A00;
            default:
                return null;
        }
    }

    private void A01(int r1, ViewParent viewParent) {
        switch (r1) {
            case 0:
                this.A01 = viewParent;
                break;
            case 1:
                this.A00 = viewParent;
                break;
        }
    }

    public final void A02() {
        A03(0);
    }

    public final void A03(int r3) {
        ViewParent viewParentA00 = A00(r3);
        if (viewParentA00 != null) {
            C3X.A02(viewParentA00, this.A04, r3);
            A01(r3, null);
        }
    }

    public final void A04(boolean z) {
        if (this.A02) {
            C3H.A08(this.A04);
        }
        this.A02 = z;
    }

    public final boolean A05() {
        return A09(0);
    }

    public final boolean A06() {
        return this.A02;
    }

    public final boolean A07(float f, float f2) {
        ViewParent viewParentA00;
        if (!A06() || (viewParentA00 = A00(0)) == null) {
            return false;
        }
        return C3X.A06(viewParentA00, this.A04, f, f2);
    }

    public final boolean A08(float f, float f2, boolean z) {
        ViewParent viewParentA00;
        if (!A06() || (viewParentA00 = A00(0)) == null) {
            return false;
        }
        return C3X.A07(viewParentA00, this.A04, f, f2, z);
    }

    public final boolean A09(int r2) {
        return A00(r2) != null;
    }

    public final boolean A0A(int r2) {
        return A0B(r2, 0);
    }

    public final boolean A0B(int r6, int r7) {
        if (A09(r7)) {
            return true;
        }
        if (A06()) {
            if (A05[0].charAt(13) == 't') {
                throw new RuntimeException();
            }
            String[] strArr = A05;
            strArr[6] = "WHooJguTbRSPJrOooyt3LEnarcCTCzBe";
            strArr[1] = "8Bjeqw0rr3DdKBFvYwfvH0FxnGa8049d";
            View view = this.A04;
            for (ViewParent parent = this.A04.getParent(); parent != null; parent = parent.getParent()) {
                if (C3X.A08(parent, view, this.A04, r6, r7)) {
                    A01(r7, parent);
                    C3X.A05(parent, view, this.A04, r6, r7);
                    return true;
                }
                if (parent instanceof View) {
                    view = (View) parent;
                }
            }
            return false;
        }
        return false;
    }

    public final boolean A0C(int r8, int r9, int r10, int r11, int[] r12) {
        return A0D(r8, r9, r10, r11, r12, 0);
    }

    public final boolean A0D(int r15, int r16, int r17, int r18, int[] r19, int startX) {
        ViewParent viewParentA00;
        if (!A06() || (viewParentA00 = A00(startX)) == null) {
            return false;
        }
        if (r15 != 0 || r16 != 0 || r17 != 0 || r18 != 0) {
            int r2 = 0;
            int r1 = 0;
            if (r19 != null) {
                this.A04.getLocationInWindow(r19);
                r2 = r19[0];
                r1 = r19[1];
            }
            C3X.A03(viewParentA00, this.A04, r15, r16, r17, r18, startX);
            if (r19 != null) {
                this.A04.getLocationInWindow(r19);
                r19[0] = r19[0] - r2;
                r19[1] = r19[1] - r1;
            }
            return true;
        }
        if (r19 != null) {
            r19[0] = 0;
            r19[1] = 0;
        }
        return false;
    }

    public final boolean A0E(int r7, int r8, int[] r9, int[] r10) {
        return A0F(r7, r8, r9, r10, 0);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0060  */
    public final boolean A0F(int startX, int startY, int[] r19, int[] r20, int r21) {
        ViewParent parent;
        int[] consumed = r19;
        if (!A06() || (parent = A00(r21)) == null) {
            return false;
        }
        if (startX != 0 || startY != 0) {
            int r7 = 0;
            int r6 = 0;
            if (A05[3].length() != 9) {
                A05[0] = "3VbjZKhXDsexEmt2meqPVZABMNEQkFPW";
                if (r20 != null) {
                    this.A04.getLocationInWindow(r20);
                    r7 = r20[0];
                    r6 = r20[1];
                }
                if (consumed == null) {
                    int[] r5 = this.A03;
                    String[] strArr = A05;
                    if (strArr[5].length() != strArr[7].length()) {
                        A05[4] = "";
                        if (r5 == null) {
                            this.A03 = new int[2];
                        }
                    } else {
                        String[] strArr2 = A05;
                        strArr2[5] = "gHL5QaZEq3qu3ZW6";
                        strArr2[7] = "on2hgQBHubksAtN0";
                        if (r5 == null) {
                            this.A03 = new int[2];
                        }
                    }
                    consumed = this.A03;
                }
                consumed[0] = 0;
                consumed[1] = 0;
                C3X.A04(parent, this.A04, startX, startY, consumed, r21);
                if (r20 != null) {
                    this.A04.getLocationInWindow(r20);
                    r20[0] = r20[0] - r7;
                    r20[1] = r20[1] - r6;
                }
                return (consumed[0] == 0 && consumed[1] == 0) ? false : true;
            }
            throw new RuntimeException();
        }
        if (r20 != null) {
            r20[0] = 0;
            r20[1] = 0;
        }
        return false;
    }
}
