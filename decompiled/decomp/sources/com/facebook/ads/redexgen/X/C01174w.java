package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4w, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C01174w {
    public static String[] A05 = {"IS69BmVCyt3r7rCL06vW", "i2lfi3JYyaWanuhNA9EoVixSZwQkBGPJ", "IP2snh2DbdtJP84nmUNUnat", "M7qM02aMAAjP0VsgCoHzcI67snq6Xoz6", "g2Y2aWNGMjfm3AzRUQfTQ", "z59QBS9AE5GFtdBn17xV89BNaNN5ntVX", "icRlwMXc031dCVyQa9g0z", "JdVLDxEugZkBcdzJI35N90WET0E7DRJI"};
    public int A00 = 0;
    public int A01;
    public int A02;
    public int A03;
    public int A04;

    private final int A00(int r2, int r3) {
        if (r2 > r3) {
            return 1;
        }
        if (r2 == r3) {
            return 2;
        }
        return 4;
    }

    public final void A01() {
        this.A00 = 0;
    }

    public final void A02(int r2) {
        this.A00 |= r2;
    }

    public final void A03(int r1, int r2, int r3, int r4) {
        this.A04 = r1;
        this.A03 = r2;
        this.A02 = r3;
        this.A01 = r4;
    }

    public final boolean A04() {
        int r2 = this.A00;
        if ((r2 & 7) != 0 && (r2 & (A00(this.A02, this.A04) << 0)) == 0) {
            return false;
        }
        int r3 = this.A00;
        int r4 = r3 & 112;
        String[] strArr = A05;
        if (strArr[5].charAt(13) != strArr[7].charAt(13)) {
            throw new RuntimeException();
        }
        A05[0] = "xw0gZhFc6GA1WyK2bJob";
        if (r4 != 0 && (r3 & (A00(this.A02, this.A03) << 4)) == 0) {
            return false;
        }
        int r5 = this.A00;
        if ((r5 & 1792) != 0 && (r5 & (A00(this.A01, this.A04) << 8)) == 0) {
            return false;
        }
        int r6 = this.A00;
        return (r6 & 28672) == 0 || (r6 & (A00(this.A01, this.A03) << 12)) != 0;
    }
}
