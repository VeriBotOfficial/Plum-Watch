package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0q, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC00140q {
    public static byte[] A04;
    public static String[] A05 = {"OqcLT37Xtir4oyEfNmT1h4Rk4YkQZZDY", "Uwe5RI", "pL0dXLjcEL0YvPTfwlaTsWSX1DbaAkE5", "xtw7OOYBvYdKgcW8WzcZrKA0PDZy4bwg", "f918FI", "0rYE8aKdqB5alUcDRGHr7byWf0zxjLED", "HJdrWZ0hD1uhwEG", "W2AWehjS6wPr2mpVEIqcODXDVwSDQEbA"};
    public boolean A00;
    public final YA A01;
    public final AbstractC00150r A02;
    public final C0609Qb A03;

    public static String A00(int r3, int r4, int r5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, r3, r3 + r4);
        for (int r6 = 0; r6 < bArrCopyOfRange.length; r6++) {
            bArrCopyOfRange[r6] = (byte) ((bArrCopyOfRange[r6] - r5) - 37);
            String[] strArr = A05;
            if (strArr[7].charAt(19) == strArr[3].charAt(19)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A05;
            strArr2[5] = "ralyQsFIfJjHchT6ijaCYOn7xcrh9SYP";
            strArr2[0] = "lf1tsTh5P7IODA8hmkOKCVUdKtrYifbk";
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{-126, -90, -87, -85, -98, -84, -84, -94, -88, -89, 89, -91, -88, -96, -96, -98, -99};
    }

    public abstract void A06(Map<String, String> map);

    static {
        A01();
    }

    public AbstractC00140q(YA ya, AbstractC00150r abstractC00150r, C0609Qb c0609Qb) {
        this.A01 = ya;
        this.A02 = abstractC00150r;
        this.A03 = c0609Qb;
    }

    public final void A02() {
        if (this.A00) {
            return;
        }
        AbstractC00150r abstractC00150r = this.A02;
        if (abstractC00150r != null) {
            abstractC00150r.A00();
        }
        Map<String, String> extraData = new NL().A03(this.A03).A05();
        A06(extraData);
        this.A00 = true;
        Ki.A02(this.A01, A00(0, 17, 20));
        AbstractC00150r abstractC00150r2 = this.A02;
    }
}
