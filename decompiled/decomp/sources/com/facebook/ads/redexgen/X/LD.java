package com.facebook.ads.redexgen.X;

import android.content.Context;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class LD {
    public static byte[] A00;
    public static final Pattern A01;

    public static String A02(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 124);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A00 = new byte[]{89, 45, 2, 90, 16, 5, 45, 2, 90, 42, 16, 92, 11, 95, 44, 90, 88, 42, 48, 92, 43, 44, 95, 91, 120, 78, 73, 73, 94, 85, 79, 27, 72, 79, 90, 88, 80, 27, 79, 73, 90, 88, 94, 33, 45, 47, 108, 36, 35, 33, 39, 32, 45, 45, 41, 108, 35, 38, 49};
    }

    static {
        A07();
        A01 = Pattern.compile(A02(0, 24, 13));
    }

    public static String A00() {
        return A06(new Exception(A02(24, 19, 71)), -1, -1, false);
    }

    public static String A01(int r4) {
        if (r4 <= 0) {
            return null;
        }
        float rate = new Random().nextFloat();
        if (rate >= 1.0f / r4) {
            return null;
        }
        return A00();
    }

    public static String A03(Context context, Throwable th) {
        int r2 = IP.A0I(context);
        int maxStacktraceLines = IP.A02(context);
        return A06(th, r2, maxStacktraceLines, IP.A1H(context));
    }

    public static String A04(String str) {
        Matcher matcher = A01.matcher(str);
        if (matcher.matches()) {
            return matcher.group(1);
        }
        return str;
    }

    public static String A06(Throwable th, int r6, int r7, boolean z) {
        String strA02 = A02(0, 0, 122);
        if (th == null) {
            return strA02;
        }
        try {
            C0706Ty c0706Ty = new C0706Ty();
            LB c0705Tx = c0706Ty;
            if (r7 >= 0) {
                c0705Tx = new C0704Tw(c0705Tx, r7);
            }
            if (r6 >= 0) {
                c0705Tx = new C0703Tv(c0705Tx, r6, r6);
            }
            if (z) {
                c0705Tx = new C0705Tx(c0705Tx);
            }
            LB input = new C0707Tz(c0706Ty, 1, c0705Tx);
            th.printStackTrace(new PrintWriter(new LC(input)));
            input.flush();
            return c0706Ty.toString();
        } catch (Exception unused) {
            return strA02;
        }
    }

    public static boolean A08(LA la) {
        String middle = la.A02();
        if (middle == null) {
            return false;
        }
        if (A0A(middle)) {
            return true;
        }
        Iterator<String> it = la.A01().iterator();
        while (it.hasNext()) {
            if (A0A(it.next())) {
                return true;
            }
        }
        Iterator<String> it2 = la.A00().iterator();
        while (it2.hasNext()) {
            if (A0A(it2.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean A0A(String str) {
        return str.contains(A02(43, 16, 62));
    }
}
