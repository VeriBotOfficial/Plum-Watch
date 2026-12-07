package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9x, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C02309x {
    public static String[] A06 = {"WwB4b7", "9U9mb9jKte7kllJhP3clLvI5b73", "TDqEL0AoY", "4IvfGYKFDovhkqqhRuF", "llxeZdB1AGHDFzy1eOGJjj7vjbGoDyRo", "wyDFlV", "VELYNO0Lyu3d7b6TF4mD3ooMbXgWeIiM", "iuggwru9v4rPlYsWAIf5ZcemLGs"};
    public int A00;
    public long A01;
    public Object A02;
    public Object A03;
    public long A04;
    public F7 A05;

    public final int A00() {
        return this.A05.A00;
    }

    public final int A01(int r2) {
        return this.A05.A04[r2].A00;
    }

    public final int A02(int r2) {
        return this.A05.A04[r2].A00();
    }

    public final int A03(int r2, int r3) {
        return this.A05.A04[r2].A01(r3);
    }

    public final int A04(long j) {
        return this.A05.A00(j);
    }

    public final int A05(long j) {
        return this.A05.A01(j);
    }

    public final long A06() {
        return this.A05.A01;
    }

    public final long A07() {
        return this.A01;
    }

    public final long A08() {
        return C9E.A01(this.A04);
    }

    public final long A09(int r3) {
        return this.A05.A03[r3];
    }

    public final long A0A(int r5, int r6) {
        F5 f5 = this.A05.A04[r5];
        if (f5.A00 == -1) {
            return -9223372036854775807L;
        }
        long[] jArr = f5.A02;
        if (A06[2].length() != 9) {
            throw new RuntimeException();
        }
        A06[2] = "IGBMGqW3m";
        return jArr[r6];
    }

    public final C02309x A0B(Object obj, Object obj2, int r12, long j, long j2) {
        return A0C(obj, obj2, r12, j, j2, F7.A06);
    }

    public final C02309x A0C(Object obj, Object obj2, int r3, long j, long j2, F7 f7) {
        this.A02 = obj;
        this.A03 = obj2;
        this.A00 = r3;
        this.A01 = j;
        this.A04 = j2;
        this.A05 = f7;
        return this;
    }

    public final boolean A0D(int r2) {
        return !this.A05.A04[r2].A02();
    }

    public final boolean A0E(int r4, int r5) {
        F5 f5 = this.A05.A04[r4];
        return (f5.A00 == -1 || f5.A01[r5] == 0) ? false : true;
    }
}
