package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0370Gg {
    public static byte[] A07;
    public final int A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final Uri A04;
    public final String A05;
    public final byte[] A06;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 21);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A07 = new byte[]{-125, 119, 105, -122, -103, -122, 120, -107, -118, -120, -128, -50};
    }

    public C0370Gg(Uri uri, long j, long j2, long j3, String str, int r20) {
        this(uri, null, j, j2, j3, str, r20);
    }

    public C0370Gg(Uri uri, long j, long j2, String str) {
        this(uri, j, j, j2, str, 0);
    }

    public C0370Gg(Uri uri, long j, long j2, String str, int r17) {
        this(uri, j, j, j2, str, r17);
    }

    public C0370Gg(Uri uri, byte[] bArr, long j, long j2, long j3, String str, int r14) {
        boolean z = true;
        HI.A03(j >= 0);
        HI.A03(j2 >= 0);
        if (j3 <= 0 && j3 != -1) {
            z = false;
        }
        HI.A03(z);
        this.A04 = uri;
        this.A06 = bArr;
        this.A01 = j;
        this.A03 = j2;
        this.A02 = j3;
        this.A05 = str;
        this.A00 = r14;
    }

    public final boolean A02(int r2) {
        return (this.A00 & r2) == r2;
    }

    public final String toString() {
        StringBuilder sbAppend = new StringBuilder().append(A00(2, 9, 16)).append(this.A04);
        String strA00 = A00(0, 2, 66);
        return sbAppend.append(strA00).append(Arrays.toString(this.A06)).append(strA00).append(this.A01).append(strA00).append(this.A03).append(strA00).append(this.A02).append(strA00).append(this.A05).append(strA00).append(this.A00).append(A00(11, 1, 92)).toString();
    }
}
