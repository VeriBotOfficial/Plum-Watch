package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcelable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.facebook.ads.internal.androidx.support.v7.widget.LinearLayoutManager$SavedState;
import com.facebook.ads.internal.util.parcelable.WrappedParcelable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class ZC extends AbstractC00994c implements InterfaceC01094o {
    public static byte[] A0F;
    public static String[] A0G = {"VKH6HNPW", "5SG7ZkmA1SrYT5HpW6e3lHPIEdQjCnoY", "GUFAcNFlkHbDslOxTlAKu2zM5da70L8W", "8EarDdUd0wjX", "ogiAdIZLqFL2ODTGKcli7xbzAuQZVFku", "k0c9canuweazyFazM74f3pFcokchiBr", "yJQv9VjGutzUoxdr6", "vBYUiSK7FkagYmvZS"};
    public int A00;
    public int A01;
    public int A02;
    public LinearLayoutManager$SavedState A03;
    public C4M A04;
    public boolean A05;
    public int A06;
    public C4H A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public final C4F A0D;
    public final C4G A0E;

    public static String A0T(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0F, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 118);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0V() {
        A0F = new byte[]{30, 25, 1, 22, 27, 30, 19, 87, 24, 5, 30, 18, 25, 3, 22, 3, 30, 24, 25, 77};
    }

    static {
        A0V();
    }

    public ZC(Context context) {
        this(context, 1, false);
    }

    public ZC(Context context, int r4, boolean z) {
        this.A0A = false;
        this.A05 = false;
        this.A0C = false;
        this.A0B = true;
        this.A01 = -1;
        this.A02 = Integer.MIN_VALUE;
        this.A03 = null;
        this.A0D = new C4F(this);
        this.A0E = new C4G();
        this.A06 = 2;
        A2E(r4);
        A0h(z);
        A1V(true);
    }

    private final int A04(int r6, C01054k c01054k, C01124r c01124r) {
        if (A0W() == 0 || r6 == 0) {
            return 0;
        }
        this.A07.A0B = true;
        A2D();
        int absDy = r6 > 0 ? 1 : -1;
        int consumed = Math.abs(r6);
        A0Y(absDy, consumed, true, c01124r);
        int r1 = this.A07.A07;
        int layoutDirection = A08(c01054k, this.A07, c01124r, false);
        int r2 = r1 + layoutDirection;
        if (r2 < 0) {
            return 0;
        }
        int absDy2 = consumed > r2 ? absDy * r2 : r6;
        int layoutDirection2 = -absDy2;
        this.A04.A0J(layoutDirection2);
        this.A07.A04 = absDy2;
        return absDy2;
    }

    private int A05(int r6, C01054k c01054k, C01124r c01124r, boolean z) {
        int gap = this.A04.A07() - r6;
        if (gap > 0) {
            int r4 = -A04(-gap, c01054k, c01124r);
            int r7 = r6 + r4;
            if (z) {
                int r3 = this.A04.A07();
                int fixOffset = A0G[0].length();
                if (fixOffset == 7) {
                    throw new RuntimeException();
                }
                A0G[0] = "DiKLRwr5Jced9h1IWYQQBSe";
                int r5 = r3 - r7;
                if (r5 > 0) {
                    this.A04.A0J(r5);
                    return r5 + r4;
                }
            }
            return r4;
        }
        return 0;
    }

    private int A06(int r4, C01054k c01054k, C01124r c01124r, boolean z) {
        int r5;
        int gap = r4 - this.A04.A0A();
        if (gap > 0) {
            int r2 = -A04(gap, c01054k, c01124r);
            int r6 = r4 + r2;
            if (z && (r5 = r6 - this.A04.A0A()) > 0) {
                this.A04.A0J(-r5);
                return r2 - r5;
            }
            return r2;
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0097  */
    /* JADX WARN: Code duplicated, block: B:41:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0033 A[EDGE_INSN: B:47:0x0033->B:16:0x0033 BREAK  A[LOOP:0: B:9:0x001d->B:48:0x001d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x001d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x001d A[SYNTHETIC] */
    private final int A08(C01054k c01054k, C4H c4h, C01124r c01124r, boolean z) {
        boolean z2;
        int remainingSpace;
        int r7 = c4h.A00;
        int start = c4h.A07;
        if (start != Integer.MIN_VALUE) {
            int start2 = c4h.A00;
            if (start2 < 0) {
                int r1 = c4h.A07;
                int start3 = c4h.A00;
                c4h.A07 = r1 + start3;
            }
            A0e(c01054k, c4h);
        }
        int r5 = c4h.A00;
        int start4 = c4h.A02;
        int r6 = r5 + start4;
        C4G c4g = this.A0E;
        while (true) {
            if ((!c4h.A09 && r6 <= 0) || !c4h.A05(c01124r)) {
                break;
            }
            c4g.A00();
            A2H(c01054k, c01124r, c4h, c4g);
            if (c4g.A01) {
                break;
            }
            int r2 = c4h.A06;
            int remainingSpace2 = c4g.A00;
            int start5 = c4h.A05;
            c4h.A06 = r2 + (remainingSpace2 * start5);
            if (!c4g.A03 || this.A07.A08 != null || !c01124r.A07()) {
                int remainingSpace3 = c4h.A00;
                int start6 = c4g.A00;
                c4h.A00 = remainingSpace3 - start6;
                int start7 = c4g.A00;
                r6 -= start7;
            }
            int start8 = c4h.A07;
            if (start8 != Integer.MIN_VALUE) {
                int remainingSpace4 = c4h.A07;
                int start9 = c4g.A00;
                c4h.A07 = remainingSpace4 + start9;
                int start10 = c4h.A00;
                if (start10 < 0) {
                    int r8 = c4h.A07;
                    int r3 = c4h.A00;
                    int remainingSpace5 = A0G[0].length();
                    if (remainingSpace5 != 7) {
                        A0G[5] = "4Yaap7YPoeEmBfNVznjneaOXF1T3Chf";
                        c4h.A07 = r8 + r3;
                    }
                }
                A0e(c01054k, c4h);
                if (z) {
                    z2 = c4g.A02;
                    remainingSpace = A0G[0].length();
                    if (remainingSpace != 7) {
                        A0G[1] = "BoRZmQ3r1kYFEVrzuprqJgVQBsgHE2ov";
                        if (z2) {
                            break;
                        }
                    }
                }
            } else if (z) {
                z2 = c4g.A02;
                remainingSpace = A0G[0].length();
                if (remainingSpace != 7) {
                    A0G[1] = "BoRZmQ3r1kYFEVrzuprqJgVQBsgHE2ov";
                    if (z2) {
                        break;
                        break;
                    }
                }
            }
            throw new RuntimeException();
        }
        int start11 = c4h.A00;
        return r7 - start11;
    }

    private int A09(C01124r c01124r) {
        if (A0W() != 0) {
            A2D();
            return C01164v.A00(c01124r, this.A04, A0R(!this.A0B, true), A0Q(!this.A0B, true), this, this.A0B);
        }
        if (A0G[5].length() != 31) {
            throw new RuntimeException();
        }
        A0G[5] = "JS1EmTokFkofHdCiZDqGUekHou375gK";
        return 0;
    }

    private int A0A(C01124r c01124r) {
        if (A0W() == 0) {
            return 0;
        }
        A2D();
        return C01164v.A02(c01124r, this.A04, A0R(!this.A0B, true), A0Q(!this.A0B, true), this, this.A0B, this.A05);
    }

    private int A0B(C01124r c01124r) {
        if (A0W() != 0) {
            A2D();
            return C01164v.A01(c01124r, this.A04, A0R(!this.A0B, true), A0Q(!this.A0B, true), this, this.A0B);
        }
        String[] strArr = A0G;
        if (strArr[2].charAt(4) == strArr[4].charAt(4)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0G;
        strArr2[2] = "SnDsIEYZVkVP365fclIsQ2wSHS1GnuqA";
        strArr2[4] = "cd1sjhoNq3y2dBxKlbos6To2J3BafTHs";
        return 0;
    }

    private final int A0C(C01124r c01124r) {
        if (c01124r.A06()) {
            return this.A04.A0B();
        }
        return 0;
    }

    private View A0D() {
        return A0H(0, A0W());
    }

    private View A0E() {
        return A0H(A0W() - 1, -1);
    }

    private View A0F() {
        return A0t(this.A05 ? 0 : A0W() - 1);
    }

    private View A0G() {
        return A0t(this.A05 ? A0W() - 1 : 0);
    }

    private final View A0H(int r5, int r6) {
        int next;
        int acceptableBoundsFlag;
        int preferredBoundsFlag;
        A2D();
        if (r6 > r5) {
            next = 1;
        } else {
            next = r6 < r5 ? -1 : 0;
        }
        if (next == 0) {
            View viewA0t = A0t(r5);
            String[] strArr = A0G;
            String str = strArr[6];
            String str2 = strArr[7];
            int length = str.length();
            int next2 = str2.length();
            if (length != next2) {
                throw new RuntimeException();
            }
            A0G[5] = "tEP4S10y6AtQbDA9ff3H424KLTnX0k7";
            return viewA0t;
        }
        int preferredBoundsFlag2 = this.A04.A0F(A0t(r5));
        int next3 = this.A04.A0A();
        if (preferredBoundsFlag2 < next3) {
            acceptableBoundsFlag = 16644;
            preferredBoundsFlag = 16388;
        } else {
            acceptableBoundsFlag = 4161;
            preferredBoundsFlag = 4097;
        }
        int next4 = this.A00;
        if (next4 == 0) {
            return super.A04.A00(r5, r6, acceptableBoundsFlag, preferredBoundsFlag);
        }
        return super.A05.A00(r5, r6, acceptableBoundsFlag, preferredBoundsFlag);
    }

    private final View A0J(int r7, int r8, boolean z, boolean z2) {
        int r4;
        A2D();
        int r3 = 0;
        if (z) {
            r4 = 24579;
        } else {
            r4 = 320;
        }
        if (z2) {
            r3 = 320;
        }
        int r5 = this.A00;
        int acceptableBoundsFlag = A0G[1].charAt(30);
        if (acceptableBoundsFlag != 111) {
            throw new RuntimeException();
        }
        String[] strArr = A0G;
        strArr[2] = "NnwW0AnvRBQDKBAe7Vp9NN4SqY6y39Zg";
        strArr[4] = "snWQRfIRwdJNOSPMdDWVpUmegwlUrdsl";
        if (r5 == 0) {
            return super.A04.A00(r7, r8, r4, r3);
        }
        return super.A05.A00(r7, r8, r4, r3);
    }

    private View A0K(C01054k c01054k, C01124r c01124r) {
        return A2C(c01054k, c01124r, 0, A0W(), c01124r.A03());
    }

    private View A0L(C01054k c01054k, C01124r c01124r) {
        return A2C(c01054k, c01124r, A0W() - 1, -1, c01124r.A03());
    }

    private View A0M(C01054k c01054k, C01124r c01124r) {
        return this.A05 ? A0D() : A0E();
    }

    private View A0N(C01054k c01054k, C01124r c01124r) {
        return this.A05 ? A0E() : A0D();
    }

    private View A0O(C01054k c01054k, C01124r c01124r) {
        return this.A05 ? A0K(c01054k, c01124r) : A0L(c01054k, c01124r);
    }

    private View A0P(C01054k c01054k, C01124r c01124r) {
        return this.A05 ? A0L(c01054k, c01124r) : A0K(c01054k, c01124r);
    }

    private View A0Q(boolean z, boolean z2) {
        if (this.A05) {
            return A0J(0, A0W(), z, z2);
        }
        return A0J(A0W() - 1, -1, z, z2);
    }

    private View A0R(boolean z, boolean z2) {
        if (this.A05) {
            return A0J(A0W() - 1, -1, z, z2);
        }
        return A0J(0, A0W(), z, z2);
    }

    private final C4H A0S() {
        return new C4H();
    }

    private void A0U() {
        if (this.A00 == 1 || !A2J()) {
            this.A05 = this.A0A;
            return;
        }
        boolean z = !this.A0A;
        String[] strArr = A0G;
        if (strArr[2].charAt(4) == strArr[4].charAt(4)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0G;
        strArr2[6] = "rvopS3hSB7itRsuyG";
        strArr2[7] = "9RTUShXs4ZXrU4n03";
        this.A05 = z;
    }

    private void A0W(int r4, int r5) {
        this.A07.A00 = this.A04.A07() - r5;
        this.A07.A03 = this.A05 ? -1 : 1;
        this.A07.A01 = r4;
        this.A07.A05 = 1;
        this.A07.A06 = r5;
        this.A07.A07 = Integer.MIN_VALUE;
    }

    private void A0X(int r4, int r5) {
        this.A07.A00 = r5 - this.A04.A0A();
        this.A07.A01 = r4;
        this.A07.A03 = this.A05 ? 1 : -1;
        this.A07.A05 = -1;
        this.A07.A06 = r5;
        this.A07.A07 = Integer.MIN_VALUE;
    }

    private void A0Y(int r6, int r7, boolean z, C01124r c01124r) {
        int r2;
        this.A07.A09 = A0i();
        this.A07.A02 = A0C(c01124r);
        this.A07.A05 = r6;
        int r4 = -1;
        if (r6 == 1) {
            this.A07.A02 += this.A04.A08();
            View viewA0F = A0F();
            C4H c4h = this.A07;
            if (!this.A05) {
                r4 = 1;
            }
            c4h.A03 = r4;
            this.A07.A01 = A0p(viewA0F) + this.A07.A03;
            this.A07.A06 = this.A04.A0C(viewA0F);
            r2 = this.A04.A0C(viewA0F) - this.A04.A07();
        } else {
            View viewA0G = A0G();
            this.A07.A02 += this.A04.A0A();
            this.A07.A03 = this.A05 ? 1 : -1;
            this.A07.A01 = A0p(viewA0G) + this.A07.A03;
            this.A07.A06 = this.A04.A0F(viewA0G);
            r2 = (-this.A04.A0F(viewA0G)) + this.A04.A0A();
        }
        this.A07.A00 = r7;
        if (z) {
            C4H c4h2 = this.A07;
            int scrollingOffset = c4h2.A00;
            c4h2.A00 = scrollingOffset - r2;
        }
        this.A07.A07 = r2;
        if (A0G[0].length() == 7) {
            throw new RuntimeException();
        }
        A0G[1] = "rmKnvh8FAT7bzRdUkYGsCRYa1fX1DRoz";
    }

    private void A0Z(C4F c4f) {
        A0W(c4f.A01, c4f.A00);
    }

    private void A0a(C4F c4f) {
        A0X(c4f.A01, c4f.A00);
    }

    private void A0b(C01054k c01054k, int r7) {
        int r4 = A0W();
        if (r7 < 0) {
            return;
        }
        int r3 = this.A04.A06() - r7;
        if (this.A05) {
            for (int i = 0; i < r4; i++) {
                View viewA0t = A0t(i);
                int childCount = this.A04.A0F(viewA0t);
                if (childCount >= r3) {
                    int childCount2 = this.A04.A0H(viewA0t);
                    if (childCount2 >= r3) {
                    }
                }
                A0d(c01054k, 0, i);
                return;
            }
            return;
        }
        for (int i2 = r4 - 1; i2 >= 0; i2--) {
            View viewA0t2 = A0t(i2);
            int childCount3 = this.A04.A0F(viewA0t2);
            if (childCount3 >= r3) {
                int childCount4 = this.A04.A0H(viewA0t2);
                if (childCount4 >= r3) {
                }
            }
            int childCount5 = r4 - 1;
            A0d(c01054k, childCount5, i2);
            return;
        }
    }

    private void A0c(C01054k c01054k, int r9) {
        if (r9 < 0) {
            return;
        }
        String[] strArr = A0G;
        if (strArr[2].charAt(4) == strArr[4].charAt(4)) {
            throw new RuntimeException();
        }
        A0G[0] = "66";
        int r5 = A0W();
        if (this.A05) {
            for (int r3 = r5 - 1; r3 >= 0; r3--) {
                View viewA0t = A0t(r3);
                int limit = this.A04.A0C(viewA0t);
                if (limit <= r9) {
                    C4M c4m = this.A04;
                    String[] strArr2 = A0G;
                    String str = strArr2[6];
                    String str2 = strArr2[7];
                    int childCount = str.length();
                    int limit2 = str2.length();
                    if (childCount != limit2) {
                        int limit3 = c4m.A0G(viewA0t);
                        if (limit3 <= r9) {
                        }
                    } else {
                        A0G[3] = "uDZbJl3GZvnd0";
                        int limit4 = c4m.A0G(viewA0t);
                        if (limit4 <= r9) {
                        }
                    }
                }
                int limit5 = r5 - 1;
                A0d(c01054k, limit5, r3);
                return;
            }
            return;
        }
        for (int r4 = 0; r4 < r5; r4++) {
            View viewA0t2 = A0t(r4);
            int r6 = this.A04.A0C(viewA0t2);
            int childCount2 = A0G[3].length();
            if (childCount2 == 28) {
                throw new RuntimeException();
            }
            A0G[1] = "ET87P0AumYMcjI6vylu4qFXoEmTHeXod";
            if (r6 <= r9) {
                int limit6 = this.A04.A0G(viewA0t2);
                if (limit6 <= r9) {
                }
            }
            A0d(c01054k, 0, r4);
            return;
        }
    }

    private void A0d(C01054k c01054k, int r3, int r4) {
        if (r3 == r4) {
            return;
        }
        if (r4 > r3) {
            for (int i = r4 - 1; i >= r3; i--) {
                A14(i, c01054k);
            }
            return;
        }
        while (r3 > r4) {
            A14(r3, c01054k);
            r3--;
        }
    }

    private void A0e(C01054k c01054k, C4H c4h) {
        if (!c4h.A0B || c4h.A09) {
            return;
        }
        int r3 = c4h.A05;
        String[] strArr = A0G;
        if (strArr[6].length() == strArr[7].length()) {
            String[] strArr2 = A0G;
            strArr2[2] = "M7iaeQoExhHh03f7x1XNzmreS2Lq1zJK";
            strArr2[4] = "3weclwG7n9RXAySrMV3Jn51LrKgutG4n";
            if (r3 == -1) {
                int r4 = c4h.A07;
                if (A0G[1].charAt(30) == 'o') {
                    A0G[3] = "CiNTyTfZO3PW6tP";
                    A0b(c01054k, r4);
                    return;
                }
            } else {
                A0c(c01054k, c4h.A07);
                return;
            }
        }
        throw new RuntimeException();
    }

    private void A0f(C01054k c01054k, C01124r c01124r, int scrapExtraEnd, int scrapExtraEnd2) {
        if (!c01124r.A08() || A0W() == 0 || c01124r.A07() || !A26()) {
            return;
        }
        int r5 = 0;
        int scrapExtraStart = 0;
        List<AbstractC01154u> listA0J = c01054k.A0J();
        int i = listA0J.size();
        int r7 = A0p(A0t(0));
        for (int scrapSize = 0; scrapSize < i; scrapSize++) {
            AbstractC01154u abstractC01154u = listA0J.get(scrapSize);
            if (!abstractC01154u.A0c()) {
                int direction = 1;
                if ((abstractC01154u.A0I() < r7) != this.A05) {
                    direction = -1;
                }
                if (direction == -1) {
                    r5 += this.A04.A0D(abstractC01154u.A0H);
                } else {
                    scrapExtraStart += this.A04.A0D(abstractC01154u.A0H);
                }
            }
        }
        this.A07.A08 = listA0J;
        if (r5 > 0) {
            A0X(A0p(A0G()), scrapExtraEnd);
            this.A07.A02 = r5;
            this.A07.A00 = 0;
            this.A07.A04();
            A08(c01054k, this.A07, c01124r, false);
        }
        if (scrapExtraStart > 0) {
            A0W(A0p(A0F()), scrapExtraEnd2);
            this.A07.A02 = scrapExtraStart;
            this.A07.A00 = 0;
            this.A07.A04();
            A08(c01054k, this.A07, c01124r, false);
        }
        this.A07.A08 = null;
    }

    private void A0g(C01054k c01054k, C01124r c01124r, C4F c4f) {
        if (A0k(c01124r, c4f)) {
            return;
        }
        boolean zA0j = A0j(c01054k, c01124r, c4f);
        String[] strArr = A0G;
        if (strArr[2].charAt(4) == strArr[4].charAt(4)) {
            throw new RuntimeException();
        }
        A0G[3] = "XDJ2jDWhUW9a7iN";
        if (zA0j) {
            return;
        }
        c4f.A02();
        c4f.A01 = this.A0C ? c01124r.A03() - 1 : 0;
    }

    private final void A0h(boolean z) {
        A22(null);
        if (z == this.A0A) {
            return;
        }
        this.A0A = z;
        A0y();
    }

    private final boolean A0i() {
        return this.A04.A09() == 0 && this.A04.A06() == 0;
    }

    private boolean A0j(C01054k c01054k, C01124r c01124r, C4F c4f) {
        View viewA0P;
        int r0;
        if (A0W() == 0) {
            return false;
        }
        View viewA0s = A0s();
        if (viewA0s != null && c4f.A06(viewA0s, c01124r)) {
            c4f.A05(viewA0s);
            return true;
        }
        if (this.A08 != this.A0C) {
            return false;
        }
        if (c4f.A02) {
            viewA0P = A0O(c01054k, c01124r);
        } else {
            viewA0P = A0P(c01054k, c01124r);
        }
        if (viewA0P == null) {
            return false;
        }
        c4f.A04(viewA0P);
        if (!c01124r.A07() && A26()) {
            if (this.A04.A0F(viewA0P) >= this.A04.A07() || this.A04.A0C(viewA0P) < this.A04.A0A()) {
                if (c4f.A02) {
                    r0 = this.A04.A07();
                } else {
                    r0 = this.A04.A0A();
                }
                c4f.A00 = r0;
            }
        }
        return true;
    }

    private boolean A0k(C01124r c01124r, C4F c4f) {
        int r3;
        int startGap;
        if (c01124r.A07() || (r3 = this.A01) == -1) {
            return false;
        }
        if (r3 < 0 || r3 >= c01124r.A03()) {
            this.A01 = -1;
            this.A02 = Integer.MIN_VALUE;
            return false;
        }
        c4f.A01 = this.A01;
        LinearLayoutManager$SavedState linearLayoutManager$SavedState = this.A03;
        if (linearLayoutManager$SavedState == null || !linearLayoutManager$SavedState.A01()) {
            if (this.A02 == Integer.MIN_VALUE) {
                View viewA1q = A1q(this.A01);
                if (viewA1q != null) {
                    if (this.A04.A0D(viewA1q) > this.A04.A0B()) {
                        c4f.A02();
                        return true;
                    }
                    if (this.A04.A0F(viewA1q) - this.A04.A0A() < 0) {
                        c4f.A00 = this.A04.A0A();
                        c4f.A02 = false;
                        return true;
                    }
                    int endGap = this.A04.A07() - this.A04.A0C(viewA1q);
                    if (endGap < 0) {
                        c4f.A00 = this.A04.A07();
                        c4f.A02 = true;
                        return true;
                    }
                    if (c4f.A02) {
                        int startGap2 = this.A04.A0C(viewA1q);
                        C4M c4m = this.A04;
                        String[] strArr = A0G;
                        String str = strArr[2];
                        String str2 = strArr[4];
                        int endGap2 = str.charAt(4);
                        if (endGap2 == str2.charAt(4)) {
                            throw new RuntimeException();
                        }
                        A0G[3] = "ZbIhQvVoqDIGDPkO0OlvW9zioDplzu";
                        startGap = startGap2 + c4m.A05();
                    } else {
                        startGap = this.A04.A0F(viewA1q);
                    }
                    c4f.A00 = startGap;
                } else {
                    if (A0W() > 0) {
                        View child = A0t(0);
                        int endGap3 = A0p(child);
                        boolean z = this.A01 < endGap3;
                        boolean z2 = this.A05;
                        int endGap4 = A0G[1].charAt(30);
                        if (endGap4 != 111) {
                            throw new RuntimeException();
                        }
                        String[] strArr2 = A0G;
                        strArr2[2] = "1tNDA9T9nSDYektAgKE77gOe81bMFJSk";
                        strArr2[4] = "TZYqXNdWGZVKxzfIQyf7YZEk7yb7IRTm";
                        c4f.A02 = z == z2;
                    }
                    c4f.A02();
                }
                return true;
            }
            c4f.A02 = this.A05;
            if (this.A05) {
                c4f.A00 = this.A04.A07() - this.A02;
            } else {
                c4f.A00 = this.A04.A0A() + this.A02;
            }
            return true;
        }
        c4f.A02 = this.A03.A02;
        if (c4f.A02) {
            c4f.A00 = this.A04.A07() - this.A03.A00;
        } else {
            c4f.A00 = this.A04.A0A() + this.A03.A00;
        }
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00994c
    public int A1h(int r3, C01054k c01054k, C01124r c01124r) {
        if (this.A00 == 1) {
            return 0;
        }
        return A04(r3, c01054k, c01124r);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00994c
    public int A1i(int r5, C01054k c01054k, C01124r c01124r) {
        if (this.A00 == 0) {
            return 0;
        }
        int r3 = A04(r5, c01054k, c01124r);
        String[] strArr = A0G;
        if (strArr[6].length() != strArr[7].length()) {
            throw new RuntimeException();
        }
        A0G[3] = "CDnF1shpb";
        return r3;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00994c
    public final int A1j(C01124r c01124r) {
        return A09(c01124r);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00994c
    public final int A1k(C01124r c01124r) {
        return A0A(c01124r);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00994c
    public final int A1l(C01124r c01124r) {
        return A0B(c01124r);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00994c
    public final int A1m(C01124r c01124r) {
        return A09(c01124r);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00994c
    public final int A1n(C01124r c01124r) {
        return A0A(c01124r);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00994c
    public final int A1o(C01124r c01124r) {
        return A0B(c01124r);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00994c
    public final Parcelable A1p() {
        if (this.A03 != null) {
            return new WrappedParcelable(new LinearLayoutManager$SavedState(this.A03));
        }
        LinearLayoutManager$SavedState linearLayoutManager$SavedState = new LinearLayoutManager$SavedState();
        if (A0W() > 0) {
            A2D();
            boolean didLayoutFromEnd = this.A08 ^ this.A05;
            linearLayoutManager$SavedState.A02 = didLayoutFromEnd;
            if (didLayoutFromEnd) {
                View refChild = A0F();
                linearLayoutManager$SavedState.A00 = this.A04.A07() - this.A04.A0C(refChild);
                linearLayoutManager$SavedState.A01 = A0p(refChild);
            } else {
                View viewA0G = A0G();
                linearLayoutManager$SavedState.A01 = A0p(viewA0G);
                linearLayoutManager$SavedState.A00 = this.A04.A0F(viewA0G) - this.A04.A0A();
            }
        } else {
            linearLayoutManager$SavedState.A00();
        }
        return new WrappedParcelable(linearLayoutManager$SavedState);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00994c
    public final View A1q(int r3) {
        int firstChild = A0W();
        if (firstChild == 0) {
            return null;
        }
        int childCount = r3 - A0p(A0t(0));
        if (childCount >= 0 && childCount < firstChild) {
            View viewA0t = A0t(childCount);
            if (A0p(viewA0t) == r3) {
                return viewA0t;
            }
        }
        return super.A1q(r3);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00994c
    public View A1r(View view, int r9, C01054k c01054k, C01124r c01124r) {
        int r2;
        View viewA0M;
        View nextCandidate;
        A0U();
        if (A0W() == 0 || (r2 = A2B(r9)) == Integer.MIN_VALUE) {
            return null;
        }
        A2D();
        A2D();
        int layoutDir = this.A04.A0B();
        A0Y(r2, (int) (layoutDir * 0.33333334f), false, c01124r);
        this.A07.A07 = Integer.MIN_VALUE;
        this.A07.A0B = false;
        A08(c01054k, this.A07, c01124r, true);
        if (r2 == -1) {
            viewA0M = A0N(c01054k, c01124r);
        } else {
            viewA0M = A0M(c01054k, c01124r);
        }
        if (r2 == -1) {
            nextCandidate = A0G();
        } else {
            nextCandidate = A0F();
        }
        boolean zHasFocusable = nextCandidate.hasFocusable();
        if (A0G[0].length() == 7) {
            throw new RuntimeException();
        }
        String[] strArr = A0G;
        strArr[2] = "JGtMOr7ZHjmwUVfbInfaZmEhr0nxGN38";
        strArr[4] = "jCrgpf8bwQbyd1C9u6FfAt5OnK6gBhSa";
        if (zHasFocusable) {
            if (viewA0M == null) {
                return null;
            }
            return nextCandidate;
        }
        return viewA0M;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00994c
    public C01004d A1s() {
        return new C01004d(-2, -2);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00994c
    public void A1t(int r2) {
        this.A01 = r2;
        this.A02 = Integer.MIN_VALUE;
        LinearLayoutManager$SavedState linearLayoutManager$SavedState = this.A03;
        if (linearLayoutManager$SavedState != null) {
            linearLayoutManager$SavedState.A00();
        }
        A0y();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00994c
    public final void A1u(int r4, int r5, C01124r c01124r, InterfaceC00974a interfaceC00974a) {
        if (this.A00 != 0) {
            r4 = r5;
        }
        int delta = A0W();
        if (delta == 0 || r4 == 0) {
            return;
        }
        A2D();
        int r1 = r4 > 0 ? 1 : -1;
        int delta2 = Math.abs(r4);
        A0Y(r1, delta2, true, c01124r);
        A2I(c01124r, this.A07, interfaceC00974a);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00994c
    public final void A1v(int r8, InterfaceC00974a interfaceC00974a) {
        boolean z;
        int direction;
        LinearLayoutManager$SavedState linearLayoutManager$SavedState = this.A03;
        if (linearLayoutManager$SavedState != null && linearLayoutManager$SavedState.A01()) {
            z = this.A03.A02;
            direction = this.A03.A01;
        } else {
            A0U();
            z = this.A05;
            int r3 = this.A01;
            String[] strArr = A0G;
            if (strArr[6].length() != strArr[7].length()) {
                throw new RuntimeException();
            }
            A0G[1] = "j12HxmlCdcFNOCf90EDMVBFIs8rsuaoM";
            if (r3 == -1) {
                direction = z ? r8 - 1 : 0;
            } else {
                direction = this.A01;
            }
        }
        int i = z ? -1 : 1;
        for (int r1 = 0; r1 < this.A06 && direction >= 0 && direction < r8; r1++) {
            interfaceC00974a.A3O(direction, 0);
            direction += i;
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00994c
    public final void A1w(Parcelable parcelable) {
        if (!(parcelable instanceof WrappedParcelable)) {
            return;
        }
        ClassLoader classLoader = getClass().getClassLoader();
        if (A0G[1].charAt(30) == 'o') {
            A0G[1] = "tHEWx5U9TGfOm0s3U2zrO5nR7UMaVIoI";
            if (classLoader == null) {
                return;
            }
            if (A0G[5].length() == 31) {
                A0G[3] = "tm";
                Parcelable state = ((WrappedParcelable) parcelable).unwrap(classLoader);
                if (state instanceof LinearLayoutManager$SavedState) {
                    this.A03 = (LinearLayoutManager$SavedState) state;
                    A0y();
                    return;
                }
                return;
            }
        }
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00994c
    public final void A1x(AccessibilityEvent accessibilityEvent) {
        super.A1x(accessibilityEvent);
        if (A0W() > 0) {
            accessibilityEvent.setFromIndex(A28());
            int r3 = A29();
            if (A0G[3].length() == 28) {
                throw new RuntimeException();
            }
            A0G[3] = "9E5bhv9RVKulu";
            accessibilityEvent.setToIndex(r3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:79:0x0208  */
    /* JADX WARN: Code duplicated, block: B:80:0x020b  */
    /* JADX WARN: Code duplicated, block: B:81:0x021c  */
    @Override // com.facebook.ads.redexgen.X.AbstractC00994c
    public void A1y(C01054k c01054k, C01124r c01124r) {
        int extraForStart;
        int extraForEnd;
        int extraForStart2;
        View viewA1q;
        int current;
        int current2;
        String[] strArr;
        int r4 = -1;
        if ((this.A03 != null || this.A01 != -1) && c01124r.A03() == 0) {
            A1I(c01054k);
            return;
        }
        LinearLayoutManager$SavedState linearLayoutManager$SavedState = this.A03;
        if (linearLayoutManager$SavedState != null && linearLayoutManager$SavedState.A01()) {
            this.A01 = this.A03.A01;
        }
        A2D();
        this.A07.A0B = false;
        A0U();
        View viewA0s = A0s();
        if (!this.A0D.A03 || this.A01 != -1 || this.A03 != null) {
            this.A0D.A03();
            this.A0D.A02 = this.A05 ^ this.A0C;
            A0g(c01054k, c01124r, this.A0D);
            C4F c4f = this.A0D;
            if (A0G[3].length() == 28) {
                throw new RuntimeException();
            }
            A0G[0] = "pP9DXN24lJAGcvrzmJLzNvbz";
            c4f.A03 = true;
        } else if (viewA0s != null && (this.A04.A0F(viewA0s) >= this.A04.A07() || this.A04.A0C(viewA0s) <= this.A04.A0A())) {
            this.A0D.A05(viewA0s);
        }
        int lastElement = A0C(c01124r);
        if (this.A07.A04 >= 0) {
            extraForStart = 0;
        } else {
            extraForStart = lastElement;
            lastElement = 0;
        }
        int extraForStart3 = extraForStart + this.A04.A0A();
        int startOffset = lastElement + this.A04.A08();
        if (c01124r.A07()) {
            int current3 = this.A01;
            String[] strArr2 = A0G;
            if (strArr2[6].length() != strArr2[7].length()) {
                A0G[1] = "HnPzY03honFOjhYT25K5WFAFMhFIclok";
                if (current3 != -1) {
                    if (this.A02 != Integer.MIN_VALUE && (viewA1q = A1q(current3)) != null) {
                        if (this.A05) {
                            current2 = this.A04.A07() - this.A04.A0C(viewA1q);
                            strArr = A0G;
                            if (strArr[2].charAt(4) != strArr[4].charAt(4)) {
                                A0G[5] = "r3FnQil1r32czyLALUutLd0XCkxYZ4G";
                                current = current2 - this.A02;
                            } else {
                                String[] strArr3 = A0G;
                                strArr3[2] = "sdmiyO1ExKOYMO2wbr6XNnW0K6t4WoaH";
                                strArr3[4] = "ty9AfnxQn4ghzZPCSImQPyrccPhuEwJu";
                                current = current2 - this.A02;
                            }
                        } else {
                            current = this.A02 - (this.A04.A0F(viewA1q) - this.A04.A0A());
                        }
                        if (current > 0) {
                            extraForStart3 += current;
                        } else {
                            startOffset -= current;
                        }
                    }
                }
            } else {
                String[] strArr4 = A0G;
                strArr4[2] = "wwbDuuRcKwQkcLvBFtW9wuMbOUuGYFzY";
                strArr4[4] = "YequbpJjhMyIl9uyXvP2gytASLo9xZ7L";
                if (current3 != -1) {
                    if (this.A02 != Integer.MIN_VALUE) {
                        if (this.A05) {
                            current2 = this.A04.A07() - this.A04.A0C(viewA1q);
                            strArr = A0G;
                            if (strArr[2].charAt(4) != strArr[4].charAt(4)) {
                                A0G[5] = "r3FnQil1r32czyLALUutLd0XCkxYZ4G";
                                current = current2 - this.A02;
                            } else {
                                String[] strArr5 = A0G;
                                strArr5[2] = "sdmiyO1ExKOYMO2wbr6XNnW0K6t4WoaH";
                                strArr5[4] = "ty9AfnxQn4ghzZPCSImQPyrccPhuEwJu";
                                current = current2 - this.A02;
                            }
                        } else {
                            current = this.A02 - (this.A04.A0F(viewA1q) - this.A04.A0A());
                        }
                        if (current > 0) {
                            extraForStart3 += current;
                        } else {
                            startOffset -= current;
                        }
                    }
                }
            }
        }
        if (this.A0D.A02) {
            if (this.A05) {
                r4 = 1;
            }
        } else if (!this.A05) {
            r4 = 1;
        }
        A2G(c01054k, c01124r, this.A0D, r4);
        A1H(c01054k);
        this.A07.A09 = A0i();
        this.A07.A0A = c01124r.A07();
        if (this.A0D.A02) {
            A0a(this.A0D);
            this.A07.A02 = extraForStart3;
            A08(c01054k, this.A07, c01124r, false);
            extraForStart2 = this.A07.A06;
            int r5 = this.A07.A01;
            if (this.A07.A00 > 0) {
                startOffset += this.A07.A00;
            }
            A0Z(this.A0D);
            this.A07.A02 = startOffset;
            this.A07.A01 += this.A07.A03;
            A08(c01054k, this.A07, c01124r, false);
            extraForEnd = this.A07.A06;
            if (this.A07.A00 > 0) {
                int r1 = this.A07.A00;
                A0X(r5, extraForStart2);
                this.A07.A02 = r1;
                A08(c01054k, this.A07, c01124r, false);
                extraForStart2 = this.A07.A06;
            }
        } else {
            A0Z(this.A0D);
            this.A07.A02 = startOffset;
            A08(c01054k, this.A07, c01124r, false);
            extraForEnd = this.A07.A06;
            int r6 = this.A07.A01;
            if (this.A07.A00 > 0) {
                extraForStart3 += this.A07.A00;
            }
            A0a(this.A0D);
            this.A07.A02 = extraForStart3;
            this.A07.A01 += this.A07.A03;
            A08(c01054k, this.A07, c01124r, false);
            extraForStart2 = this.A07.A06;
            if (this.A07.A00 > 0) {
                int r2 = this.A07.A00;
                A0W(r6, extraForEnd);
                this.A07.A02 = r2;
                A08(c01054k, this.A07, c01124r, false);
                extraForEnd = this.A07.A06;
            }
        }
        if (A0W() > 0) {
            if (this.A05 ^ this.A0C) {
                int r0 = A05(extraForEnd, c01054k, c01124r, true);
                int extraForStart4 = extraForStart2 + r0;
                int extraForEnd2 = extraForEnd + r0;
                int r3 = A06(extraForStart4, c01054k, c01124r, false);
                extraForStart2 = extraForStart4 + r3;
                extraForEnd = extraForEnd2 + r3;
            } else {
                int r7 = A06(extraForStart2, c01054k, c01124r, true);
                int extraForStart5 = extraForStart2 + r7;
                int extraForEnd3 = extraForEnd + r7;
                int r8 = A05(extraForEnd3, c01054k, c01124r, false);
                extraForStart2 = extraForStart5 + r8;
                extraForEnd = extraForEnd3 + r8;
            }
        }
        A0f(c01054k, c01124r, extraForStart2, extraForEnd);
        if (!c01124r.A07()) {
            this.A04.A0I();
        } else {
            this.A0D.A03();
        }
        this.A08 = this.A0C;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00994c
    public void A1z(C01124r c01124r) {
        super.A1z(c01124r);
        this.A03 = null;
        this.A01 = -1;
        this.A02 = Integer.MIN_VALUE;
        this.A0D.A03();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00994c
    public final void A20(ED ed, C01054k c01054k) {
        super.A20(ed, c01054k);
        if (this.A09) {
            A1I(c01054k);
            c01054k.A0P();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00994c
    public void A21(ED ed, C01124r c01124r, int r5) {
        ZB linearSmoothScroller = new ZB(ed.getContext());
        linearSmoothScroller.A0A(r5);
        A1L(linearSmoothScroller);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00994c
    public final void A22(String str) {
        if (this.A03 == null) {
            super.A22(str);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00994c
    public final boolean A23() {
        if (A0Y() != 1073741824 && A0i() != 1073741824) {
            boolean zA1W = A1W();
            if (A0G[0].length() == 7) {
                throw new RuntimeException();
            }
            A0G[0] = "ZYU5Lu8KJdo1W8";
            if (zA1W) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00994c
    public final boolean A24() {
        return this.A00 == 0;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00994c
    public final boolean A25() {
        return this.A00 == 1;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00994c
    public boolean A26() {
        return this.A03 == null && this.A08 == this.A0C;
    }

    public final int A27() {
        View child = A0J(0, A0W(), true, false);
        if (child == null) {
            return -1;
        }
        return A0p(child);
    }

    public final int A28() {
        View child = A0J(0, A0W(), false, true);
        if (child == null) {
            return -1;
        }
        return A0p(child);
    }

    public final int A29() {
        View child = A0J(A0W() - 1, -1, false, true);
        if (child == null) {
            return -1;
        }
        return A0p(child);
    }

    public final int A2A() {
        return this.A00;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0026, code lost:
    
        if (r3 == 1) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002d, code lost:
    
        if (A2J() == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001c, code lost:
    
        if (r3 == 1) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        return -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int A2B(int r8) {
        /*
            r7 = this;
            r6 = -1
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = 1
            switch(r8) {
                case 1: goto L8;
                case 2: goto L31;
                case 17: goto L3e;
                case 33: goto L46;
                case 66: goto L4e;
                case 130: goto L54;
                default: goto L7;
            }
        L7:
            return r5
        L8:
            int r3 = r7.A00
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.ZC.A0G
            r0 = 6
            r1 = r2[r0]
            r0 = 7
            r0 = r2[r0]
            int r1 = r1.length()
            int r0 = r0.length()
            if (r1 == r0) goto L1f
            if (r3 != r4) goto L29
        L1e:
            return r6
        L1f:
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.ZC.A0G
            java.lang.String r1 = "tdW2fzf"
            r0 = 3
            r2[r0] = r1
            if (r3 != r4) goto L29
            goto L1e
        L29:
            boolean r0 = r7.A2J()
            if (r0 == 0) goto L30
            return r4
        L30:
            return r6
        L31:
            int r0 = r7.A00
            if (r0 != r4) goto L36
            return r4
        L36:
            boolean r0 = r7.A2J()
            if (r0 == 0) goto L3d
            return r6
        L3d:
            return r4
        L3e:
            int r0 = r7.A00
            if (r0 != 0) goto L43
        L42:
            return r6
        L43:
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L42
        L46:
            int r0 = r7.A00
            if (r0 != r4) goto L4b
        L4a:
            return r6
        L4b:
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L4a
        L4e:
            int r0 = r7.A00
            if (r0 != 0) goto L53
            r5 = 1
        L53:
            return r5
        L54:
            int r3 = r7.A00
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.ZC.A0G
            r0 = 1
            r1 = r1[r0]
            r0 = 30
            char r1 = r1.charAt(r0)
            r0 = 111(0x6f, float:1.56E-43)
            if (r1 == r0) goto L6b
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L6b:
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.ZC.A0G
            java.lang.String r1 = "6DQtaB3lJkGKNvmH8s9QQc68TsOBLDE"
            r0 = 3
            r2[r0] = r1
            if (r3 != r4) goto L75
            r5 = 1
        L75:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.ZC.A2B(int):int");
    }

    public View A2C(C01054k c01054k, C01124r c01124r, int r10, int r11, int r12) {
        A2D();
        View view = null;
        View view2 = null;
        int r4 = this.A04.A0A();
        int boundsEnd = this.A04.A07();
        int boundsStart = r11 > r10 ? 1 : -1;
        while (r10 != r11) {
            View outOfBoundsMatch = A0t(r10);
            int r0 = A0p(outOfBoundsMatch);
            if (r0 >= 0 && r0 < r12) {
                if (((C01004d) outOfBoundsMatch.getLayoutParams()).A02()) {
                    if (view == null) {
                        view = outOfBoundsMatch;
                    }
                } else if (this.A04.A0F(outOfBoundsMatch) >= boundsEnd || this.A04.A0C(outOfBoundsMatch) < r4) {
                    if (view2 == null) {
                        view2 = outOfBoundsMatch;
                    }
                } else {
                    return outOfBoundsMatch;
                }
            }
            r10 += boundsStart;
        }
        return view2 != null ? view2 : view;
    }

    public final void A2D() {
        if (this.A07 == null) {
            this.A07 = A0S();
        }
        if (this.A04 == null) {
            this.A04 = C4M.A02(this, this.A00);
        }
    }

    public final void A2E(int r5) {
        if (r5 != 0 && r5 != 1) {
            throw new IllegalArgumentException(A0T(0, 20, 1) + r5);
        }
        if (A0G[1].charAt(30) != 'o') {
            throw new RuntimeException();
        }
        A0G[1] = "wMuOUB68W5cmyVCUMue198JFnL9Wkeot";
        A22(null);
        if (r5 == this.A00) {
            return;
        }
        this.A00 = r5;
        this.A04 = null;
        A0y();
    }

    public final void A2F(int r4, int r5) {
        this.A01 = r4;
        this.A02 = r5;
        LinearLayoutManager$SavedState linearLayoutManager$SavedState = this.A03;
        if (linearLayoutManager$SavedState != null) {
            linearLayoutManager$SavedState.A00();
        }
        A0y();
        if (A0G[1].charAt(30) != 'o') {
            throw new RuntimeException();
        }
        A0G[3] = "tDl3kZGUKMTs";
    }

    public void A2G(C01054k c01054k, C01124r c01124r, C4F c4f, int r4) {
    }

    public void A2H(C01054k c01054k, C01124r c01124r, C4H c4h, C4G c4g) {
        int r11;
        int right;
        int r10;
        int r12;
        View viewA03 = c4h.A03(c01054k);
        if (viewA03 == null) {
            c4g.A01 = true;
            return;
        }
        C01004d c01004d = (C01004d) viewA03.getLayoutParams();
        if (c4h.A08 == null) {
            if (this.A05 == (c4h.A05 == -1)) {
                A17(viewA03);
            } else {
                A19(viewA03, 0);
            }
        } else {
            boolean z = this.A05;
            int bottom = c4h.A05;
            if (z == (bottom == -1)) {
                A16(viewA03);
            } else {
                A18(viewA03, 0);
            }
        }
        A1A(viewA03, 0, 0);
        c4g.A00 = this.A04.A0D(viewA03);
        if (this.A00 == 1) {
            if (A2J()) {
                r12 = A0h() - A0f();
                r10 = r12 - this.A04.A0E(viewA03);
            } else {
                r10 = A0e();
                r12 = this.A04.A0E(viewA03) + r10;
            }
            if (c4h.A05 == -1) {
                right = c4h.A06;
                r11 = c4h.A06 - c4g.A00;
            } else {
                r11 = c4h.A06;
                right = c4h.A06 + c4g.A00;
            }
        } else {
            r11 = A0g();
            right = this.A04.A0E(viewA03) + r11;
            int bottom2 = c4h.A05;
            if (bottom2 == -1) {
                r12 = c4h.A06;
                int r13 = c4h.A06;
                int bottom3 = c4g.A00;
                r10 = r13 - bottom3;
            } else {
                r10 = c4h.A06;
                int r14 = c4h.A06;
                int bottom4 = c4g.A00;
                r12 = r14 + bottom4;
            }
        }
        A1B(viewA03, r10, r11, r12, right);
        if (c01004d.A02() || c01004d.A01()) {
            c4g.A03 = true;
        }
        c4g.A02 = viewA03.hasFocusable();
    }

    public void A2I(C01124r c01124r, C4H c4h, InterfaceC00974a interfaceC00974a) {
        int r2 = c4h.A01;
        if (r2 >= 0) {
            int pos = c01124r.A03();
            if (r2 < pos) {
                int pos2 = c4h.A07;
                interfaceC00974a.A3O(r2, Math.max(0, pos2));
            }
        }
    }

    public final boolean A2J() {
        return A0a() == 1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01094o
    public final PointF A4L(int r7) {
        if (A0W() == 0) {
            return null;
        }
        int r5 = (r7 < A0p(A0t(0))) != this.A05 ? -1 : 1;
        int r4 = this.A00;
        int firstChildPos = A0G[0].length();
        if (firstChildPos == 7) {
            throw new RuntimeException();
        }
        A0G[5] = "5EjIyJt0kzQOvAP28HqeuGPqaebz9kN";
        if (r4 == 0) {
            return new PointF(r5, 0.0f);
        }
        return new PointF(0.0f, r5);
    }
}
