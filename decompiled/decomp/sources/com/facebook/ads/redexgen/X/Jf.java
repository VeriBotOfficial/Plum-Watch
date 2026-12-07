package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class Jf {
    public static Map<String, Long> A00;
    public static Map<String, Long> A01;
    public static Map<String, String> A02;
    public static boolean A03;
    public static byte[] A04;
    public static String[] A05 = {"WcKxqk7L6BbuUQ1o7qmtmX6WSmYBceUW", "BgR1wHMut0LLHWxcn1vNnqjOmnDpA7yk", "nofrFHfyJT7pmG0QketyEOeNZ4PDBNqx", "tJ6rTzDc1vJYhzSuFM6hiX1fKi0tAXSV", "zeDIr51bIn8XcOdXOM6dVjfvh9EOKJZZ", "x4ZdmXYSSnH60B6WOaypztUTceO04NF4", "XXJyOaEVU", "eLFDRkAKNxNhqN4Dib4JBju5Hz9f2MYZ"};

    public static String A01(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 64);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A04 = new byte[]{-35, 43, -14, -35, 43, -14, -35, 28, -14, -35, 28, -14, -35, 28, -25, -21, -23, 24, 26, -28, 25, 24, -20, 10, 0, 5, -2, -73, 3, -8, 10, 11, -73, -8, -5, -73, 9, -4, 10, 7, 6, 5, 10, -4, 5, 3, 18, -22, -1, 17, 18, -16, 3, 17, 14, 13, 12, 17, 3};
    }

    static {
        A04();
        A01 = new ConcurrentHashMap();
        A00 = new ConcurrentHashMap();
        A02 = new ConcurrentHashMap();
        A03 = false;
    }

    public static long A00(String str, JL jl) {
        if (A01.containsKey(str)) {
            return A01.get(str).longValue();
        }
        switch (C0441Je.A00[jl.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                return 15000L;
            default:
                return -1000L;
        }
    }

    public static String A02(C0442Jg c0442Jg) {
        JU.A05(A01(44, 15, 94), A01(22, 22, 87), A01(14, 8, 116));
        return A02.get(A03(c0442Jg));
    }

    public static String A03(C0442Jg c0442Jg) {
        Locale locale = Locale.US;
        Object[] objArr = new Object[5];
        objArr[0] = c0442Jg.A07();
        objArr[1] = c0442Jg.A05();
        objArr[2] = Integer.valueOf(c0442Jg.A06() == null ? 0 : c0442Jg.A06().A00());
        objArr[3] = Integer.valueOf(c0442Jg.A06() != null ? c0442Jg.A06().A01() : 0);
        objArr[4] = Integer.valueOf(c0442Jg.A04());
        return String.format(locale, A01(0, 14, 120), objArr);
    }

    public static void A05(long j, C0442Jg c0442Jg) {
        A01.put(A03(c0442Jg), Long.valueOf(j));
    }

    public static void A06(C0442Jg c0442Jg) {
        A00.put(A03(c0442Jg), Long.valueOf(System.currentTimeMillis()));
    }

    public static void A07(String str, C0442Jg c0442Jg) {
        A02.put(A03(c0442Jg), str);
    }

    public static boolean A08(C0442Jg c0442Jg) {
        if (A03) {
            return false;
        }
        String strA03 = A03(c0442Jg);
        if (!A00.containsKey(strA03)) {
            return false;
        }
        Long l = A00.get(strA03);
        if (A05[3].charAt(17) != 'M') {
            throw new RuntimeException();
        }
        A05[6] = "HNdF4hlEpt9Mz";
        return System.currentTimeMillis() - l.longValue() < A00(strA03, c0442Jg.A05());
    }
}
