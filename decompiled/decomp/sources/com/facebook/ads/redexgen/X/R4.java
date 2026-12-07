package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'A03' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class R4 {
    public static byte[] A00;
    public static String[] A01 = {"nA8fLeyOwVmNwvq6aIqKxCaagHA5eYr", "8Z3ODqLNUnEAqB2P3Amw9Ur1PSsugik5", "YRmdf", "zIg3Ob9eurpeZ06C2uEHUxbrUPW1iO5", "DwODnBhAs5I9lGAPLwBjllp42Gjp41Mv", "6IL6kP5nz", "IHg6IZuYXxuMxytmBHiV", "YXmTZGEBqQ8NuPQvZDB03"};
    public static final /* synthetic */ R4[] A02;
    public static final R4 A03;
    public static final R4 A04;
    public static final R4 A05;
    public static final R4 A06;
    public static final R4 A07;
    public static final R4 A08;

    public static String A02(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 4);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A00 = new byte[]{-82, -33, -33, -50, -26, 110, -101, -101, -104, -111, -115, -102, -103, -60, -54, -73, -63, -70, 127, -92, -86, 101, 120, -128, 123, 121, -118, 123, -100, -102, -111, -106, -113, -99, -74, -77, -74, -73, -65, -74, 104, -68, -63, -72, -83, 104, -73, -82, 104, -78, -69, -73, -74, 104, -73, -86, -78, -83, -85, -68, 104, -77, -83, -63};
    }

    public abstract boolean A04(JSONArray jSONArray, int r2);

    public abstract boolean A05(JSONArray jSONArray, JSONArray jSONArray2, int r3);

    public abstract boolean A06(JSONObject jSONObject, String str);

    public abstract boolean A07(JSONObject jSONObject, JSONObject jSONObject2, String str);

    static {
        A03();
        final String strA02 = A02(0, 5, 105);
        final int r12 = 0;
        R4 r4 = new R4(strA02, r12) { // from class: com.facebook.ads.redexgen.X.HB
            @Override // com.facebook.ads.redexgen.X.R4
            public final boolean A04(JSONArray jSONArray, int r3) {
                return jSONArray.optJSONArray(r3) != null;
            }

            @Override // com.facebook.ads.redexgen.X.R4
            public final boolean A05(JSONArray jSONArray, JSONArray jSONArray2, int r5) {
                return R5.A00(jSONArray.optJSONArray(r5), jSONArray2.optJSONArray(r5));
            }

            @Override // com.facebook.ads.redexgen.X.R4
            public final boolean A06(JSONObject jSONObject, String str) {
                return jSONObject.optJSONArray(str) != null;
            }

            @Override // com.facebook.ads.redexgen.X.R4
            public final boolean A07(JSONObject jSONObject, JSONObject jSONObject2, String str) {
                return R5.A00(jSONObject.optJSONArray(str), jSONObject2.optJSONArray(str));
            }
        };
        A03 = r4;
        final String strA03 = A02(5, 7, 40);
        final int r10 = 1;
        R4 r5 = new R4(strA03, r10) { // from class: com.facebook.ads.redexgen.X.H5
            @Override // com.facebook.ads.redexgen.X.R4
            public final boolean A04(JSONArray jSONArray, int r6) {
                return jSONArray.optBoolean(r6, true) == jSONArray.optBoolean(r6, false);
            }

            @Override // com.facebook.ads.redexgen.X.R4
            public final boolean A05(JSONArray jSONArray, JSONArray jSONArray2, int r6) {
                return jSONArray.optBoolean(r6) == jSONArray2.optBoolean(r6);
            }

            @Override // com.facebook.ads.redexgen.X.R4
            public final boolean A06(JSONObject jSONObject, String str) {
                return jSONObject.optBoolean(str, true) == jSONObject.optBoolean(str, false);
            }

            @Override // com.facebook.ads.redexgen.X.R4
            public final boolean A07(JSONObject jSONObject, JSONObject jSONObject2, String str) {
                return jSONObject.optBoolean(str) == jSONObject2.optBoolean(str);
            }
        };
        A04 = r5;
        final String strA04 = A02(12, 6, 81);
        final int r8 = 2;
        R4 r6 = new R4(strA04, r8) { // from class: com.facebook.ads.redexgen.X.H3
            @Override // com.facebook.ads.redexgen.X.R4
            public final boolean A04(JSONArray jSONArray, int r11) {
                return jSONArray.optInt(r11, 0) == jSONArray.optInt(r11, 1) && jSONArray.optDouble(r11, 0.0d) == jSONArray.optDouble(r11, 1.0d) && ((double) jSONArray.optInt(r11, 0)) != jSONArray.optDouble(r11, 0.0d);
            }

            @Override // com.facebook.ads.redexgen.X.R4
            public final boolean A05(JSONArray jSONArray, JSONArray jSONArray2, int r9) {
                return jSONArray.optDouble(r9) == jSONArray2.optDouble(r9);
            }

            @Override // com.facebook.ads.redexgen.X.R4
            public final boolean A06(JSONObject jSONObject, String str) {
                return jSONObject.optInt(str, 0) == jSONObject.optInt(str, 1) && jSONObject.optDouble(str, 0.0d) == jSONObject.optDouble(str, 1.0d) && ((double) jSONObject.optInt(str, 0)) != jSONObject.optDouble(str, 0.0d);
            }

            @Override // com.facebook.ads.redexgen.X.R4
            public final boolean A07(JSONObject jSONObject, JSONObject jSONObject2, String str) {
                return jSONObject.optDouble(str) == jSONObject2.optDouble(str);
            }
        };
        A05 = r6;
        final String strA05 = A02(18, 3, 50);
        final int r7 = 3;
        R4 r9 = new R4(strA05, r7) { // from class: com.facebook.ads.redexgen.X.Gz
            @Override // com.facebook.ads.redexgen.X.R4
            public final boolean A04(JSONArray jSONArray, int r11) {
                return jSONArray.optInt(r11, 0) == jSONArray.optInt(r11, 1) && jSONArray.optDouble(r11, 0.0d) == jSONArray.optDouble(r11, 1.0d) && ((double) jSONArray.optInt(r11, 0)) == jSONArray.optDouble(r11, 0.0d);
            }

            @Override // com.facebook.ads.redexgen.X.R4
            public final boolean A05(JSONArray jSONArray, JSONArray jSONArray2, int r11) {
                return jSONArray.optInt(r11) == jSONArray2.optInt(r11);
            }

            @Override // com.facebook.ads.redexgen.X.R4
            public final boolean A06(JSONObject jSONObject, String str) {
                return jSONObject.optInt(str, 0) == jSONObject.optInt(str, 1) && jSONObject.optDouble(str, 0.0d) == jSONObject.optDouble(str, 1.0d) && ((double) jSONObject.optInt(str, 0)) == jSONObject.optDouble(str, 0.0d);
            }

            @Override // com.facebook.ads.redexgen.X.R4
            public final boolean A07(JSONObject jSONObject, JSONObject jSONObject2, String str) {
                return jSONObject.optInt(str) == jSONObject2.optInt(str);
            }
        };
        A06 = r9;
        final String strA06 = A02(21, 6, 18);
        final int r11 = 4;
        R4 r13 = new R4(strA06, r11) { // from class: com.facebook.ads.redexgen.X.Gw
            @Override // com.facebook.ads.redexgen.X.R4
            public final boolean A04(JSONArray jSONArray, int r3) {
                return jSONArray.optJSONObject(r3) != null;
            }

            @Override // com.facebook.ads.redexgen.X.R4
            public final boolean A05(JSONArray jSONArray, JSONArray jSONArray2, int r14) {
                return R5.A02(jSONArray.optJSONObject(r14), jSONArray2.optJSONObject(r14));
            }

            @Override // com.facebook.ads.redexgen.X.R4
            public final boolean A06(JSONObject jSONObject, String str) {
                return jSONObject.optJSONObject(str) != null;
            }

            @Override // com.facebook.ads.redexgen.X.R4
            public final boolean A07(JSONObject jSONObject, JSONObject jSONObject2, String str) {
                return R5.A02(jSONObject.optJSONObject(str), jSONObject2.optJSONObject(str));
            }
        };
        A07 = r13;
        final String strA07 = A02(27, 6, 36);
        final int r2 = 5;
        R4 r14 = new R4(strA07, r2) { // from class: com.facebook.ads.redexgen.X.Gt
            @Override // com.facebook.ads.redexgen.X.R4
            public final boolean A04(JSONArray jSONArray, int r3) {
                return jSONArray.optString(r3) != null;
            }

            @Override // com.facebook.ads.redexgen.X.R4
            public final boolean A05(JSONArray jSONArray, JSONArray jSONArray2, int r15) {
                return jSONArray.optString(r15).equals(jSONArray2.optString(r15));
            }

            @Override // com.facebook.ads.redexgen.X.R4
            public final boolean A06(JSONObject jSONObject, String str) {
                return jSONObject.optString(str) != null;
            }

            @Override // com.facebook.ads.redexgen.X.R4
            public final boolean A07(JSONObject jSONObject, JSONObject jSONObject2, String str) {
                return jSONObject.optString(str).equals(jSONObject2.optString(str));
            }
        };
        A08 = r14;
        A02 = new R4[]{r4, r5, r6, r9, r13, r14};
    }

    public R4(String str, int r2) {
        super(str, r2);
    }

    public static R4 A00(JSONArray jSONArray, int r8) {
        for (R4 type : values()) {
            if (A01[1].charAt(14) != '2') {
                throw new RuntimeException();
            }
            A01[4] = "PUsgFaltT51mxPXWqnHKjq6lqfkoVDea";
            if (type.A04(jSONArray, r8)) {
                return type;
            }
        }
        throw new AssertionError(A02(33, 31, 68));
    }

    public static R4 A01(JSONObject jSONObject, String str) {
        for (R4 r4 : values()) {
            boolean zA06 = r4.A06(jSONObject, str);
            if (A01[5].length() != 9) {
                throw new RuntimeException();
            }
            A01[6] = "GmRRmI3tzaTgoS0GQtjO0";
            if (zA06) {
                return r4;
            }
        }
        throw new AssertionError(A02(33, 31, 68));
    }

    public static R4 valueOf(String str) {
        return (R4) Enum.valueOf(R4.class, str);
    }

    public static R4[] values() {
        return (R4[]) A02.clone();
    }
}
