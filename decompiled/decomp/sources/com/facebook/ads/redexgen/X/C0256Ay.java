package com.facebook.ads.redexgen.X;

import android.graphics.Point;
import android.text.TextUtils;
import android.util.Pair;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroup;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import com.facebook.ads.internal.exoplayer2.thirdparty.trackselection.DefaultTrackSelector$Parameters;
import com.facebook.ads.internal.exoplayer2.thirdparty.trackselection.DefaultTrackSelector$SelectionOverride;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ay, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0256Ay extends VN {
    public static byte[] A02;
    public static String[] A03 = {"x6AsNgj7kZHrnoNYywGy3amTsD0l", "S34B6ywREx44pNmlWPMRcx17PIA7Fyf2", "1XorlyLpztZAXiZGzmiFCBwFfMWU", "T5Z409y2ECpb8uf8T6KWShvwgb", "8Qiq8HU85lCoFhvN1dBY3zigvCratExc", "EyxqnSMNDXwhS4zpORn6ov", "S8xh7faol6xkg145s9aDIWkyvYFJ4njt", "Q6jD8cwEOZ"};
    public static final int[] A04;
    public final GN A00;
    public final AtomicReference<DefaultTrackSelector$Parameters> A01;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 19 out of bounds for length 18
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static int A03(TrackGroup trackGroup, int[] r11, int r12, String str, int r14, int r15, int r16, List<Integer> list) {
        int r2 = 0;
        for (int r1 = 0; r1 < list.size(); r1++) {
            int r0 = list.get(r1).intValue();
            if (A0L(trackGroup.A01(r0), str, r11[r0], r12, r14, r15, r16)) {
                r2++;
            }
        }
        return r2;
    }

    public static String A0C(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 116);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0E() {
        A02 = new byte[]{96, 123, 113};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 18 out of bounds for length 18
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static void A0F(TrackGroup trackGroup, int[] r11, int r12, String str, int r14, int r15, int r16, List<Integer> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            int r0 = list.get(size).intValue();
            if (!A0L(trackGroup.A01(r0), str, r11[r0], r12, r14, r15, r16)) {
                list.remove(size);
            }
        }
    }

    static {
        A0E();
        A04 = new int[0];
    }

    public C0256Ay() {
        this(null);
    }

    public C0256Ay(GN gn) {
        this.A00 = gn;
        this.A01 = new AtomicReference<>(DefaultTrackSelector$Parameters.A0J);
    }

    public static int A00(int r1, int r2) {
        if (r1 == -1) {
            return r2 == -1 ? 0 : -1;
        }
        if (r2 == -1) {
            return 1;
        }
        return r1 - r2;
    }

    public static int A01(int r0, int r1) {
        if (r0 > r1) {
            return 1;
        }
        return r1 > r0 ? -1 : 0;
    }

    public static int A04(TrackGroup trackGroup, int[] r5, GE ge) {
        int r3 = 0;
        for (int r2 = 0; r2 < count; r2++) {
            Format formatA01 = trackGroup.A01(r2);
            int count = r5[r2];
            if (A0J(formatA01, count, ge)) {
                r3++;
            }
        }
        return r3;
    }

    public static Point A05(boolean z, int tempViewportWidth, int r3, int r4, int r5) {
        if (z) {
            if ((r4 > r5) != (tempViewportWidth > r3)) {
                tempViewportWidth = r3;
                r3 = tempViewportWidth;
            }
        }
        if (r4 * r3 >= r5 * tempViewportWidth) {
            return new Point(tempViewportWidth, C0409Hx.A04(tempViewportWidth * r5, r4));
        }
        return new Point(C0409Hx.A04(r3 * r4, r5), r3);
    }

    private final C0255Ax A06(int r11, TrackGroupArray trackGroupArray, int[][] r13, DefaultTrackSelector$Parameters defaultTrackSelector$Parameters) throws C9K {
        TrackGroup trackGroup = null;
        int r6 = 0;
        int r8 = 0;
        for (int r5 = 0; r5 < trackGroupArray.A01; r5++) {
            TrackGroup trackGroupA01 = trackGroupArray.A01(r5);
            if (A03[1].charAt(28) != 'F') {
                throw new RuntimeException();
            }
            String[] strArr = A03;
            strArr[2] = "1NYDqnXuXqFwXvhmhx1oqfe5tY82";
            strArr[5] = "WKIyqdfHfHQHhajlNNxex4";
            int[] r9 = r13[r5];
            for (int selectedTrackScore = 0; selectedTrackScore < trackGroupA01.A01; selectedTrackScore++) {
                if (A0H(r9[selectedTrackScore], defaultTrackSelector$Parameters.A0B)) {
                    int selectedTrackIndex = (trackGroupA01.A01(selectedTrackScore).A0D & 1) != 0 ? 2 : 1;
                    if (A0H(r9[selectedTrackScore], false)) {
                        selectedTrackIndex += 1000;
                    }
                    if (selectedTrackIndex > r8) {
                        trackGroup = trackGroupA01;
                        r6 = selectedTrackScore;
                        r8 = selectedTrackIndex;
                    }
                }
            }
        }
        if (trackGroup == null) {
            return null;
        }
        return new C0255Ax(trackGroup, r6);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x006d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0081  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:51:0x00de  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ea A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:58:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:62:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:64:0x0101  */
    /* JADX WARN: Code duplicated, block: B:78:0x0119 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x00ac A[SYNTHETIC] */
    public static C0255Ax A07(TrackGroupArray trackGroupArray, int[][] r17, DefaultTrackSelector$Parameters defaultTrackSelector$Parameters) {
        int trackScore;
        int r1;
        boolean zA0H;
        int comparisonResult;
        int formatPixelCount;
        int formatPixelCount2;
        int r14;
        String[] strArr;
        TrackGroup trackGroup = null;
        int r10 = 0;
        int r9 = 0;
        int r8 = -1;
        int groupIndex = -1;
        for (int selectedPixelCount = 0; selectedPixelCount < trackGroupArray.A01; selectedPixelCount++) {
            TrackGroup trackGroupA01 = trackGroupArray.A01(selectedPixelCount);
            List<Integer> listA0D = A0D(trackGroupA01, defaultTrackSelector$Parameters.A06, defaultTrackSelector$Parameters.A05, defaultTrackSelector$Parameters.A0F);
            int[] r15 = r17[selectedPixelCount];
            int selectedTrackIndex = 0;
            while (true) {
                int r13 = trackGroupA01.A01;
                String[] strArr2 = A03;
                if (strArr2[2].length() != strArr2[5].length()) {
                    A03[0] = "lwqQHO";
                    if (selectedTrackIndex < r13) {
                        if (A0H(r15[selectedTrackIndex], defaultTrackSelector$Parameters.A0B)) {
                            Format formatA01 = trackGroupA01.A01(selectedTrackIndex);
                            boolean zContains = listA0D.contains(Integer.valueOf(selectedTrackIndex));
                            String[] strArr3 = A03;
                            if (strArr3[2].length() != strArr3[5].length()) {
                                A03[6] = "SiU1QSN6MQFkL93X4OOrhG4pGOhEurBM";
                                if (zContains) {
                                    r14 = formatA01.A0F;
                                    strArr = A03;
                                    if (strArr[3].length() != strArr[7].length()) {
                                        A03[1] = "4KlbdBkqrnIgKSOErHym9NPyt3h5FUou";
                                        trackScore = ((r14 != -1 || formatA01.A0F <= defaultTrackSelector$Parameters.A03) && (formatA01.A08 == -1 || formatA01.A08 <= defaultTrackSelector$Parameters.A02) && (formatA01.A04 == -1 || formatA01.A04 <= defaultTrackSelector$Parameters.A01)) ? 1 : 0;
                                    }
                                }
                                if (trackScore == 0 || defaultTrackSelector$Parameters.A0C) {
                                    if (trackScore != 0) {
                                        r1 = 2;
                                    } else {
                                        r1 = 1;
                                    }
                                    zA0H = A0H(r15[selectedTrackIndex], false);
                                    if (zA0H) {
                                        r1 += 1000;
                                    }
                                    if (r1 > r9) {
                                        comparisonResult = 1;
                                    } else {
                                        comparisonResult = 0;
                                    }
                                    if (r1 == r9) {
                                        if (defaultTrackSelector$Parameters.A0D) {
                                            if (A00(formatA01.A04, r8) < 0) {
                                                comparisonResult = 1;
                                            } else {
                                                comparisonResult = 0;
                                            }
                                        } else {
                                            formatPixelCount = formatA01.A0E();
                                            if (formatPixelCount != groupIndex) {
                                                formatPixelCount2 = A00(formatPixelCount, groupIndex);
                                            } else {
                                                int comparisonResult2 = formatA01.A04;
                                                formatPixelCount2 = A00(comparisonResult2, r8);
                                            }
                                            if (!zA0H && trackScore != 0) {
                                                comparisonResult = formatPixelCount2 > 0 ? 1 : 0;
                                            } else if (formatPixelCount2 < 0) {
                                                comparisonResult = 1;
                                            } else {
                                                comparisonResult = 0;
                                            }
                                        }
                                    }
                                    if (comparisonResult != 0) {
                                        trackGroup = trackGroupA01;
                                        r10 = selectedTrackIndex;
                                        r9 = r1;
                                        r8 = formatA01.A04;
                                        groupIndex = formatA01.A0E();
                                    }
                                }
                            } else {
                                String[] strArr4 = A03;
                                strArr4[2] = "DpIh5EonHVTuVHRer6KDIMhApdM7";
                                strArr4[5] = "CmkW9iHHxPPPILgrY4olMD";
                                if (zContains) {
                                    r14 = formatA01.A0F;
                                    strArr = A03;
                                    if (strArr[3].length() != strArr[7].length()) {
                                        A03[1] = "4KlbdBkqrnIgKSOErHym9NPyt3h5FUou";
                                        if (r14 != -1) {
                                        }
                                    }
                                }
                                if (trackScore == 0) {
                                    if (trackScore != 0) {
                                        r1 = 2;
                                    } else {
                                        r1 = 1;
                                    }
                                    zA0H = A0H(r15[selectedTrackIndex], false);
                                    if (zA0H) {
                                        r1 += 1000;
                                    }
                                    if (r1 > r9) {
                                        comparisonResult = 1;
                                    } else {
                                        comparisonResult = 0;
                                    }
                                    if (r1 == r9) {
                                        if (defaultTrackSelector$Parameters.A0D) {
                                            if (A00(formatA01.A04, r8) < 0) {
                                                comparisonResult = 1;
                                            } else {
                                                comparisonResult = 0;
                                            }
                                        } else {
                                            formatPixelCount = formatA01.A0E();
                                            if (formatPixelCount != groupIndex) {
                                                formatPixelCount2 = A00(formatPixelCount, groupIndex);
                                            } else {
                                                int comparisonResult3 = formatA01.A04;
                                                formatPixelCount2 = A00(comparisonResult3, r8);
                                            }
                                            if (!zA0H) {
                                                if (formatPixelCount2 < 0) {
                                                    comparisonResult = 1;
                                                } else {
                                                    comparisonResult = 0;
                                                }
                                            } else if (formatPixelCount2 < 0) {
                                                comparisonResult = 1;
                                            } else {
                                                comparisonResult = 0;
                                            }
                                        }
                                    }
                                    if (comparisonResult != 0) {
                                        trackGroup = trackGroupA01;
                                        r10 = selectedTrackIndex;
                                        r9 = r1;
                                        r8 = formatA01.A04;
                                        groupIndex = formatA01.A0E();
                                    }
                                } else {
                                    if (trackScore != 0) {
                                        r1 = 2;
                                    } else {
                                        r1 = 1;
                                    }
                                    zA0H = A0H(r15[selectedTrackIndex], false);
                                    if (zA0H) {
                                        r1 += 1000;
                                    }
                                    if (r1 > r9) {
                                        comparisonResult = 1;
                                    } else {
                                        comparisonResult = 0;
                                    }
                                    if (r1 == r9) {
                                        if (defaultTrackSelector$Parameters.A0D) {
                                            if (A00(formatA01.A04, r8) < 0) {
                                                comparisonResult = 1;
                                            } else {
                                                comparisonResult = 0;
                                            }
                                        } else {
                                            formatPixelCount = formatA01.A0E();
                                            if (formatPixelCount != groupIndex) {
                                                formatPixelCount2 = A00(formatPixelCount, groupIndex);
                                            } else {
                                                int comparisonResult4 = formatA01.A04;
                                                formatPixelCount2 = A00(comparisonResult4, r8);
                                            }
                                            if (!zA0H) {
                                                if (formatPixelCount2 < 0) {
                                                    comparisonResult = 1;
                                                } else {
                                                    comparisonResult = 0;
                                                }
                                            } else if (formatPixelCount2 < 0) {
                                                comparisonResult = 1;
                                            } else {
                                                comparisonResult = 0;
                                            }
                                        }
                                    }
                                    if (comparisonResult != 0) {
                                        trackGroup = trackGroupA01;
                                        r10 = selectedTrackIndex;
                                        r9 = r1;
                                        r8 = formatA01.A04;
                                        groupIndex = formatA01.A0E();
                                    }
                                }
                            }
                            if (trackScore == 0) {
                                if (trackScore != 0) {
                                    r1 = 2;
                                } else {
                                    r1 = 1;
                                }
                                zA0H = A0H(r15[selectedTrackIndex], false);
                                if (zA0H) {
                                    r1 += 1000;
                                }
                                if (r1 > r9) {
                                    comparisonResult = 1;
                                } else {
                                    comparisonResult = 0;
                                }
                                if (r1 == r9) {
                                    if (defaultTrackSelector$Parameters.A0D) {
                                        if (A00(formatA01.A04, r8) < 0) {
                                            comparisonResult = 1;
                                        } else {
                                            comparisonResult = 0;
                                        }
                                    } else {
                                        formatPixelCount = formatA01.A0E();
                                        if (formatPixelCount != groupIndex) {
                                            formatPixelCount2 = A00(formatPixelCount, groupIndex);
                                        } else {
                                            int comparisonResult5 = formatA01.A04;
                                            formatPixelCount2 = A00(comparisonResult5, r8);
                                        }
                                        if (!zA0H) {
                                            if (formatPixelCount2 < 0) {
                                                comparisonResult = 1;
                                            } else {
                                                comparisonResult = 0;
                                            }
                                        } else if (formatPixelCount2 < 0) {
                                            comparisonResult = 1;
                                        } else {
                                            comparisonResult = 0;
                                        }
                                    }
                                }
                                if (comparisonResult != 0) {
                                    trackGroup = trackGroupA01;
                                    r10 = selectedTrackIndex;
                                    r9 = r1;
                                    r8 = formatA01.A04;
                                    groupIndex = formatA01.A0E();
                                }
                            } else {
                                if (trackScore != 0) {
                                    r1 = 2;
                                } else {
                                    r1 = 1;
                                }
                                zA0H = A0H(r15[selectedTrackIndex], false);
                                if (zA0H) {
                                    r1 += 1000;
                                }
                                if (r1 > r9) {
                                    comparisonResult = 1;
                                } else {
                                    comparisonResult = 0;
                                }
                                if (r1 == r9) {
                                    if (defaultTrackSelector$Parameters.A0D) {
                                        if (A00(formatA01.A04, r8) < 0) {
                                            comparisonResult = 1;
                                        } else {
                                            comparisonResult = 0;
                                        }
                                    } else {
                                        formatPixelCount = formatA01.A0E();
                                        if (formatPixelCount != groupIndex) {
                                            formatPixelCount2 = A00(formatPixelCount, groupIndex);
                                        } else {
                                            int comparisonResult6 = formatA01.A04;
                                            formatPixelCount2 = A00(comparisonResult6, r8);
                                        }
                                        if (!zA0H) {
                                            if (formatPixelCount2 < 0) {
                                                comparisonResult = 1;
                                            } else {
                                                comparisonResult = 0;
                                            }
                                        } else if (formatPixelCount2 < 0) {
                                            comparisonResult = 1;
                                        } else {
                                            comparisonResult = 0;
                                        }
                                    }
                                }
                                if (comparisonResult != 0) {
                                    trackGroup = trackGroupA01;
                                    r10 = selectedTrackIndex;
                                    r9 = r1;
                                    r8 = formatA01.A04;
                                    groupIndex = formatA01.A0E();
                                }
                            }
                        }
                        selectedTrackIndex++;
                    }
                }
                throw new RuntimeException();
            }
        }
        if (trackGroup == null) {
            return null;
        }
        return new C0255Ax(trackGroup, r10);
    }

    private final C0255Ax A08(TrackGroupArray trackGroupArray, int[][] r16, DefaultTrackSelector$Parameters defaultTrackSelector$Parameters) throws C9K {
        int r1;
        int r2;
        TrackGroup trackGroup = null;
        int r6 = 0;
        int r8 = 0;
        for (int r5 = 0; r5 < trackGroupArray.A01; r5++) {
            TrackGroup trackGroupA01 = trackGroupArray.A01(r5);
            int[] r13 = r16[r5];
            for (int r3 = 0; r3 < trackGroupA01.A01; r3++) {
                if (A0H(r13[r3], defaultTrackSelector$Parameters.A0B)) {
                    Format formatA01 = trackGroupA01.A01(r3);
                    int r4 = formatA01.A0D & (defaultTrackSelector$Parameters.A00 ^ (-1));
                    boolean z = (r4 & 1) != 0;
                    boolean z2 = (r4 & 2) != 0;
                    boolean zA0K = A0K(formatA01, defaultTrackSelector$Parameters.A08);
                    if (zA0K || (defaultTrackSelector$Parameters.A0E && A0I(formatA01))) {
                        if (z) {
                            r1 = 8;
                        } else if (!z2) {
                            r1 = 6;
                        } else {
                            r1 = 4;
                        }
                        r2 = r1 + (zA0K ? 1 : 0);
                    } else if (z) {
                        r2 = 3;
                    } else if (z2) {
                        if (A0K(formatA01, defaultTrackSelector$Parameters.A07)) {
                            r2 = 2;
                        } else {
                            r2 = 1;
                        }
                    }
                    if (A0H(r13[r3], false)) {
                        r2 += 1000;
                    }
                    if (r2 > r8) {
                        trackGroup = trackGroupA01;
                        r6 = r3;
                        r8 = r2;
                    }
                }
            }
        }
        if (trackGroup == null) {
            return null;
        }
        return new C0255Ax(trackGroup, r6);
    }

    public static GO A09(TrackGroupArray trackGroupArray, int[][] r15, int r16, DefaultTrackSelector$Parameters defaultTrackSelector$Parameters, GN gn) throws C9K {
        int r7;
        if (defaultTrackSelector$Parameters.A0A) {
            r7 = 24;
        } else {
            r7 = 16;
        }
        boolean z = defaultTrackSelector$Parameters.A09 && (r16 & r7) != 0;
        for (int r3 = 0; r3 < trackGroupArray.A01; r3++) {
            TrackGroup trackGroupA01 = trackGroupArray.A01(r3);
            int[] r1 = A0O(trackGroupA01, r15[r3], z, r7, defaultTrackSelector$Parameters.A03, defaultTrackSelector$Parameters.A02, defaultTrackSelector$Parameters.A01, defaultTrackSelector$Parameters.A06, defaultTrackSelector$Parameters.A05, defaultTrackSelector$Parameters.A0F);
            if (r1.length > 0) {
                return ((GN) HI.A01(gn)).A4k(trackGroupA01, r1);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0030  */
    private final GO A0A(TrackGroupArray trackGroupArray, int[][] r12, int r13, DefaultTrackSelector$Parameters defaultTrackSelector$Parameters, GN gn) throws C9K {
        int groupIndex = -1;
        int r5 = -1;
        GF trackScore = null;
        for (int r7 = 0; r7 < selectedTrackIndex; r7++) {
            TrackGroup trackGroupA01 = trackGroupArray.A01(r7);
            int[] r9 = r12[r7];
            for (int r4 = 0; r4 < selectedTrackIndex; r4++) {
                int selectedGroupIndex = r9[r4];
                if (A0H(selectedGroupIndex, defaultTrackSelector$Parameters.A0B)) {
                    Format formatA01 = trackGroupA01.A01(r4);
                    int selectedTrackIndex = r9[r4];
                    GF gf = new GF(formatA01, defaultTrackSelector$Parameters, selectedTrackIndex);
                    if (trackScore != null) {
                        int selectedTrackIndex2 = gf.A00(trackScore);
                        if (selectedTrackIndex2 > 0) {
                            r5 = r7;
                            groupIndex = r4;
                            trackScore = gf;
                        }
                    } else {
                        r5 = r7;
                        groupIndex = r4;
                        trackScore = gf;
                    }
                }
            }
        }
        if (r5 == -1) {
            return null;
        }
        TrackGroup trackGroupA02 = trackGroupArray.A01(r5);
        if (!defaultTrackSelector$Parameters.A0D && gn != null) {
            int[] r1 = A0N(trackGroupA02, r12[r5], defaultTrackSelector$Parameters.A09);
            int selectedTrackIndex3 = r1.length;
            if (selectedTrackIndex3 > 0) {
                return gn.A4k(trackGroupA02, r1);
            }
        }
        return new C0255Ax(trackGroupA02, groupIndex);
    }

    private final GO A0B(TrackGroupArray trackGroupArray, int[][] r4, int r5, DefaultTrackSelector$Parameters defaultTrackSelector$Parameters, GN gn) throws C9K {
        GO goA09 = null;
        if (!defaultTrackSelector$Parameters.A0D && gn != null) {
            goA09 = A09(trackGroupArray, r4, r5, defaultTrackSelector$Parameters, gn);
        }
        if (goA09 == null) {
            return A07(trackGroupArray, r4, defaultTrackSelector$Parameters);
        }
        return goA09;
    }

    public static List<Integer> A0D(TrackGroup trackGroup, int r11, int r12, boolean z) {
        ArrayList arrayList = new ArrayList(trackGroup.A01);
        for (int i = 0; i < trackGroup.A01; i++) {
            arrayList.add(Integer.valueOf(i));
        }
        if (r11 == Integer.MAX_VALUE || r12 == Integer.MAX_VALUE) {
            return arrayList;
        }
        int i2 = Integer.MAX_VALUE;
        for (int videoPixels = 0; videoPixels < trackGroup.A01; videoPixels++) {
            Format formatA01 = trackGroup.A01(videoPixels);
            if (formatA01.A0F > 0 && formatA01.A08 > 0) {
                Point pointA05 = A05(z, r11, r12, formatA01.A0F, formatA01.A08);
                int r5 = formatA01.A0F * formatA01.A08;
                if (formatA01.A0F >= ((int) (pointA05.x * 0.98f)) && formatA01.A08 >= ((int) (pointA05.y * 0.98f)) && r5 < i2) {
                    i2 = r5;
                }
            }
        }
        if (i2 != Integer.MAX_VALUE) {
            for (int maxVideoPixelsToRetain = arrayList.size() - 1; maxVideoPixelsToRetain >= 0; maxVideoPixelsToRetain--) {
                int i3 = trackGroup.A01(((Integer) arrayList.get(maxVideoPixelsToRetain)).intValue()).A0E();
                if (i3 == -1 || i3 > i2) {
                    arrayList.remove(maxVideoPixelsToRetain);
                }
            }
        }
        return arrayList;
    }

    public static void A0G(GM gm, int[][][] r11, C02279t[] c02279tArr, GO[] goArr, int r14) {
        if (r14 == 0) {
            return;
        }
        int r7 = -1;
        int r6 = -1;
        boolean z = true;
        int r8 = 0;
        while (true) {
            int tunnelingAudioRendererIndex = gm.A00();
            if (r8 >= tunnelingAudioRendererIndex) {
                break;
            }
            int i = gm.A01(r8);
            GO go = goArr[r8];
            if ((i == 1 || i == 2) && go != null && A0M(r11[r8], gm.A02(r8), go)) {
                if (i == 1) {
                    if (r7 != -1) {
                        z = false;
                        break;
                    }
                    r7 = r8;
                } else {
                    if (r6 != -1) {
                        z = false;
                        break;
                    }
                    r6 = r8;
                }
            }
            r8++;
        }
        if (z & ((r7 == -1 || r6 == -1) ? false : true)) {
            C02279t c02279t = new C02279t(r14);
            c02279tArr[r7] = c02279t;
            c02279tArr[r6] = c02279t;
        }
    }

    public static boolean A0H(int r1, boolean z) {
        int r2 = r1 & 7;
        return r2 == 4 || (z && r2 == 3);
    }

    public static boolean A0I(Format format) {
        return TextUtils.isEmpty(format.A0N) || A0K(format, A0C(0, 3, 97));
    }

    public static boolean A0J(Format format, int r6, GE ge) {
        if (!A0H(r6, false) || format.A05 != ge.A00 || format.A0C != ge.A01) {
            return false;
        }
        String str = ge.A02;
        String[] strArr = A03;
        if (strArr[3].length() == strArr[7].length()) {
            throw new RuntimeException();
        }
        A03[4] = "Z4TnxuroRrU42RhZWOmYjmwLcPTU1MVO";
        return str == null || TextUtils.equals(ge.A02, format.A0O);
    }

    public static boolean A0K(Format format, String str) {
        if (str != null) {
            boolean zEquals = TextUtils.equals(str, C0409Hx.A0L(format.A0N));
            if (A03[1].charAt(28) != 'F') {
                throw new RuntimeException();
            }
            A03[6] = "X09dGmvImKzkjml92Go2OBGPrO7s8ElS";
            if (zEquals) {
                return true;
            }
        }
        return false;
    }

    public static boolean A0L(Format format, String str, int r8, int r9, int r10, int r11, int r12) {
        if (!A0H(r8, false) || (r8 & r9) == 0) {
            return false;
        }
        if (str != null && !C0409Hx.A0g(format.A0O, str)) {
            return false;
        }
        if (format.A0F != -1 && format.A0F > r10) {
            return false;
        }
        int r5 = format.A08;
        String[] strArr = A03;
        if (strArr[2].length() == strArr[5].length()) {
            throw new RuntimeException();
        }
        A03[4] = "SWfcLm8XXzRqeXuobK6MjvAJ3gvDaDv7";
        if (r5 == -1 || format.A08 <= r11) {
            return format.A04 == -1 || format.A04 <= r12;
        }
        return false;
    }

    public static boolean A0M(int[][] r5, TrackGroupArray trackGroupArray, GO go) {
        if (go == null) {
            return false;
        }
        int r3 = trackGroupArray.A00(go.A81());
        for (int i = 0; i < go.length(); i++) {
            int trackGroupIndex = r5[r3][go.A75(i)] & 32;
            if (trackGroupIndex != 32) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0052  */
    public static int[] A0N(TrackGroup trackGroup, int[] r11, boolean z) {
        int index;
        int configurationCount = 0;
        GE ge = null;
        HashSet hashSet = new HashSet();
        int r5 = 0;
        while (true) {
            int i = trackGroup.A01;
            if (A03[4].charAt(23) == 'I') {
                throw new RuntimeException();
            }
            String[] strArr = A03;
            strArr[2] = "meGLfV23Rzl9igGpAxJQFKheW1LS";
            strArr[5] = "FiWVyQMXAFPncybwnc3GZ7";
            if (r5 < i) {
                Format formatA01 = trackGroup.A01(r5);
                GE ge2 = new GE(formatA01.A05, formatA01.A0C, z ? null : formatA01.A0O);
                if (hashSet.add(ge2)) {
                    int i2 = A04(trackGroup, r11, ge2);
                    if (A03[1].charAt(28) != 'F') {
                        if (i2 > configurationCount) {
                            ge = ge2;
                            configurationCount = i2;
                        }
                    } else {
                        A03[1] = "qbEeyg8BdzMApnixm7aM3K2w4BJzFZ2Y";
                        if (i2 > configurationCount) {
                            ge = ge2;
                            configurationCount = i2;
                        }
                    }
                }
                r5++;
            } else {
                if (configurationCount > 1) {
                    int[] r6 = new int[configurationCount];
                    int r8 = 0;
                    if (A03[4].charAt(23) != 'I') {
                        String[] strArr2 = A03;
                        strArr2[2] = "4LRww03tsnXN2lDzEbKe5Z8dH5qv";
                        strArr2[5] = "mlJWR4ilrpKl1KfE3NcYmb";
                        index = 0;
                    } else {
                        index = 0;
                    }
                    while (index < selectedConfigurationTrackCount) {
                        Format formatA02 = trackGroup.A01(index);
                        int configurationCount2 = r11[index];
                        Object objA01 = HI.A01(ge);
                        if (A03[1].charAt(28) != 'F') {
                            throw new RuntimeException();
                        }
                        A03[4] = "nSxM8ZPkvfs0IWAG7eseSPBOLfK4wpcw";
                        if (A0J(formatA02, configurationCount2, (GE) objA01)) {
                            int selectedConfigurationTrackCount = r8 + 1;
                            r6[r8] = index;
                            r8 = selectedConfigurationTrackCount;
                        }
                        index++;
                    }
                    return r6;
                }
                return A04;
            }
        }
    }

    public static int[] A0O(TrackGroup trackGroup, int[] r16, boolean z, int i, int r19, int selectedMimeTypeTrackCount, int r21, int r22, int r23, boolean z2) {
        int countForMimeType;
        if (trackGroup.A01 >= 2) {
            List<Integer> listA0D = A0D(trackGroup, r22, r23, z2);
            if (listA0D.size() < 2) {
                return A04;
            }
            String selectedMimeType = null;
            if (!z) {
                HashSet hashSet = new HashSet();
                int r2 = 0;
                for (int selectedMimeTypeTrackCount2 = 0; selectedMimeTypeTrackCount2 < listA0D.size(); selectedMimeTypeTrackCount2++) {
                    String str = trackGroup.A01(listA0D.get(selectedMimeTypeTrackCount2).intValue()).A0O;
                    if (hashSet.add(str) && (countForMimeType = A03(trackGroup, r16, i, str, r19, selectedMimeTypeTrackCount, r21, listA0D)) > r2) {
                        selectedMimeType = str;
                        r2 = countForMimeType;
                    }
                }
            }
            A0F(trackGroup, r16, i, selectedMimeType, r19, selectedMimeTypeTrackCount, r21, listA0D);
            return listA0D.size() < 2 ? A04 : C0409Hx.A0j(listA0D);
        }
        return A04;
    }

    private final GO[] A0P(GM gm, int[][][] r20, int[] r21, DefaultTrackSelector$Parameters defaultTrackSelector$Parameters) throws C9K {
        int r3 = gm.A00();
        GO[] goArr = new GO[r3];
        boolean seenVideoRendererWithMappedTracks = false;
        boolean z = false;
        for (int r1 = 0; r1 < r3; r1++) {
            if (2 == gm.A01(r1)) {
                if (!z) {
                    goArr[r1] = A0B(gm.A02(r1), r20[r1], r21[r1], defaultTrackSelector$Parameters, this.A00);
                    z = goArr[r1] != null;
                }
                seenVideoRendererWithMappedTracks |= gm.A02(r1).A01 > 0;
            }
        }
        boolean z2 = false;
        int rendererCount = 0;
        for (int r8 = 0; r8 < r3; r8++) {
            int r7 = gm.A01(r8);
            switch (r7) {
                case 1:
                    if (!z2) {
                        TrackGroupArray trackGroupArrayA02 = gm.A02(r8);
                        int[][] r14 = r20[r8];
                        int i = r21[r8];
                        goArr[r8] = A0A(trackGroupArrayA02, r14, i, defaultTrackSelector$Parameters, seenVideoRendererWithMappedTracks ? null : this.A00);
                        z2 = goArr[r8] != null;
                    }
                    break;
                case 2:
                    break;
                case 3:
                    if (rendererCount != 0) {
                        continue;
                    } else {
                        goArr[r8] = A08(gm.A02(r8), r20[r8], defaultTrackSelector$Parameters);
                        rendererCount = goArr[r8] != null ? 1 : 0;
                        if (A03[1].charAt(28) != 'F') {
                            throw new RuntimeException();
                        }
                        String[] strArr = A03;
                        strArr[2] = "QJl7DztNVPNycYqDWlGKy9194VAG";
                        strArr[5] = "9kW2zRUIc2UhcVCPTVcu4Y";
                    }
                    break;
                default:
                    goArr[r8] = A06(r7, gm.A02(r8), r20[r8], defaultTrackSelector$Parameters);
                    break;
            }
        }
        return goArr;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0083  */
    @Override // com.facebook.ads.redexgen.X.VN
    public final Pair<C02279t[], GO[]> A0V(GM gm, int[][][] r12, int[] r13) throws C9K {
        boolean z;
        DefaultTrackSelector$Parameters defaultTrackSelector$Parameters = this.A01.get();
        int r5 = gm.A00();
        GO[] goArrA0P = A0P(gm, r12, r13, defaultTrackSelector$Parameters);
        for (int i = 0; i < r5; i++) {
            if (defaultTrackSelector$Parameters.A06(i)) {
                goArrA0P[i] = null;
            } else {
                TrackGroupArray trackGroupArrayA02 = gm.A02(i);
                if (defaultTrackSelector$Parameters.A07(i, trackGroupArrayA02)) {
                    DefaultTrackSelector$SelectionOverride defaultTrackSelector$SelectionOverrideA05 = defaultTrackSelector$Parameters.A05(i, trackGroupArrayA02);
                    if (defaultTrackSelector$SelectionOverrideA05 == null) {
                        goArrA0P[i] = null;
                    } else if (defaultTrackSelector$SelectionOverrideA05.A01 == 1) {
                        TrackGroup trackGroupA01 = trackGroupArrayA02.A01(defaultTrackSelector$SelectionOverrideA05.A00);
                        int rendererCount = defaultTrackSelector$SelectionOverrideA05.A02[0];
                        goArrA0P[i] = new C0255Ax(trackGroupA01, rendererCount);
                    } else {
                        goArrA0P[i] = ((GN) HI.A01(this.A00)).A4k(trackGroupArrayA02.A01(defaultTrackSelector$SelectionOverrideA05.A00), defaultTrackSelector$SelectionOverrideA05.A02);
                    }
                }
            }
        }
        C02279t[] rendererConfigurations = new C02279t[r5];
        for (int r2 = 0; r2 < r5; r2++) {
            if (!defaultTrackSelector$Parameters.A06(r2)) {
                int rendererCount2 = gm.A01(r2);
                if (rendererCount2 == 5 || goArrA0P[r2] != null) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            rendererConfigurations[r2] = z ? C02279t.A01 : null;
        }
        A0G(gm, r12, rendererConfigurations, goArrA0P, defaultTrackSelector$Parameters.A04);
        return Pair.create(rendererConfigurations, goArrA0P);
    }
}
