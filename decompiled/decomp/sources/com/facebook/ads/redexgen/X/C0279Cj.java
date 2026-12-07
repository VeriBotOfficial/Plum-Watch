package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Cj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0279Cj {
    public static String[] A0G = {"pHpyHP8S", "m7Dm6DzF3JrYgJb8r3aBvOiHYZnTgqFt", "HDu7bLu972VfHIygI4M5b4TuY4lqC4yg", "iivH24vaI3kkb3LFmloVx1IOyWVuKza4", "KZ0yf6ou6J0TqVPjqp3i5DSivFyU8bNM", "Pc4fHgH2fAOt1gCYCPntkv807xx", "lUKVzHZS", "o3UNUm1DzZwOBzkgZiuDkjMNM5U"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public C0389Hc A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;

    public C0279Cj() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A00(C0279Cj c0279Cj) {
        if (this.A0F) {
            if (!c0279Cj.A0F || this.A03 != c0279Cj.A03 || this.A07 != c0279Cj.A07 || this.A0C != c0279Cj.A0C) {
                return true;
            }
            boolean z = this.A0B;
            String[] strArr = A0G;
            if (strArr[1].charAt(29) == strArr[4].charAt(29)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0G;
            strArr2[7] = "XDMSMjR4OOJ5qpPgon6YqbblugR";
            strArr2[5] = "5xZUmDJH2T0z2hm3Lt8QCiFJvrf";
            if (z && c0279Cj.A0B && this.A0A != c0279Cj.A0A) {
                return true;
            }
            int r1 = this.A05;
            int r0 = c0279Cj.A05;
            if (r1 != r0 && (r1 == 0 || r0 == 0)) {
                return true;
            }
            if (this.A09.A04 == 0 && c0279Cj.A09.A04 == 0 && (this.A06 != c0279Cj.A06 || this.A02 != c0279Cj.A02)) {
                return true;
            }
            if (this.A09.A04 == 1 && c0279Cj.A09.A04 == 1) {
                int r4 = this.A00;
                if (A0G[2].length() == 32) {
                    String[] strArr3 = A0G;
                    strArr3[7] = "XRlTxrvrNP0CnKRouPcFPiOcqOY";
                    strArr3[5] = "BA8SrIsjDMc450dTESwcliSODCW";
                    if (r4 != c0279Cj.A00) {
                        return true;
                    }
                } else if (r4 != c0279Cj.A00) {
                    return true;
                }
                if (this.A01 != c0279Cj.A01) {
                    return true;
                }
            }
            boolean z2 = this.A0E;
            boolean z3 = c0279Cj.A0E;
            if (z2 != z3) {
                return true;
            }
            if (z2 && z3 && this.A04 != c0279Cj.A04) {
                return true;
            }
        }
        return false;
    }

    public final void A02() {
        this.A0D = false;
        this.A0F = false;
    }

    public final void A03(int r2) {
        this.A08 = r2;
        this.A0D = true;
    }

    public final void A04(C0389Hc c0389Hc, int r3, int r4, int r5, int r6, boolean z, boolean z2, boolean z3, boolean z4, int r11, int r12, int r13, int r14, int r15) {
        this.A09 = c0389Hc;
        this.A05 = r3;
        this.A08 = r4;
        this.A03 = r5;
        this.A07 = r6;
        this.A0C = z;
        this.A0B = z2;
        this.A0A = z3;
        this.A0E = z4;
        this.A04 = r11;
        this.A06 = r12;
        this.A02 = r13;
        this.A00 = r14;
        this.A01 = r15;
        this.A0F = true;
        this.A0D = true;
    }

    public final boolean A05() {
        int r1;
        return this.A0D && ((r1 = this.A08) == 7 || r1 == 2);
    }
}
