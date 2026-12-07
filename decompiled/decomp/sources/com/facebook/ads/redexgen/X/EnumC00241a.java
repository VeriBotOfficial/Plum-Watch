package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'A05' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1a, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class EnumC00241a {
    public static byte[] A01;
    public static final /* synthetic */ EnumC00241a[] A02;
    public static final EnumC00241a A03;
    public static final EnumC00241a A04;
    public static final EnumC00241a A05;
    public final String A00;

    public static String A01(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 32);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{24, 23, 18, 27, 1, 14, 12, 27, 29, 31, 29, 22, 27, 3, 1, 28, 11, 10, 12, 3, 1, 22, 16, 18, 16, 27, 22, 119, 101, 98, 118, 105, 101, 119, 127, 112, 114, 101, 99, 97, 99, 104, 101};
    }

    static {
        A02();
        String strA01 = A01(27, 16, 0);
        EnumC00241a enumC00241a = new EnumC00241a(strA01, 0, strA01);
        A05 = enumC00241a;
        String strA02 = A01(13, 14, 115);
        EnumC00241a enumC00241a2 = new EnumC00241a(strA02, 1, strA02);
        A04 = enumC00241a2;
        String strA03 = A01(0, 13, 126);
        EnumC00241a enumC00241a3 = new EnumC00241a(strA03, 2, strA03);
        A03 = enumC00241a3;
        A02 = new EnumC00241a[]{enumC00241a, enumC00241a2, enumC00241a3};
    }

    public EnumC00241a(String str, int r2, String str2) {
        super(str, r2);
        this.A00 = str2;
    }

    public static EnumC00241a A00(String str) {
        for (EnumC00241a enumC00241a : values()) {
            if (enumC00241a.A00.equalsIgnoreCase(str)) {
                return enumC00241a;
            }
        }
        return A03;
    }

    public static EnumC00241a valueOf(String str) {
        return (EnumC00241a) Enum.valueOf(EnumC00241a.class, str);
    }

    public static EnumC00241a[] values() {
        return (EnumC00241a[]) A02.clone();
    }
}
