package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class G0 {
    public static byte[] A02;
    public static String[] A03 = {"o6dtQbEX6DUU2ZPrt5fMpvPTiwhNIFVw", "", "MFXGqw4wC6wJal5", "uC7LPUo8IknDiYQWYNCx", "R0uPVJBemfZgswV0fGveV9P1kI7oDQdd", "Ua883bT78DPlxnLPMdUDySsZEoLcqfDA", "dE9C57ZljM4PWQ1xUFFc", "KkKO0GZU5SD8UwtXdKEVEJnvfx0O6Fgr"};
    public static final Pattern A04;
    public final C0394Hh A00 = new C0394Hh();
    public final StringBuilder A01 = new StringBuilder();

    public static String A01(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 6);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A02 = new byte[]{119, -114, -93, -114, -114, -73, -55, -71, 85, -81, -127, -36, -37, -10, -17, -23, -29, -27, -67, -94, -88, -37, -34, -94, -35, -86, -87, -94, -36, -35, -128, 127, -127, -119, -123, -112, -115, -109, -116, -126, 75, -127, -115, -118, -115, -112, -72, -59, -62, -70, -97, -85, -88, -85, -82, 123, -124, -125, -119, 66, 123, 118, -126, 126, -127, -114, -90, -81, -82, -76, 109, -77, -76, -71, -84, -91, -74, -65, -66, -60, 125, -57, -75, -71, -73, -72, -60, -36, -25, -44, -33, -36, -42, -33, -48, -29, -33, -104, -49, -48, -50, -38, -35, -52, -33, -44, -38, -39, -80, -87, -97, -96, -83, -89, -92, -87, -96, -103, -124};
    }

    static {
        A07();
        A04 = Pattern.compile(A01(11, 19, 122));
    }

    public static char A00(C0394Hh c0394Hh, int r1) {
        return (char) c0394Hh.A00[r1];
    }

    public static String A02(C0394Hh c0394Hh) {
        int limit = c0394Hh.A06();
        int r3 = c0394Hh.A07();
        char c = 0;
        while (limit < r3 && c == 0) {
            int r2 = limit + 1;
            int position = c0394Hh.A00[limit];
            int limit2 = (char) position;
            c = limit2 == 41 ? (char) 1 : (char) 0;
            limit = r2;
        }
        int position2 = c0394Hh.A06();
        return c0394Hh.A0S((limit - 1) - position2).trim();
    }

    public static String A03(C0394Hh c0394Hh, StringBuilder sb) {
        sb.setLength(0);
        int r2 = c0394Hh.A06();
        int r3 = c0394Hh.A07();
        boolean z = false;
        while (r2 < r3 && !z) {
            int position = c0394Hh.A00[r2];
            char c = (char) position;
            if ((c >= 'A' && c <= 'Z') || ((c >= 'a' && c <= 'z') || ((c >= '0' && c <= '9') || c == '#' || c == '-' || c == '.' || c == '_'))) {
                r2++;
                sb.append(c);
            } else {
                z = true;
            }
        }
        int position2 = c0394Hh.A06();
        c0394Hh.A0Z(r2 - position2);
        return sb.toString();
    }

    public static String A04(C0394Hh c0394Hh, StringBuilder sb) {
        A0A(c0394Hh);
        if (c0394Hh.A04() == 0) {
            return null;
        }
        String strA03 = A03(c0394Hh, sb);
        String strA01 = A01(0, 0, 115);
        if (!strA01.equals(strA03)) {
            return strA03;
        }
        String identifier = strA01 + ((char) c0394Hh.A0E());
        return identifier;
    }

    public static String A05(C0394Hh c0394Hh, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder();
        boolean z = false;
        while (!z) {
            int r4 = c0394Hh.A06();
            String token = A04(c0394Hh, sb);
            if (token == null) {
                return null;
            }
            if (A01(118, 1, 1).equals(token) || A01(8, 1, 20).equals(token)) {
                c0394Hh.A0Y(r4);
                z = true;
            } else {
                sb2.append(token);
            }
        }
        return sb2.toString();
    }

    public static String A06(C0394Hh c0394Hh, StringBuilder sb) {
        A0A(c0394Hh);
        if (c0394Hh.A04() < 5) {
            return null;
        }
        String strA0S = c0394Hh.A0S(5);
        String cueSelector = A01(3, 5, 78);
        if (!cueSelector.equals(strA0S)) {
            return null;
        }
        int r4 = c0394Hh.A06();
        String token = A04(c0394Hh, sb);
        if (token == null) {
            return null;
        }
        String cueSelector2 = A01(117, 1, 24);
        if (cueSelector2.equals(token)) {
            c0394Hh.A0Y(r4);
            String cueSelector3 = A01(0, 0, 115);
            return cueSelector3;
        }
        String target = null;
        String cueSelector4 = A01(0, 1, 73);
        if (cueSelector4.equals(token)) {
            target = A02(c0394Hh);
        }
        String token2 = A04(c0394Hh, sb);
        String cueSelector5 = A01(1, 1, 95);
        if (!cueSelector5.equals(token2) || token2 == null) {
            return null;
        }
        return target;
    }

    private void A08(G4 g4, String str) {
        if (A01(0, 0, 115).equals(str)) {
            return;
        }
        int r3 = str.indexOf(91);
        String[] strArr = A03;
        String str2 = strArr[6];
        String str3 = strArr[3];
        int length = str2.length();
        int voiceStartIndex = str3.length();
        if (length != voiceStartIndex) {
            throw new RuntimeException();
        }
        A03[2] = "CW487BEDmC1UFYo";
        if (r3 != -1) {
            Matcher matcher = A04.matcher(str.substring(r3));
            if (matcher.matches()) {
                g4.A0K(matcher.group(1));
            }
            str = str.substring(0, r3);
        }
        String[] strArrA0l = C0409Hx.A0l(str, A01(9, 2, 77));
        String str4 = strArrA0l[0];
        int r1 = str4.indexOf(35);
        if (r1 != -1) {
            g4.A0J(str4.substring(0, r1));
            int voiceStartIndex2 = r1 + 1;
            g4.A0I(str4.substring(voiceStartIndex2));
        } else {
            g4.A0J(str4);
        }
        int voiceStartIndex3 = strArrA0l.length;
        if (voiceStartIndex3 > 1) {
            int voiceStartIndex4 = strArrA0l.length;
            g4.A0L((String[]) Arrays.copyOfRange(strArrA0l, 1, voiceStartIndex4));
        }
    }

    public static void A09(C0394Hh c0394Hh) {
        String line;
        do {
            line = c0394Hh.A0P();
        } while (!TextUtils.isEmpty(line));
    }

    public static void A0A(C0394Hh c0394Hh) {
        boolean skipping = true;
        while (c0394Hh.A04() > 0 && skipping) {
            boolean skipping2 = A0D(c0394Hh);
            if (!skipping2) {
                boolean skipping3 = A0C(c0394Hh);
                if (!skipping3) {
                    skipping = false;
                }
            }
            skipping = true;
        }
    }

    public static void A0B(C0394Hh c0394Hh, G4 g4, StringBuilder sb) {
        A0A(c0394Hh);
        String strA03 = A03(c0394Hh, sb);
        String strA01 = A01(0, 0, 115);
        if (strA01.equals(strA03)) {
            return;
        }
        String strA02 = A01(2, 1, 99);
        String property = A04(c0394Hh, sb);
        if (!strA02.equals(property)) {
            return;
        }
        A0A(c0394Hh);
        String strA05 = A05(c0394Hh, sb);
        if (strA05 == null || strA01.equals(strA05)) {
            return;
        }
        int r3 = c0394Hh.A06();
        String strA04 = A04(c0394Hh, sb);
        String[] strArr = A03;
        String str = strArr[4];
        String value = strArr[7];
        int position = str.charAt(25);
        if (position != value.charAt(25)) {
            A03[2] = "4K4C1V7x7MHXc7r";
            String property2 = A01(8, 1, 20);
            if (!property2.equals(strA04)) {
                String property3 = A03[2];
                int position2 = property3.length();
                if (position2 != 15) {
                    String property4 = A01(118, 1, 1);
                    if (!property4.equals(strA04)) {
                        return;
                    }
                } else {
                    A03[2] = "7FFtYIqbw4CKtyv";
                    String property5 = A01(118, 1, 1);
                    if (!property5.equals(strA04)) {
                        return;
                    }
                }
                c0394Hh.A0Y(r3);
            }
            String property6 = A01(50, 5, 54);
            if (property6.equals(strA03)) {
                g4.A0C(HN.A02(strA05));
                return;
            }
            String property7 = A01(30, 16, 24);
            if (property7.equals(strA03)) {
                g4.A0B(HN.A02(strA05));
                return;
            }
            String property8 = A01(93, 15, 101);
            if (!property8.equals(strA03)) {
                String property9 = A01(55, 11, 15);
                if (property9.equals(strA03)) {
                    g4.A0D(strA05);
                    return;
                }
                String property10 = A01(76, 11, 74);
                if (property10.equals(strA03)) {
                    String property11 = A01(46, 4, 80);
                    if (!property11.equals(strA05)) {
                        return;
                    }
                    g4.A0E(true);
                    return;
                }
                String property12 = A01(66, 10, 58);
                if (!property12.equals(strA03)) {
                    return;
                }
                String property13 = A01(87, 6, 109);
                if (!property13.equals(strA05)) {
                    return;
                }
                g4.A0F(true);
                return;
            }
            String[] strArr2 = A03;
            String str2 = strArr2[6];
            String property14 = strArr2[3];
            int position3 = str2.length();
            if (position3 == property14.length()) {
                String[] strArr3 = A03;
                strArr3[6] = "4EBATBo3G3iJZ8CvpiMB";
                strArr3[3] = "oi6BgvCdqkOJFnhZ1QlM";
                String property15 = A01(108, 9, 53);
                if (!property15.equals(strA05)) {
                    return;
                }
                g4.A0G(true);
                return;
            }
        }
        throw new RuntimeException();
    }

    public static boolean A0C(C0394Hh c0394Hh) {
        int position = c0394Hh.A06();
        int limit = c0394Hh.A07();
        byte[] bArr = c0394Hh.A00;
        if (position + 2 > limit) {
            return false;
        }
        int r2 = position + 1;
        if (bArr[position] != 47) {
            return false;
        }
        int r4 = r2 + 1;
        if (bArr[r2] == 42) {
            while (r4 + 1 < limit) {
                int r3 = r4 + 1;
                char skippedChar = (char) bArr[r4];
                if (skippedChar == '*') {
                    char skippedChar2 = bArr[r3];
                    if (skippedChar2 == '/') {
                        limit = r3 + 1;
                        r4 = limit;
                    }
                }
                r4 = r3;
            }
            c0394Hh.A0Z(limit - c0394Hh.A06());
            return true;
        }
        return false;
    }

    public static boolean A0D(C0394Hh c0394Hh) {
        switch (A00(c0394Hh, c0394Hh.A06())) {
            case '\t':
            case '\n':
            case '\f':
            case '\r':
            case ' ':
                c0394Hh.A0Z(1);
                return true;
            default:
                return false;
        }
    }

    public final G4 A0E(C0394Hh c0394Hh) {
        this.A01.setLength(0);
        int r3 = c0394Hh.A06();
        A09(c0394Hh);
        C0394Hh c0394Hh2 = this.A00;
        byte[] bArr = c0394Hh.A00;
        int initialInputPosition = c0394Hh.A06();
        c0394Hh2.A0b(bArr, initialInputPosition);
        this.A00.A0Y(r3);
        String strA06 = A06(this.A00, this.A01);
        if (strA06 != null) {
            if (A01(117, 1, 24).equals(A04(this.A00, this.A01))) {
                G4 g4 = new G4();
                A08(g4, strA06);
                String strA04 = null;
                boolean z = false;
                while (A03[2].length() == 15) {
                    String[] strArr = A03;
                    strArr[0] = "u1M5SbGaD18kT3mlqswMZWeIcd6Kf1Bl";
                    strArr[5] = "tCvfJbvExhfaq7uM8GkpPqKnHxthSgb1";
                    String strA01 = A01(118, 1, 1);
                    if (!z) {
                        int r4 = this.A00.A06();
                        strA04 = A04(this.A00, this.A01);
                        z = strA04 == null || strA01.equals(strA04);
                        if (!z) {
                            this.A00.A0Y(r4);
                            A0B(this.A00, g4, this.A01);
                        }
                    } else {
                        if (strA01.equals(strA04)) {
                            return g4;
                        }
                        return null;
                    }
                }
                throw new RuntimeException();
            }
        }
        return null;
    }
}
