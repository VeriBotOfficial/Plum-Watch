package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.trackselection.DefaultTrackSelector$Parameters;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class GF implements Comparable<GF> {
    public static String[] A07 = {"eb8CGYK3prt3t", "dQfQVH0VaiNJA", "r8fXA", "r3rHNRtipUDB7ufPa7P3AvdqyjlNLgla", "2m", "YPC8s", "obzEXxZAmH6P4FrObF", "ImIsZWaiqjX9J"};
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final DefaultTrackSelector$Parameters A06;

    public GF(Format format, DefaultTrackSelector$Parameters defaultTrackSelector$Parameters, int r6) {
        this.A06 = defaultTrackSelector$Parameters;
        this.A05 = C0256Ay.A0H(r6, false) ? 1 : 0;
        this.A03 = C0256Ay.A0K(format, defaultTrackSelector$Parameters.A07) ? 1 : 0;
        this.A02 = (format.A0D & 1) != 0 ? 1 : 0;
        this.A01 = format.A05;
        this.A04 = format.A0C;
        this.A00 = format.A04;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compareTo(GF gf) {
        int r1 = this.A05;
        int r0 = gf.A05;
        if (r1 != r0) {
            return C0256Ay.A01(r1, r0);
        }
        int r2 = this.A03;
        int r3 = gf.A03;
        if (r2 != r3) {
            return C0256Ay.A01(r2, r3);
        }
        int r4 = this.A02;
        int r5 = gf.A02;
        if (r4 != r5) {
            return C0256Ay.A01(r4, r5);
        }
        if (this.A06.A0D) {
            return C0256Ay.A01(gf.A00, this.A00);
        }
        int r6 = this.A05 != 1 ? -1 : 1;
        int r7 = this.A01;
        int resultSign = gf.A01;
        if (r7 != resultSign) {
            int r8 = C0256Ay.A01(r7, resultSign) * r6;
            String[] strArr = A07;
            if (strArr[4].length() == strArr[6].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A07;
            strArr2[7] = "P8pKjaXeFiun6";
            strArr2[0] = "9cxjYqXmdfp1O";
            return r8;
        }
        int r9 = this.A04;
        int resultSign2 = gf.A04;
        return r9 != resultSign2 ? C0256Ay.A01(r9, resultSign2) * r6 : C0256Ay.A01(this.A00, gf.A00) * r6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        GF gf = (GF) obj;
        if (this.A05 == gf.A05 && this.A03 == gf.A03 && this.A02 == gf.A02 && this.A01 == gf.A01) {
            int r3 = this.A04;
            if (A07[3].charAt(10) != 'D') {
                throw new RuntimeException();
            }
            String[] strArr = A07;
            strArr[5] = "D3QBn";
            strArr[2] = "QopBq";
            if (r3 == gf.A04 && this.A00 == gf.A00) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int result = this.A05;
        int r1 = result * 31;
        int result2 = this.A03;
        int result3 = (((r1 + result2) * 31) + this.A02) * 31;
        int result4 = this.A01;
        int result5 = (((result3 + result4) * 31) + this.A04) * 31;
        int result6 = this.A00;
        return result5 + result6;
    }
}
