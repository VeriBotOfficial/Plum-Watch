package com.facebook.ads.redexgen.X;

import android.util.Pair;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9c, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C02119c {
    public static String[] A0C = {"Lb1", "HAO", "yCHPPE9w0w81YCKuxFE6L9DmrxkJ2tU0", "DWgdxvM8Y7BV8jWWEqdgbbwmU3UKZQmt", "Bgm", "OOw1FrSehBTCipzYy8xUBx5", "Tcr4i3yvYCwS9F", "vvoyvovICPFY35FJOKkJE7b"};
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public C02099a A04;
    public C02099a A05;
    public C02099a A06;
    public AbstractC02329z A07;
    public Object A08;
    public boolean A09;
    public final C02309x A0A = new C02309x();
    public final C02319y A0B = new C02319y();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 22 out of bounds for length 22
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private C02109b A02(int r17, long j, long j2) {
        EW ew = new EW(r17, j2);
        this.A07.A09(ew.A02, this.A0A);
        int r3 = this.A0A.A04(j);
        long jA09 = r3 == -1 ? Long.MIN_VALUE : this.A0A.A09(r3);
        boolean zA0A = A0A(ew, jA09);
        return new C02109b(ew, j, jA09, -9223372036854775807L, jA09 == Long.MIN_VALUE ? this.A0A.A07() : jA09, zA0A, A0B(ew, zA0A));
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0173  */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 19 out of bounds for length 18
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private C02109b A03(C02099a c02099a, long j) {
        long jLongValue;
        C02109b c02109b = c02099a.A02;
        if (c02109b.A06) {
            int r7 = this.A07.A03(c02109b.A04.A02, this.A0A, this.A0B, this.A01, this.A09);
            if (r7 == -1) {
                return null;
            }
            int r9 = this.A07.A0A(r7, this.A0A, true).A00;
            Object obj = this.A0A.A03;
            long j2 = c02109b.A04.A03;
            if (this.A07.A0B(r9, this.A0B).A00 == r7) {
                Pair<Integer, Long> pairA08 = this.A07.A08(this.A0B, this.A0A, r9, -9223372036854775807L, Math.max(0L, (c02099a.A07() + c02109b.A01) - j));
                if (pairA08 == null) {
                    return null;
                }
                r7 = ((Integer) pairA08.first).intValue();
                jLongValue = ((Long) pairA08.second).longValue();
                if (c02099a.A01 != null) {
                    boolean zEquals = c02099a.A01.A09.equals(obj);
                    String[] strArr = A0C;
                    if (strArr[5].length() == strArr[7].length()) {
                        String[] strArr2 = A0C;
                        strArr2[4] = "1Mi";
                        strArr2[1] = "4wM";
                        if (zEquals) {
                            j2 = c02099a.A01.A02.A04.A03;
                        } else {
                            j2 = this.A02;
                            this.A02 = j2 + 1;
                        }
                    }
                } else {
                    j2 = this.A02;
                    this.A02 = j2 + 1;
                }
            } else {
                jLongValue = 0;
            }
            return A06(A07(r7, jLongValue, j2), jLongValue, jLongValue);
        }
        EW ew = c02109b.A04;
        this.A07.A09(ew.A02, this.A0A);
        if (ew.A01()) {
            int r6 = ew.A00;
            int r5 = this.A0A.A01(r6);
            if (r5 == -1) {
                return null;
            }
            int r8 = this.A0A.A03(r6, ew.A01);
            if (r8 >= r5) {
                return A02(ew.A02, c02109b.A00, ew.A03);
            }
            if (this.A0A.A0E(r6, r8)) {
                return A01(ew.A02, r6, r8, c02109b.A00, ew.A03);
            }
            return null;
        }
        long j3 = c02109b.A02;
        String[] strArr3 = A0C;
        if (strArr3[6].length() == strArr3[0].length()) {
            throw new RuntimeException();
        }
        String[] strArr4 = A0C;
        strArr4[4] = "Mkh";
        strArr4[1] = "LRN";
        if (j3 != Long.MIN_VALUE) {
            int r10 = this.A0A.A05(c02109b.A02);
            if (r10 == -1) {
                return A02(ew.A02, c02109b.A02, ew.A03);
            }
            int r11 = this.A0A.A02(r10);
            if (this.A0A.A0E(r10, r11)) {
                return A01(ew.A02, r10, r11, c02109b.A02, ew.A03);
            }
            return null;
        }
        int r2 = this.A0A.A00();
        if (r2 == 0) {
            return null;
        }
        int r12 = r2 - 1;
        if (this.A0A.A09(r12) == Long.MIN_VALUE) {
            C02309x c02309x = this.A0A;
            if (A0C[3].charAt(17) == 'q') {
                String[] strArr5 = A0C;
                strArr5[6] = "v4RqMCCMyohjhj";
                strArr5[0] = "VaJ";
                if (!c02309x.A0D(r12)) {
                    int r13 = this.A0A.A02(r12);
                    if (!this.A0A.A0E(r12, r13)) {
                        String[] strArr6 = A0C;
                        if (strArr6[6].length() == strArr6[0].length()) {
                            return null;
                        }
                        A0C[2] = "nHRVyYi6CwR1mKhXGjDN4SEBRB6Sc1lP";
                        return null;
                    }
                    long jA07 = this.A0A.A07();
                    int r14 = ew.A02;
                    String[] strArr7 = A0C;
                    if (strArr7[5].length() != strArr7[7].length()) {
                        throw new RuntimeException();
                    }
                    A0C[2] = "rKR9SUNE0wWlvttO7fw3rD4zdQIUaCm2";
                    return A01(r14, r12, r13, jA07, ew.A03);
                }
            }
        }
        if (A0C[2].charAt(9) != 'w') {
            return null;
        }
        String[] strArr8 = A0C;
        strArr8[6] = "OaXxy4ZAPPYV9k";
        strArr8[0] = "tU4";
        return null;
        throw new RuntimeException();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 20 out of bounds for length 19
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private C02109b A04(C02109b c02109b, EW ew) {
        long jA07;
        long j = c02109b.A03;
        long j2 = c02109b.A02;
        boolean zA0A = A0A(ew, j2);
        boolean zA0B = A0B(ew, zA0A);
        this.A07.A09(ew.A02, this.A0A);
        if (ew.A01()) {
            jA07 = this.A0A.A0A(ew.A00, ew.A01);
        } else {
            jA07 = j2 == Long.MIN_VALUE ? this.A0A.A07() : j2;
        }
        return new C02109b(ew, j, j2, c02109b.A00, jA07, zA0A, zA0B);
    }

    private long A00(int r7) {
        int oldFrontPeriodIndex;
        Object obj = this.A07.A0A(r7, this.A0A, true).A03;
        int holderWindowIndex = this.A0A.A00;
        Object obj2 = this.A08;
        if (obj2 != null && (oldFrontPeriodIndex = this.A07.A04(obj2)) != -1 && this.A07.A09(oldFrontPeriodIndex, this.A0A).A00 == holderWindowIndex) {
            return this.A03;
        }
        for (C02099a c02099aA0E = A0E(); c02099aA0E != null; c02099aA0E = c02099aA0E.A01) {
            Object periodUid = c02099aA0E.A09;
            if (periodUid.equals(obj)) {
                return c02099aA0E.A02.A04.A03;
            }
        }
        for (C02099a c02099aA0E2 = A0E(); c02099aA0E2 != null; c02099aA0E2 = c02099aA0E2.A01) {
            AbstractC02329z abstractC02329z = this.A07;
            Object periodUid2 = c02099aA0E2.A09;
            int r2 = abstractC02329z.A04(periodUid2);
            if (r2 != -1 && this.A07.A09(r2, this.A0A).A00 == holderWindowIndex) {
                return c02099aA0E2.A02.A04.A03;
            }
        }
        long j = this.A02;
        this.A02 = 1 + j;
        return j;
    }

    private C02109b A01(int r18, int r19, int r20, long j, long j2) {
        long jA06;
        EW ew = new EW(r18, r19, r20, j2);
        boolean zA0A = A0A(ew, Long.MIN_VALUE);
        boolean zA0B = A0B(ew, zA0A);
        long jA0A = this.A07.A09(ew.A02, this.A0A).A0A(ew.A00, ew.A01);
        if (r20 == this.A0A.A02(r19)) {
            jA06 = this.A0A.A06();
        } else {
            jA06 = 0;
        }
        return new C02109b(ew, jA06, Long.MIN_VALUE, j, jA0A, zA0A, zA0B);
    }

    private C02109b A05(C02139e c02139e) {
        return A06(c02139e.A04, c02139e.A01, c02139e.A02);
    }

    private C02109b A06(EW ew, long j, long j2) {
        this.A07.A09(ew.A02, this.A0A);
        if (ew.A01()) {
            if (!this.A0A.A0E(ew.A00, ew.A01)) {
                return null;
            }
            return A01(ew.A02, ew.A00, ew.A01, j, ew.A03);
        }
        return A02(ew.A02, j2, ew.A03);
    }

    private EW A07(int r8, long j, long j2) {
        this.A07.A09(r8, this.A0A);
        int r3 = this.A0A.A05(j);
        if (r3 == -1) {
            return new EW(r8, j2);
        }
        return new EW(r8, r3, this.A0A.A02(r3), j2);
    }

    private boolean A08() {
        C02099a c02099aA0E = A0E();
        if (c02099aA0E == null) {
            return true;
        }
        while (true) {
            int r5 = this.A07.A03(c02099aA0E.A02.A04.A02, this.A0A, this.A0B, this.A01, this.A09);
            while (lastValidPeriodHolder != null && !c02099aA0E.A02.A06) {
                c02099aA0E = c02099aA0E.A01;
            }
            if (r5 == -1) {
                break;
            }
            C02099a lastValidPeriodHolder = c02099aA0E.A01;
            if (lastValidPeriodHolder == null) {
                break;
            }
            C02099a lastValidPeriodHolder2 = c02099aA0E.A01;
            int r4 = lastValidPeriodHolder2.A02.A04.A02;
            if (A0C[3].charAt(17) != 'q') {
                throw new RuntimeException();
            }
            String[] strArr = A0C;
            strArr[4] = "04e";
            strArr[1] = "fTm";
            if (r4 != r5) {
                break;
            }
            c02099aA0E = c02099aA0E.A01;
        }
        boolean readingPeriodRemoved = A0S(c02099aA0E);
        c02099aA0E.A02 = A04(c02099aA0E.A02, c02099aA0E.A02.A04);
        return (readingPeriodRemoved && A0P()) ? false : true;
    }

    private boolean A09(C02099a c02099a, C02109b c02109b) {
        C02109b c02109b2 = c02099a.A02;
        return c02109b2.A03 == c02109b.A03 && c02109b2.A02 == c02109b.A02 && c02109b2.A04.equals(c02109b.A04);
    }

    private boolean A0A(EW ew, long j) {
        int adGroupCount = this.A07.A09(ew.A02, this.A0A).A00();
        if (adGroupCount == 0) {
            return true;
        }
        int r3 = adGroupCount - 1;
        boolean zA01 = ew.A01();
        if (this.A0A.A09(r3) != Long.MIN_VALUE) {
            return !zA01 && j == Long.MIN_VALUE;
        }
        int postrollAdCount = this.A0A.A01(r3);
        if (A0C[3].charAt(17) != 'q') {
            throw new RuntimeException();
        }
        String[] strArr = A0C;
        strArr[4] = "dZB";
        strArr[1] = "bbK";
        if (postrollAdCount == -1) {
            return false;
        }
        if (((zA01 && ew.A00 == r3 && ew.A01 == postrollAdCount + (-1)) ? 1 : 0) == 0) {
            return !zA01 && this.A0A.A02(r3) == postrollAdCount;
        }
        return true;
    }

    private boolean A0B(EW ew, boolean z) {
        return !this.A07.A0B(this.A07.A09(ew.A02, this.A0A).A00, this.A0B).A08 && this.A07.A0F(ew.A02, this.A0A, this.A0B, this.A01, this.A09) && z;
    }

    public final C02099a A0C() {
        C02099a c02099a = this.A05;
        if (c02099a != null) {
            if (c02099a == this.A06) {
                this.A06 = c02099a.A01;
            }
            this.A05.A0D();
            int r0 = this.A00 - 1;
            this.A00 = r0;
            if (r0 == 0) {
                this.A04 = null;
                this.A08 = this.A05.A09;
                this.A03 = this.A05.A02.A04.A03;
            }
            C02099a c02099a2 = this.A05.A01;
            if (A0C[3].charAt(17) != 'q') {
                throw new RuntimeException();
            }
            String[] strArr = A0C;
            strArr[5] = "umGBE5C5CuHWhY73AVgogVf";
            strArr[7] = "vM8t2ZsrAby17UFg4572Zd2";
            this.A05 = c02099a2;
        } else {
            C02099a c02099a3 = this.A04;
            this.A05 = c02099a3;
            this.A06 = c02099a3;
        }
        return this.A05;
    }

    public final C02099a A0D() {
        C02099a c02099a = this.A06;
        HI.A04((c02099a == null || c02099a.A01 == null) ? false : true);
        C02099a c02099a2 = this.A06.A01;
        this.A06 = c02099a2;
        return c02099a2;
    }

    public final C02099a A0E() {
        return A0P() ? this.A05 : this.A04;
    }

    public final C02099a A0F() {
        return this.A04;
    }

    public final C02099a A0G() {
        return this.A05;
    }

    public final C02099a A0H() {
        return this.A06;
    }

    public final C02109b A0I(long j, C02139e c02139e) {
        C02099a c02099a = this.A04;
        if (c02099a == null) {
            return A05(c02139e);
        }
        return A03(c02099a, j);
    }

    public final C02109b A0J(C02109b c02109b, int r3) {
        return A04(c02109b, c02109b.A04.A00(r3));
    }

    public final InterfaceC0739Vg A0K(InterfaceC02269s[] interfaceC02269sArr, GR gr, GU gu, EY ey, Object obj, C02109b c02109b) {
        long jA07;
        C02099a c02099a = this.A04;
        if (c02099a != null) {
            jA07 = c02099a.A07() + this.A04.A02.A01;
            String[] strArr = A0C;
            if (strArr[6].length() == strArr[0].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0C;
            strArr2[5] = "XFCrwzIN7SxWEMf0fznSlHt";
            strArr2[7] = "zDOSpelqL3O1zvPqWZMR4dG";
        } else {
            jA07 = c02109b.A03;
        }
        C02099a c02099a2 = new C02099a(interfaceC02269sArr, jA07, gr, gu, ey, obj, c02109b);
        if (this.A04 != null) {
            HI.A04(A0P());
            this.A04.A01 = c02099a2;
        }
        this.A08 = null;
        this.A04 = c02099a2;
        this.A00++;
        return c02099a2.A08;
    }

    public final EW A0L(int r7, long j) {
        return A07(r7, j, A00(r7));
    }

    public final void A0M(long j) {
        C02099a c02099a = this.A04;
        if (c02099a != null) {
            c02099a.A0G(j);
        }
    }

    public final void A0N(AbstractC02329z abstractC02329z) {
        this.A07 = abstractC02329z;
    }

    public final void A0O(boolean z) {
        C02099a c02099aA0E = A0E();
        if (c02099aA0E != null) {
            this.A08 = z ? c02099aA0E.A09 : null;
            this.A03 = c02099aA0E.A02.A04.A03;
            c02099aA0E.A0D();
            A0S(c02099aA0E);
        } else if (!z) {
            this.A08 = null;
        }
        this.A05 = null;
        this.A04 = null;
        this.A06 = null;
        this.A00 = 0;
    }

    public final boolean A0P() {
        return this.A05 != null;
    }

    public final boolean A0Q() {
        C02099a c02099a = this.A04;
        return c02099a == null || (!c02099a.A02.A05 && this.A04.A0H() && this.A04.A02.A01 != -9223372036854775807L && this.A00 < 100);
    }

    public final boolean A0R(int r2) {
        this.A01 = r2;
        return A08();
    }

    public final boolean A0S(C02099a c02099a) {
        HI.A04(c02099a != null);
        boolean z = false;
        String[] strArr = A0C;
        if (strArr[4].length() != strArr[1].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0C;
        strArr2[4] = "VEc";
        strArr2[1] = "0t0";
        this.A04 = c02099a;
        while (c02099a.A01 != null) {
            c02099a = c02099a.A01;
            if (c02099a == this.A06) {
                this.A06 = this.A05;
                z = true;
            }
            c02099a.A0D();
            this.A00--;
        }
        this.A04.A01 = null;
        return z;
    }

    public final boolean A0T(InterfaceC0739Vg interfaceC0739Vg) {
        C02099a c02099a = this.A04;
        return c02099a != null && c02099a.A08 == interfaceC0739Vg;
    }

    public final boolean A0U(EW ew, long j) {
        int r6 = ew.A02;
        C02099a c02099a = null;
        for (C02099a previousPeriodHolder = A0E(); previousPeriodHolder != null; previousPeriodHolder = previousPeriodHolder.A01) {
            if (c02099a == null) {
                C02109b periodInfo = previousPeriodHolder.A02;
                if (A0C[3].charAt(17) != 'q') {
                    throw new RuntimeException();
                }
                String[] strArr = A0C;
                strArr[6] = "pn8srZEQfSJzxw";
                strArr[0] = "zNd";
                previousPeriodHolder.A02 = A0J(periodInfo, r6);
            } else {
                if (r6 == -1 || !previousPeriodHolder.A09.equals(this.A07.A0A(r6, this.A0A, true).A03)) {
                    return true ^ A0S(c02099a);
                }
                C02109b c02109bA03 = A03(c02099a, j);
                if (c02109bA03 == null) {
                    return true ^ A0S(c02099a);
                }
                previousPeriodHolder.A02 = A0J(previousPeriodHolder.A02, r6);
                if (!A09(previousPeriodHolder, c02109bA03)) {
                    boolean zA0S = A0S(c02099a);
                    String[] strArr2 = A0C;
                    String str = strArr2[4];
                    String str2 = strArr2[1];
                    int length = str.length();
                    int periodIndex = str2.length();
                    if (length != periodIndex) {
                        return true ^ zA0S;
                    }
                    String[] strArr3 = A0C;
                    strArr3[5] = "009NTdXku0rfOoGLKxDbxOM";
                    strArr3[7] = "1WlPwvG5U3NzzyaZC20RJwC";
                    return true ^ zA0S;
                }
            }
            if (previousPeriodHolder.A02.A06) {
                r6 = this.A07.A03(r6, this.A0A, this.A0B, this.A01, this.A09);
            }
            c02099a = previousPeriodHolder;
        }
        return true;
    }

    public final boolean A0V(boolean z) {
        this.A09 = z;
        return A08();
    }
}
