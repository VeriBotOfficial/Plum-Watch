package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0774Wu extends AbstractC0268Bo {
    public static byte[] A01;
    public static String[] A02 = {"lkUmj0P9ANZweJy", "AYR", "2bCiSP20yUx8Jjv69HyX94pfkMFX1Tn5", "GuptQSCxLEDTiFK9bPX0ljmbSmBcx9xx", "QILfBos", "yeLNYaj", "n8HrTtIUehfoTgx", "xV0sp6lxPyztL8QZzt7llBh4QSI4V12v"};
    public long A00;

    public static String A04(int r4, int r5, int r6) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, r4, r4 + r5);
        for (int r7 = 0; r7 < bArrCopyOfRange.length; r7++) {
            byte b = (byte) ((bArrCopyOfRange[r7] - r6) - 31);
            String[] strArr = A02;
            if (strArr[3].charAt(7) != strArr[7].charAt(7)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[3] = "WF1W4nbxyUcfRBlDsHDD1CgmrC98ElX3";
            strArr2[7] = "aIs3tFZxis4srcfFD6vTbXobqrKXyR4d";
            bArrCopyOfRange[r7] = b;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0A() {
        A01 = new byte[]{-40, -23, -26, -43, -24, -35, -29, -30, 5, 4, -29, -5, 10, -9, -38, -9, 10, -9};
    }

    static {
        A0A();
    }

    public C0774Wu() {
        super(null);
        this.A00 = -9223372036854775807L;
    }

    public static int A00(C0394Hh c0394Hh) {
        return c0394Hh.A0E();
    }

    public static Boolean A01(C0394Hh c0394Hh) {
        return Boolean.valueOf(c0394Hh.A0E() == 1);
    }

    public static Double A02(C0394Hh c0394Hh) {
        return Double.valueOf(Double.longBitsToDouble(c0394Hh.A0L()));
    }

    public static Object A03(C0394Hh c0394Hh, int r3) {
        switch (r3) {
            case 0:
                return A02(c0394Hh);
            case 1:
                return A01(c0394Hh);
            case 2:
                return A05(c0394Hh);
            case 3:
                return A09(c0394Hh);
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            default:
                String[] strArr = A02;
                if (strArr[3].charAt(7) == strArr[7].charAt(7)) {
                    A02[2] = "Zl5TZ6M60aHBYOe9FM2F5W6f579JKUNd";
                    return null;
                }
                break;
            case 8:
                HashMap<String, Object> mapA08 = A08(c0394Hh);
                String[] strArr2 = A02;
                if (strArr2[0].length() == strArr2[6].length()) {
                    String[] strArr3 = A02;
                    strArr3[0] = "AtnlLuJZPUjXwht";
                    strArr3[6] = "kJYayAh32s2xp3N";
                    return mapA08;
                }
                break;
            case 10:
                return A06(c0394Hh);
            case 11:
                return A07(c0394Hh);
        }
        throw new RuntimeException();
    }

    public static String A05(C0394Hh c0394Hh) {
        int r3 = c0394Hh.A0I();
        int r2 = c0394Hh.A06();
        c0394Hh.A0Z(r3);
        return new String(c0394Hh.A00, r2, r3);
    }

    public static ArrayList<Object> A06(C0394Hh c0394Hh) {
        int r3 = c0394Hh.A0H();
        ArrayList<Object> arrayList = new ArrayList<>(r3);
        for (int r1 = 0; r1 < r3; r1++) {
            int count = A00(c0394Hh);
            arrayList.add(A03(c0394Hh, count));
        }
        return arrayList;
    }

    public static Date A07(C0394Hh c0394Hh) {
        Date date = new Date((long) A02(c0394Hh).doubleValue());
        c0394Hh.A0Z(2);
        return date;
    }

    public static HashMap<String, Object> A08(C0394Hh c0394Hh) {
        int r4 = c0394Hh.A0H();
        HashMap<String, Object> map = new HashMap<>(r4);
        for (int i = 0; i < r4; i++) {
            String strA05 = A05(c0394Hh);
            int count = A00(c0394Hh);
            map.put(strA05, A03(c0394Hh, count));
        }
        return map;
    }

    public static HashMap<String, Object> A09(C0394Hh c0394Hh) {
        HashMap<String, Object> map = new HashMap<>();
        while (true) {
            String strA05 = A05(c0394Hh);
            int r1 = A00(c0394Hh);
            if (r1 == 9) {
                return map;
            }
            map.put(strA05, A03(c0394Hh, r1));
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0268Bo
    public final void A0B(C0394Hh c0394Hh, long j) throws C02129d {
        if (A00(c0394Hh) == 2) {
            if (!A04(8, 10, 119).equals(A05(c0394Hh)) || A00(c0394Hh) != 8) {
                return;
            }
            Map<String, Object> metadata = A08(c0394Hh);
            String name = A04(0, 8, 85);
            if (metadata.containsKey(name)) {
                double durationSeconds = ((Double) metadata.get(name)).doubleValue();
                if (durationSeconds > 0.0d) {
                    this.A00 = (long) (1000000.0d * durationSeconds);
                    return;
                }
                return;
            }
            return;
        }
        throw new C02129d();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0268Bo
    public final boolean A0C(C0394Hh c0394Hh) {
        return true;
    }

    public final long A0D() {
        return this.A00;
    }
}
