package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2g, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C00552g<E> implements Cloneable {
    public static byte[] A04;
    public static final Object A05;
    public int A00;
    public boolean A01;
    public long[] A02;
    public Object[] A03;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 6 out of bounds for length 6
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private final E A02(long j, E e) {
        E e2;
        int r1 = C00542f.A03(this.A02, this.A00, j);
        return (r1 < 0 || (e2 = (E) this.A03[r1]) == A05) ? e : e2;
    }

    public static String A03(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 54);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A04 = new byte[]{19, 79, 83, 82, 72, 27, 118, 90, 75, 18, 91, 87, 51, 53};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 10
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final void A0B(long j, E e) {
        int r1 = C00542f.A03(this.A02, this.A00, j);
        if (r1 >= 0) {
            this.A03[r1] = e;
            return;
        }
        int r3 = r1 ^ (-1);
        int r4 = this.A00;
        if (r3 < r4) {
            Object[] objArr = this.A03;
            if (objArr[r3] == A05) {
                this.A02[r3] = j;
                objArr[r3] = e;
                return;
            }
        }
        if (this.A01 && r4 >= this.A02.length) {
            A04();
            r3 = C00542f.A03(this.A02, this.A00, j) ^ (-1);
        }
        int r2 = this.A00;
        if (r2 >= this.A02.length) {
            int r0 = C00542f.A00(r2 + 1);
            long[] jArr = new long[r0];
            Object[] objArr2 = new Object[r0];
            long[] jArr2 = this.A02;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.A03;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.A02 = jArr;
            this.A03 = objArr2;
        }
        int r5 = this.A00;
        if (r5 - r3 != 0) {
            long[] jArr3 = this.A02;
            System.arraycopy(jArr3, r3, jArr3, r3 + 1, r5 - r3);
            Object[] objArr4 = this.A03;
            System.arraycopy(objArr4, r3, objArr4, r3 + 1, this.A00 - r3);
        }
        this.A02[r3] = j;
        this.A03[r3] = e;
        this.A00++;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 6 out of bounds for length 6
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final String toString() {
        if (A06() <= 0) {
            return A03(12, 2, 126);
        }
        StringBuilder sb = new StringBuilder(this.A00 * 28);
        sb.append('{');
        for (int r4 = 0; r4 < this.A00; r4++) {
            if (r4 > 0) {
                sb.append(A03(10, 2, 65));
            }
            sb.append(A00(r4));
            sb.append('=');
            E eA07 = A07(r4);
            if (eA07 != this) {
                sb.append(eA07);
            } else {
                sb.append(A03(0, 10, 13));
            }
        }
        sb.append('}');
        return sb.toString();
    }

    static {
        A05();
        A05 = new Object();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2g != com.facebook.ads.internal.androidx.support.v4.util.LongSparseArray<E> */
    public C00552g() {
        this(10);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2g != com.facebook.ads.internal.androidx.support.v4.util.LongSparseArray<E> */
    public C00552g(int r4) {
        this.A01 = false;
        if (r4 == 0) {
            this.A02 = C00542f.A01;
            this.A03 = C00542f.A02;
        } else {
            int r1 = C00542f.A00(r4);
            this.A02 = new long[r1];
            this.A03 = new Object[r1];
        }
        this.A00 = 0;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2g != com.facebook.ads.internal.androidx.support.v4.util.LongSparseArray<E> */
    private final long A00(int r3) {
        if (this.A01) {
            A04();
        }
        return this.A02[r3];
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2g != com.facebook.ads.internal.androidx.support.v4.util.LongSparseArray<E> */
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final C00552g<E> clone() {
        C00552g<E> c00552g = null;
        try {
            c00552g = (C00552g) super.clone();
            c00552g.A02 = (long[]) this.A02.clone();
            c00552g.A03 = (Object[]) this.A03.clone();
            return c00552g;
        } catch (CloneNotSupportedException unused) {
            return c00552g;
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2g != com.facebook.ads.internal.androidx.support.v4.util.LongSparseArray<E> */
    private void A04() {
        int r7 = this.A00;
        int r6 = 0;
        long[] jArr = this.A02;
        Object[] objArr = this.A03;
        for (int r3 = 0; r3 < r7; r3++) {
            Object obj = objArr[r3];
            if (obj != A05) {
                if (r3 != r6) {
                    jArr[r6] = jArr[r3];
                    objArr[r6] = obj;
                    objArr[r3] = null;
                }
                r6++;
            }
        }
        this.A01 = false;
        this.A00 = r6;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2g != com.facebook.ads.internal.androidx.support.v4.util.LongSparseArray<E> */
    public final int A06() {
        if (this.A01) {
            A04();
        }
        return this.A00;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2g != com.facebook.ads.internal.androidx.support.v4.util.LongSparseArray<E> */
    public final E A07(int r2) {
        if (this.A01) {
            A04();
        }
        return (E) this.A03[r2];
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2g != com.facebook.ads.internal.androidx.support.v4.util.LongSparseArray<E> */
    public final E A08(long j) {
        return A02(j, null);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2g != com.facebook.ads.internal.androidx.support.v4.util.LongSparseArray<E> */
    public final void A09() {
        int r3 = this.A00;
        Object[] objArr = this.A03;
        for (int r1 = 0; r1 < r3; r1++) {
            objArr[r1] = null;
        }
        this.A00 = 0;
        this.A01 = false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2g != com.facebook.ads.internal.androidx.support.v4.util.LongSparseArray<E> */
    public final void A0A(int r4) {
        Object[] objArr = this.A03;
        Object obj = objArr[r4];
        Object obj2 = A05;
        if (obj != obj2) {
            objArr[r4] = obj2;
            this.A01 = true;
        }
    }
}
