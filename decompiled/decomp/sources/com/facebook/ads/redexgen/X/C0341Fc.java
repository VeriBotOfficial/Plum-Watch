package com.facebook.ads.redexgen.X;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0341Fc {
    public static String[] A08 = {"XC7eQ7mnDigGIQL7dx0KfLpc2FT", "IUrjEkKy3b2jJtDJZ33sGt", "", "4VXLd4NK2UMSrr9tKiehY90A", "S2gwvpBwwRoio7AP3LwECfAaRkk6O4ZY", "9TUF7Ks7YtQxur", "s5iWH5PZ", "Ea283cgdBM89En3yGupwQHUZzzjf5u4Q"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public final List<C0340Fb> A06 = new ArrayList();
    public final List<SpannableString> A07 = new ArrayList();
    public final StringBuilder A05 = new StringBuilder();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 19 out of bounds for length 18
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final FV A05() {
        float f;
        int r15;
        int r13;
        int r0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int r1 = 0; r1 < this.A07.size(); r1++) {
            spannableStringBuilder.append((CharSequence) this.A07.get(r1));
            spannableStringBuilder.append('\n');
        }
        spannableStringBuilder.append((CharSequence) A00());
        if (A08[2].length() != 4) {
            A08[4] = "XUGi3jQBIuRQftqARNMB36bn2TyuzRos";
            if (spannableStringBuilder.length() == 0) {
                if (A08[1].length() != 22) {
                    A08[1] = "sMaadG1MTySiyP3TGzo1T4";
                    return null;
                }
                A08[1] = "nS4SC9sWxiUu8g9Arai4ZN";
                return null;
            }
            int r8 = this.A02;
            int r4 = this.A04;
            if (A08[7].charAt(3) != 'N') {
                A08[4] = "yDKFp8g0FkQkvFDtr9inWFZi093Wo6Xo";
                int r9 = r8 + r4;
                int length = (32 - r9) - spannableStringBuilder.length();
                int r5 = r9 - length;
                if (this.A00 == 2 && (Math.abs(r5) < 3 || length < 0)) {
                    f = 0.5f;
                    r15 = 1;
                } else if (this.A00 != 2 || r5 <= 0) {
                    f = (0.8f * (r9 / 32.0f)) + 0.1f;
                    r15 = 0;
                } else {
                    int r6 = 32 - length;
                    if (A08[4].charAt(13) == 'W') {
                        throw new RuntimeException();
                    }
                    A08[2] = "dWj1xsuyJgYxC";
                    f = (0.8f * (r6 / 32.0f)) + 0.1f;
                    r15 = 2;
                }
                if (this.A00 == 1 || this.A03 > 7) {
                    r13 = 2;
                    r0 = (this.A03 - 15) - 2;
                } else {
                    r13 = 0;
                    r0 = this.A03;
                }
                return new FV(spannableStringBuilder, Layout.Alignment.ALIGN_NORMAL, r0, 1, r13, f, r15, Float.MIN_VALUE);
            }
        }
        throw new RuntimeException();
    }

    public C0341Fc(int r2, int r3) {
        A09(r2);
        A0A(r3);
    }

    private final SpannableString A00() {
        int r0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.A05);
        int nextColor = spannableStringBuilder.length();
        int color = -1;
        int colorStartPosition = -1;
        int italicStartPosition = 0;
        int underlineStartPosition = -1;
        boolean z = false;
        int r10 = -1;
        for (int length = 0; length < this.A06.size(); length++) {
            C0340Fb c0340Fb = this.A06.get(length);
            boolean z2 = c0340Fb.A02;
            int r1 = c0340Fb.A01;
            if (r1 != 8) {
                z = r1 == 7;
                if (r1 != 7) {
                    r10 = C3A.A0K[r1];
                }
            }
            int r2 = c0340Fb.A00;
            if (A08[1].length() != 22) {
                throw new RuntimeException();
            }
            String[] strArr = A08;
            strArr[6] = "A7DJ6NHY";
            strArr[5] = "4roHVg72rzpV8d";
            if (length + 1 < this.A06.size()) {
                r0 = this.A06.get(length + 1).A00;
            } else {
                r0 = nextColor;
            }
            if (r2 != r0) {
                if (color != -1 && !z2) {
                    A02(spannableStringBuilder, color, r2);
                    color = -1;
                } else if (color == -1 && z2) {
                    color = r2;
                }
                if (colorStartPosition != -1 && !z) {
                    A01(spannableStringBuilder, colorStartPosition, r2);
                    colorStartPosition = -1;
                } else if (colorStartPosition == -1 && z) {
                    colorStartPosition = r2;
                }
                if (r10 != underlineStartPosition) {
                    A03(spannableStringBuilder, italicStartPosition, r2, underlineStartPosition);
                    underlineStartPosition = r10;
                    italicStartPosition = r2;
                }
            }
        }
        if (color != -1 && color != nextColor) {
            A02(spannableStringBuilder, color, nextColor);
        }
        if (colorStartPosition != -1 && colorStartPosition != nextColor) {
            A01(spannableStringBuilder, colorStartPosition, nextColor);
        }
        if (italicStartPosition != nextColor) {
            A03(spannableStringBuilder, italicStartPosition, nextColor, underlineStartPosition);
        }
        return new SpannableString(spannableStringBuilder);
    }

    public static void A01(SpannableStringBuilder spannableStringBuilder, int r3, int r4) {
        spannableStringBuilder.setSpan(new StyleSpan(2), r3, r4, 33);
    }

    public static void A02(SpannableStringBuilder spannableStringBuilder, int r3, int r4) {
        spannableStringBuilder.setSpan(new UnderlineSpan(), r3, r4, 33);
    }

    public static void A03(SpannableStringBuilder spannableStringBuilder, int r3, int r4, int r5) {
        if (r5 == -1) {
            return;
        }
        spannableStringBuilder.setSpan(new ForegroundColorSpan(r5), r3, r4, 33);
    }

    public final int A04() {
        return this.A03;
    }

    public final void A06() {
        int length = this.A05.length();
        if (length > 0) {
            int length2 = length - 1;
            this.A05.delete(length2, length);
            int length3 = this.A06.size();
            for (int r2 = length3 - 1; r2 >= 0; r2--) {
                C0340Fb c0340Fb = this.A06.get(r2);
                int length4 = c0340Fb.A00;
                if (length4 == length) {
                    int length5 = c0340Fb.A00;
                    c0340Fb.A00 = length5 - 1;
                } else {
                    return;
                }
            }
        }
    }

    public final void A07() {
        this.A07.add(A00());
        this.A05.setLength(0);
        this.A06.clear();
        int r3 = Math.min(this.A01, this.A03);
        while (true) {
            int size = this.A07.size();
            String[] strArr = A08;
            String str = strArr[6];
            String str2 = strArr[5];
            int length = str.length();
            int numRows = str2.length();
            if (length == numRows) {
                throw new RuntimeException();
            }
            String[] strArr2 = A08;
            strArr2[6] = "4Kk3waKD";
            strArr2[5] = "8nOP5N7C4Kf2hN";
            if (size >= r3) {
                this.A07.remove(0);
            } else {
                return;
            }
        }
    }

    public final void A08(char c) {
        this.A05.append(c);
    }

    public final void A09(int r3) {
        this.A00 = r3;
        this.A06.clear();
        this.A07.clear();
        this.A05.setLength(0);
        this.A03 = 15;
        this.A02 = 0;
        this.A04 = 0;
    }

    public final void A0A(int r1) {
        this.A01 = r1;
    }

    public final void A0B(int r1) {
        this.A02 = r1;
    }

    public final void A0C(int r1) {
        this.A03 = r1;
    }

    public final void A0D(int r1) {
        this.A04 = r1;
    }

    public final void A0E(int r4, boolean z) {
        this.A06.add(new C0340Fb(r4, z, this.A05.length()));
    }

    public final boolean A0F() {
        return this.A06.isEmpty() && this.A07.isEmpty() && this.A05.length() == 0;
    }

    public final String toString() {
        return this.A05.toString();
    }
}
