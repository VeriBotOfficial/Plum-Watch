package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2p, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C00632p<K, V> {
    public static int A03;
    public static int A04;
    public static Object[] A05;
    public static Object[] A06;
    public static byte[] A07;
    public static String[] A08 = {"BrVHgBkmBksyBnnjIq0pHnqXAu9AUg3j", "iIth6RrlZFIJsCIcgsKekGbs32ChyRjv", "Uwdt1z4SmD1Mf7UvGeSYdNXOfhFYTYnY", "QITUqyWPG2VnlGrB2a6hYhF3R3KaavLD", "arDW8RiIBmWFNCZvgTvY8WvuJ76u3VTs", "pOGA2rk9V0ZEl", "438Cia9wbNYnLnXWpHR8BTCUnyjltaF2", "slnYcYZFDBEgJMtczrpzy3D6NQdPiCOq"};
    public int[] A01 = C00542f.A00;
    public Object[] A02 = C00542f.A02;
    public int A00 = 0;

    public static String A03(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 105);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        if (A08[5].length() == 11) {
            throw new RuntimeException();
        }
        String[] strArr = A08;
        strArr[0] = "Xtbm9MFCOkvOfDux5Me3XhO5K6Bs7EUd";
        strArr[1] = "PZcI0QBOeZ0LYFf6gJzuFWLZdUoY6utj";
        A07 = new byte[]{-69, 7, -5, -4, 6, -77, -32, -12, 3, -68, -62, -74, 3, 5};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 11 out of bounds for length 11
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final V A0A(int r10) {
        int r4;
        Object[] objArr = this.A02;
        V v = (V) objArr[(r10 << 1) + 1];
        int r5 = this.A00;
        if (r5 <= 1) {
            A06(this.A01, objArr, r5);
            this.A01 = C00542f.A00;
            this.A02 = C00542f.A02;
            r4 = 0;
        } else {
            r4 = r5 - 1;
            int[] r3 = this.A01;
            if (r3.length <= 8 || this.A00 >= r3.length / 3) {
                if (r10 < r4) {
                    System.arraycopy(r3, r10 + 1, r3, r10, r4 - r10);
                    Object[] objArr2 = this.A02;
                    System.arraycopy(objArr2, (r10 + 1) << 1, objArr2, r10 << 1, (r4 - r10) << 1);
                }
                Object[] objArr3 = this.A02;
                objArr3[r4 << 1] = null;
                objArr3[(r4 << 1) + 1] = null;
            } else {
                int r2 = r5 > 8 ? r5 + (r5 >> 1) : 8;
                int[] r6 = this.A01;
                Object[] objArr4 = this.A02;
                A05(r2);
                if (r5 != this.A00) {
                    throw new ConcurrentModificationException();
                }
                if (r10 > 0) {
                    System.arraycopy(r6, 0, this.A01, 0, r10);
                    System.arraycopy(objArr4, 0, this.A02, 0, r10 << 1);
                }
                if (r10 < r4) {
                    System.arraycopy(r6, r10 + 1, this.A01, r10, r4 - r10);
                    System.arraycopy(objArr4, (r10 + 1) << 1, this.A02, r10 << 1, (r4 - r10) << 1);
                }
            }
        }
        int r7 = this.A00;
        String[] strArr = A08;
        if (strArr[0].charAt(11) == strArr[1].charAt(11)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A08;
        strArr2[0] = "xFHRCOjHDqSI1UlNRZSx5FadcPcGQITj";
        strArr2[1] = "4ZMke5GLOi53P3lo3UgzHK3l5Qzb3367";
        if (r5 != r7) {
            throw new ConcurrentModificationException();
        }
        this.A00 = r4;
        return v;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 8 out of bounds for length 8
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C00632p) {
            C00632p c00632p = (C00632p) obj;
            if (size() != c00632p.size()) {
                return false;
            }
            for (int r3 = 0; r3 < this.A00; r3++) {
                try {
                    K kA09 = A09(r3);
                    V vA0B = A0B(r3);
                    Object obj2 = c00632p.get(kA09);
                    if (vA0B == null) {
                        if (obj2 == null && c00632p.containsKey(kA09)) {
                        }
                        return false;
                    }
                    if (!vA0B.equals(obj2)) {
                        return false;
                    }
                } catch (ClassCastException unused) {
                    return false;
                } catch (NullPointerException unused2) {
                    return false;
                }
            }
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (size() != map.size()) {
            return false;
        }
        for (int r4 = 0; r4 < this.A00; r4++) {
            try {
                K kA010 = A09(r4);
                V vA0B2 = A0B(r4);
                Object obj3 = map.get(kA010);
                if (vA0B2 == null) {
                    if (obj3 == null && map.containsKey(kA010)) {
                    }
                    return false;
                }
                if (!vA0B2.equals(obj3)) {
                    return false;
                }
            } catch (ClassCastException unused3) {
                return false;
            } catch (NullPointerException unused4) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 9
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final int hashCode() {
        int[] r7 = this.A01;
        Object[] objArr = this.A02;
        int r5 = 0;
        int r4 = 0;
        int r3 = 1;
        int r2 = this.A00;
        while (r4 < r2) {
            Object obj = objArr[r3];
            r5 += r7[r4] ^ (obj == null ? 0 : obj.hashCode());
            r4++;
            r3 += 2;
        }
        return r5;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 11 out of bounds for length 11
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final V put(K k, V v) {
        int r5;
        int r0;
        int r6 = this.A00;
        if (k == null) {
            r5 = 0;
            r0 = A00();
        } else {
            r5 = k.hashCode();
            r0 = A01(k, r5);
        }
        if (r0 >= 0) {
            int r2 = (r0 << 1) + 1;
            Object[] objArr = this.A02;
            V v2 = (V) objArr[r2];
            objArr[r2] = v;
            return v2;
        }
        int r4 = r0 ^ (-1);
        if (r6 >= this.A01.length) {
            int r1 = 8;
            if (r6 >= 8) {
                r1 = (r6 >> 1) + r6;
            } else if (r6 < 4) {
                r1 = 4;
            }
            int[] r7 = this.A01;
            Object[] objArr2 = this.A02;
            A05(r1);
            if (r6 != this.A00) {
                throw new ConcurrentModificationException();
            }
            int[] r3 = this.A01;
            if (r3.length > 0) {
                System.arraycopy(r7, 0, r3, 0, r7.length);
                System.arraycopy(objArr2, 0, this.A02, 0, objArr2.length);
            }
            A06(r7, objArr2, r6);
        }
        if (r4 < r6) {
            int[] r8 = this.A01;
            System.arraycopy(r8, r4, r8, r4 + 1, r6 - r4);
            Object[] objArr3 = this.A02;
            System.arraycopy(objArr3, r4 << 1, objArr3, (r4 + 1) << 1, (this.A00 - r4) << 1);
        }
        int r9 = this.A00;
        if (r6 == r9) {
            int[] r10 = this.A01;
            if (r4 < r10.length) {
                r10[r4] = r5;
                Object[] objArr4 = this.A02;
                objArr4[r4 << 1] = k;
                objArr4[(r4 << 1) + 1] = v;
                this.A00 = r9 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    static {
        A04();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2p != com.facebook.ads.internal.androidx.support.v4.util.SimpleArrayMap<K, V> */
    private final int A00() {
        int r4 = this.A00;
        if (r4 == 0) {
            return -1;
        }
        int r6 = A02(this.A01, r4, 0);
        if (r6 < 0) {
            return r6;
        }
        int N = r6 << 1;
        if (this.A02[N] == null) {
            return r6;
        }
        int i = r6 + 1;
        while (i < r4) {
            int N2 = this.A01[i];
            if (N2 != 0) {
                break;
            }
            Object[] objArr = this.A02;
            String[] strArr = A08;
            String str = strArr[2];
            String str2 = strArr[4];
            int index = str.charAt(15);
            int N3 = str2.charAt(15);
            if (index != N3) {
                throw new RuntimeException();
            }
            A08[5] = "5BliZlAS3QBBz9o";
            int N4 = i << 1;
            if (objArr[N4] == null) {
                return i;
            }
            i++;
        }
        for (int end = r6 - 1; end >= 0; end--) {
            int N5 = this.A01[end];
            if (N5 != 0) {
                break;
            }
            int N6 = end << 1;
            if (this.A02[N6] == null) {
                return end;
            }
        }
        int N7 = i ^ (-1);
        return N7;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2p != com.facebook.ads.internal.androidx.support.v4.util.SimpleArrayMap<K, V> */
    private final int A01(Object obj, int r7) {
        int r4 = this.A00;
        if (r4 == 0) {
            if (A08[7].charAt(6) != 'Z') {
                throw new RuntimeException();
            }
            A08[7] = "y399iLZYsEEz0hzdxnUhzykHYZJwaaUE";
            return -1;
        }
        int end = A02(this.A01, r4, r7);
        if (end < 0) {
            return end;
        }
        int N = end << 1;
        if (obj.equals(this.A02[N])) {
            return end;
        }
        int i = end + 1;
        while (i < r4) {
            int N2 = this.A01[i];
            if (N2 != r7) {
                break;
            }
            int N3 = i << 1;
            if (obj.equals(this.A02[N3])) {
                return i;
            }
            i++;
        }
        for (int end2 = end - 1; end2 >= 0; end2--) {
            int N4 = this.A01[end2];
            if (N4 != r7) {
                break;
            }
            int N5 = end2 << 1;
            if (obj.equals(this.A02[N5])) {
                return end2;
            }
        }
        int N6 = i ^ (-1);
        return N6;
    }

    public static int A02(int[] r0, int r1, int r2) {
        try {
            return C00542f.A02(r0, r1, r2);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2p != com.facebook.ads.internal.androidx.support.v4.util.SimpleArrayMap<K, V> */
    private void A05(int r7) {
        if (r7 == 8) {
            synchronized (ZV.class) {
                Object[] objArr = A06;
                if (objArr != null) {
                    this.A02 = objArr;
                    A06 = (Object[]) objArr[0];
                    this.A01 = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    A04--;
                    return;
                }
            }
        } else if (r7 == 4) {
            synchronized (ZV.class) {
                Object[] objArr2 = A05;
                if (objArr2 != null) {
                    this.A02 = objArr2;
                    A05 = (Object[]) objArr2[0];
                    this.A01 = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    A03--;
                    return;
                }
            }
        }
        this.A01 = new int[r7];
        this.A02 = new Object[r7 << 1];
    }

    public static void A06(int[] r7, Object[] objArr, int r9) {
        if (r7.length == 8) {
            synchronized (ZV.class) {
                if (A04 < 10) {
                    objArr[0] = A06;
                    objArr[1] = r7;
                    for (int r0 = (r9 << 1) - 1; r0 >= 2; r0--) {
                        objArr[r0] = null;
                    }
                    A06 = objArr;
                    A04++;
                }
            }
            return;
        }
        if (r7.length == 4) {
            synchronized (ZV.class) {
                if (A03 < 10) {
                    objArr[0] = A05;
                    objArr[1] = r7;
                    for (int r1 = (r9 << 1) - 1; r1 >= 2; r1--) {
                        objArr[r1] = null;
                    }
                    A05 = objArr;
                    A03++;
                }
            }
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2p != com.facebook.ads.internal.androidx.support.v4.util.SimpleArrayMap<K, V> */
    public final int A07(Object obj) {
        int r3 = this.A00 * 2;
        Object[] objArr = this.A02;
        if (obj == null) {
            for (int r1 = 1; r1 < r3; r1 += 2) {
                if (objArr[r1] == null) {
                    int N = r1 >> 1;
                    return N;
                }
            }
            return -1;
        }
        for (int r2 = 1; r2 < r3; r2 += 2) {
            if (obj.equals(objArr[r2])) {
                int N2 = r2 >> 1;
                return N2;
            }
        }
        return -1;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2p != com.facebook.ads.internal.androidx.support.v4.util.SimpleArrayMap<K, V> */
    public final int A08(Object obj) {
        return obj == null ? A00() : A01(obj, obj.hashCode());
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2p != com.facebook.ads.internal.androidx.support.v4.util.SimpleArrayMap<K, V> */
    public final K A09(int r3) {
        return (K) this.A02[r3 << 1];
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2p != com.facebook.ads.internal.androidx.support.v4.util.SimpleArrayMap<K, V> */
    public final V A0B(int r3) {
        return (V) this.A02[(r3 << 1) + 1];
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2p != com.facebook.ads.internal.androidx.support.v4.util.SimpleArrayMap<K, V> */
    public final V A0C(int r4, V v) {
        int r2 = (r4 << 1) + 1;
        Object[] objArr = this.A02;
        V v2 = (V) objArr[r2];
        objArr[r2] = v;
        return v2;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2p != com.facebook.ads.internal.androidx.support.v4.util.SimpleArrayMap<K, V> */
    public final void A0D(int r7) {
        int r5 = this.A00;
        int osize = this.A01.length;
        if (osize < r7) {
            int[] r4 = this.A01;
            Object[] objArr = this.A02;
            A05(r7);
            int osize2 = this.A00;
            if (osize2 > 0) {
                System.arraycopy(r4, 0, this.A01, 0, r5);
                int osize3 = r5 << 1;
                System.arraycopy(objArr, 0, this.A02, 0, osize3);
            }
            A06(r4, objArr, r5);
        }
        int osize4 = this.A00;
        if (osize4 == r5) {
        } else {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2p != com.facebook.ads.internal.androidx.support.v4.util.SimpleArrayMap<K, V> */
    public final void clear() {
        if (this.A00 > 0) {
            int[] r3 = this.A01;
            Object[] objArr = this.A02;
            int r1 = this.A00;
            int[] ohashes = C00542f.A00;
            this.A01 = ohashes;
            this.A02 = C00542f.A02;
            this.A00 = 0;
            A06(r3, objArr, r1);
        }
        if (this.A00 <= 0) {
        } else {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2p != com.facebook.ads.internal.androidx.support.v4.util.SimpleArrayMap<K, V> */
    public final boolean containsKey(Object obj) {
        return A08(obj) >= 0;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2p != com.facebook.ads.internal.androidx.support.v4.util.SimpleArrayMap<K, V> */
    public final boolean containsValue(Object obj) {
        return A07(obj) >= 0;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2p != com.facebook.ads.internal.androidx.support.v4.util.SimpleArrayMap<K, V> */
    public final V get(Object obj) {
        int r0 = A08(obj);
        if (r0 >= 0) {
            return (V) this.A02[(r0 << 1) + 1];
        }
        return null;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2p != com.facebook.ads.internal.androidx.support.v4.util.SimpleArrayMap<K, V> */
    public final boolean isEmpty() {
        return this.A00 <= 0;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2p != com.facebook.ads.internal.androidx.support.v4.util.SimpleArrayMap<K, V> */
    public final V remove(Object obj) {
        int index = A08(obj);
        if (index >= 0) {
            return A0A(index);
        }
        String[] strArr = A08;
        if (strArr[2].charAt(15) != strArr[4].charAt(15)) {
            throw new RuntimeException();
        }
        A08[5] = "POG7nMkVNzdGaGlGxNMu0E80q";
        return null;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2p != com.facebook.ads.internal.androidx.support.v4.util.SimpleArrayMap<K, V> */
    public final int size() {
        return this.A00;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2p != com.facebook.ads.internal.androidx.support.v4.util.SimpleArrayMap<K, V> */
    public final String toString() {
        if (isEmpty()) {
            return A03(12, 2, 31);
        }
        StringBuilder sb = new StringBuilder(this.A00 * 28);
        sb.append('{');
        for (int r5 = 0; r5 < this.A00; r5++) {
            if (r5 > 0) {
                sb.append(A03(10, 2, 45));
            }
            K kA09 = A09(r5);
            int i = A08[5].length();
            if (i == 11) {
                throw new RuntimeException();
            }
            String[] strArr = A08;
            strArr[6] = "5MoFeGsxqoTSR8Y6IShdOiE5VevAoRo0";
            strArr[3] = "kGPruxXsJMcA49LPD5OztVvQJS4oto1Y";
            String strA03 = A03(0, 10, 42);
            if (kA09 != this) {
                sb.append(kA09);
            } else {
                sb.append(strA03);
            }
            sb.append('=');
            V vA0B = A0B(r5);
            if (vA0B != this) {
                sb.append(vA0B);
            } else {
                sb.append(strA03);
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
