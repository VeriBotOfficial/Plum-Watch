package com.facebook.ads.redexgen.X;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ft, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0357Ft {
    public static byte[] A0B;
    public static String[] A0C = {"Hmn5H7dKMosREh7xDGtPQt", "MVFk1kMfS5SlcrGDFoR78llsa87kBULK", "h0eABJsxuPyKyti7S1", "4r", "Rhyi3ngCGHQeUf1AOTuidE5Gtet8RupN", "ehbUKYCtrZOQmz5rtd9aLf3tehAVerO2", "Bs", "nZrAaS4dU3xOh9dXHIvavDKiiL"};
    public List<C0357Ft> A00;
    public final long A01;
    public final long A02;
    public final C0363Fz A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final boolean A07;
    public final HashMap<String, Integer> A08;
    public final HashMap<String, Integer> A09;
    public final String[] A0A;

    public static String A06(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0B, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 49);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A0B = new byte[]{52, 36, 48, 56, 41, 60, 57, 60, 41, 60, 93};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 10
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A08(long j, Map<String, C0363Fz> map, Map<String, SpannableStringBuilder> map2) {
        if (A0C(j)) {
            for (Map.Entry<String, Integer> entry : this.A08.entrySet()) {
                String key = entry.getKey();
                int r2 = this.A09.containsKey(key) ? this.A09.get(key).intValue() : 0;
                int r1 = entry.getValue().intValue();
                if (r2 != r1) {
                    A0A(map, map2.get(key), r2, r1);
                }
            }
            for (int r3 = 0; r3 < A00(); r3++) {
                A03(r3).A08(j, map, map2);
            }
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 26 out of bounds for length 23
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final List<FV> A0D(long j, Map<String, C0363Fz> map, Map<String, C0358Fu> map2) {
        TreeMap treeMap = new TreeMap();
        A09(j, false, this.A04, treeMap);
        A08(j, map, treeMap);
        ArrayList arrayList = new ArrayList();
        Iterator it = treeMap.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            if (A0C[5].charAt(20) != 'L') {
                throw new RuntimeException();
            }
            A0C[0] = "Y7XV0FXPovcWGO3cFNRk8a";
            if (!zHasNext) {
                return arrayList;
            }
            Map.Entry entry = (Map.Entry) it.next();
            C0358Fu c0358Fu = map2.get(entry.getKey());
            arrayList.add(new FV(A01((SpannableStringBuilder) entry.getValue()), (Layout.Alignment) null, c0358Fu.A00, c0358Fu.A05, c0358Fu.A04, c0358Fu.A01, Integer.MIN_VALUE, c0358Fu.A03, c0358Fu.A06, c0358Fu.A02));
        }
    }

    static {
        A07();
    }

    public C0357Ft(String str, String str2, long j, long j2, C0363Fz c0363Fz, String[] strArr, String str3) {
        this.A05 = str;
        this.A06 = str2;
        this.A03 = c0363Fz;
        this.A0A = strArr;
        this.A07 = str2 != null;
        this.A02 = j;
        this.A01 = j2;
        this.A04 = (String) HI.A01(str3);
        this.A09 = new HashMap<>();
        this.A08 = new HashMap<>();
    }

    private final int A00() {
        List<C0357Ft> list = this.A00;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    private SpannableStringBuilder A01(SpannableStringBuilder spannableStringBuilder) {
        int j = spannableStringBuilder.length();
        for (int spacesToDelete = 0; spacesToDelete < j; spacesToDelete++) {
            int builderLength = spannableStringBuilder.charAt(spacesToDelete);
            if (builderLength == 32) {
                int i = spacesToDelete + 1;
                while (i < builderLength) {
                    int builderLength2 = spannableStringBuilder.charAt(i);
                    if (builderLength2 != 32) {
                        break;
                    }
                    i++;
                }
                int builderLength3 = spacesToDelete + 1;
                int i2 = i - builderLength3;
                if (i2 > 0) {
                    int builderLength4 = spacesToDelete + i2;
                    spannableStringBuilder.delete(spacesToDelete, builderLength4);
                    j -= i2;
                }
            }
        }
        if (j > 0) {
            int builderLength5 = spannableStringBuilder.charAt(0);
            if (builderLength5 == 32) {
                spannableStringBuilder.delete(0, 1);
                j--;
            }
        }
        for (int r2 = 0; r2 < builderLength; r2++) {
            int builderLength6 = spannableStringBuilder.charAt(r2);
            if (builderLength6 == 10) {
                int builderLength7 = r2 + 1;
                if (spannableStringBuilder.charAt(builderLength7) == 32) {
                    int i3 = r2 + 1;
                    int builderLength8 = r2 + 2;
                    spannableStringBuilder.delete(i3, builderLength8);
                    j--;
                }
            }
        }
        if (j > 0) {
            int builderLength9 = j - 1;
            if (spannableStringBuilder.charAt(builderLength9) == 32) {
                int builderLength10 = j - 1;
                spannableStringBuilder.delete(builderLength10, j);
                j--;
            }
        }
        for (int r5 = 0; r5 < builderLength; r5++) {
            int builderLength11 = spannableStringBuilder.charAt(r5);
            if (builderLength11 == 32) {
                int r7 = r5 + 1;
                String[] strArr = A0C;
                String str = strArr[3];
                String str2 = strArr[6];
                int i4 = str.length();
                int builderLength12 = str2.length();
                if (i4 != builderLength12) {
                    throw new RuntimeException();
                }
                A0C[2] = "m4xyST6fTPwcFIAJdQ5";
                int builderLength13 = spannableStringBuilder.charAt(r7);
                if (builderLength13 == 10) {
                    int builderLength14 = r5 + 1;
                    spannableStringBuilder.delete(r5, builderLength14);
                    j--;
                }
            }
        }
        if (j > 0) {
            int builderLength15 = j - 1;
            if (spannableStringBuilder.charAt(builderLength15) == 10) {
                int builderLength16 = j - 1;
                spannableStringBuilder.delete(builderLength16, j);
            }
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder A02(String str, Map<String, SpannableStringBuilder> regionOutputs) {
        if (!regionOutputs.containsKey(str)) {
            regionOutputs.put(str, new SpannableStringBuilder());
        }
        return regionOutputs.get(str);
    }

    private final C0357Ft A03(int r2) {
        List<C0357Ft> list = this.A00;
        if (list != null) {
            return list.get(r2);
        }
        throw new IndexOutOfBoundsException();
    }

    public static C0357Ft A04(String str) {
        return new C0357Ft(null, C0359Fv.A02(str), -9223372036854775807L, -9223372036854775807L, null, null, A06(0, 0, 53));
    }

    public static C0357Ft A05(String str, long j, long j2, C0363Fz c0363Fz, String[] strArr, String str2) {
        return new C0357Ft(str, null, j, j2, c0363Fz, strArr, str2);
    }

    private void A09(long j, boolean z, String str, Map<String, SpannableStringBuilder> regionOutputs) {
        String str2 = str;
        this.A09.clear();
        this.A08.clear();
        if (A06(2, 8, 108).equals(this.A05)) {
            return;
        }
        if (!A06(0, 0, 53).equals(this.A04)) {
            str2 = this.A04;
        }
        if (this.A07 && z) {
            SpannableStringBuilder spannableStringBuilderA02 = A02(str2, regionOutputs);
            String resolvedRegionId = this.A06;
            spannableStringBuilderA02.append((CharSequence) resolvedRegionId);
            return;
        }
        String strA06 = A06(0, 2, 103);
        String resolvedRegionId2 = this.A05;
        if (strA06.equals(resolvedRegionId2) && z) {
            A02(str2, regionOutputs).append('\n');
            return;
        }
        if (!A0C(j)) {
            return;
        }
        for (Map.Entry<String, SpannableStringBuilder> entry : regionOutputs.entrySet()) {
            this.A09.put(entry.getKey(), Integer.valueOf(entry.getValue().length()));
        }
        String strA07 = A06(10, 1, 28);
        String resolvedRegionId3 = this.A05;
        boolean zEquals = strA07.equals(resolvedRegionId3);
        for (int r1 = 0; r1 < A00(); r1++) {
            A03(r1).A09(j, z || zEquals, str2, regionOutputs);
        }
        if (zEquals) {
            C0359Fv.A04(A02(str2, regionOutputs));
        }
        for (Map.Entry<String, SpannableStringBuilder> entry2 : regionOutputs.entrySet()) {
            this.A08.put(entry2.getKey(), Integer.valueOf(entry2.getValue().length()));
        }
    }

    private void A0A(Map<String, C0363Fz> map, SpannableStringBuilder spannableStringBuilder, int r5, int r6) {
        C0363Fz resolvedStyle = C0359Fv.A00(this.A03, this.A0A, map);
        if (resolvedStyle != null) {
            C0359Fv.A05(spannableStringBuilder, r5, r6, resolvedStyle);
        }
    }

    private void A0B(TreeSet<Long> out, boolean z) {
        boolean zEquals = A06(10, 1, 28).equals(this.A05);
        if (z || zEquals) {
            long j = this.A02;
            if (j != -9223372036854775807L) {
                out.add(Long.valueOf(j));
            }
            long j2 = this.A01;
            if (j2 != -9223372036854775807L) {
                out.add(Long.valueOf(j2));
            }
        }
        if (this.A00 == null) {
            return;
        }
        int r3 = 0;
        while (true) {
            List<C0357Ft> list = this.A00;
            int i = A0C[7].length();
            if (i != 26) {
                throw new RuntimeException();
            }
            A0C[5] = "6yeVGp3kLPk4WI3MPF9gLyaIhJRFIlFb";
            if (r3 < list.size()) {
                C0357Ft c0357Ft = this.A00.get(r3);
                boolean isPNode = z || zEquals;
                c0357Ft.A0B(out, isPNode);
                r3++;
            } else {
                return;
            }
        }
    }

    private final boolean A0C(long j) {
        long j2 = this.A02;
        return (j2 == -9223372036854775807L && this.A01 == -9223372036854775807L) || (j2 <= j && this.A01 == -9223372036854775807L) || ((j2 == -9223372036854775807L && j < this.A01) || (j2 <= j && j < this.A01));
    }

    public final void A0E(C0357Ft c0357Ft) {
        if (this.A00 == null) {
            this.A00 = new ArrayList();
        }
        this.A00.add(c0357Ft);
    }

    public final long[] A0F() {
        TreeSet<Long> treeSet = new TreeSet<>();
        A0B(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        int r4 = 0;
        Iterator<Long> it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[r4] = it.next().longValue();
            r4++;
        }
        return jArr;
    }
}
