package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0404Hs {
    public static String[] A07 = {"5DRquCQGg5fv0P6nja7IsOodPXBGhUeG", "CLJKgVN4XJask5diLy7MGSBxba0Pch5a", "wHftqcE0jDwIdOqBDBC3mNx0B5SBQznZ", "ol9v552kFRhJ1T6A32CtEuz", "A1CuUzQu9jwyUqSqJ17msfwDUTn6GREa", "TbNgrGyLzvQfDvkF0WCoqwQu2K", "lR0XC8VxWttqZJTwOmQs4gh4fjIE6f", "2mBuumTUpjmiSXNoBcdi8fBRoWPOanRf"};
    public static final Comparator<C0403Hr> A08 = new C0401Hp();
    public static final Comparator<C0403Hr> A09 = new C0402Hq();
    public int A01;
    public int A02;
    public int A03;
    public final int A04;
    public final C0403Hr[] A06 = new C0403Hr[5];
    public final ArrayList<C0403Hr> A05 = new ArrayList<>();
    public int A00 = -1;

    public C0404Hs(int r2) {
        this.A04 = r2;
    }

    private void A00() {
        if (this.A00 != 1) {
            Collections.sort(this.A05, A08);
            this.A00 = 1;
        }
    }

    private void A01() {
        if (this.A00 != 0) {
            Collections.sort(this.A05, A09);
            this.A00 = 0;
        }
    }

    public final float A02(float f) {
        A01();
        float f2 = this.A03 * f;
        int r3 = 0;
        for (int i = 0; i < this.A05.size(); i++) {
            C0403Hr c0403Hr = this.A05.get(i);
            r3 += c0403Hr.A02;
            float desiredWeight = r3;
            if (desiredWeight >= f2) {
                float desiredWeight2 = c0403Hr.A00;
                return desiredWeight2;
            }
        }
        if (this.A05.isEmpty()) {
            return Float.NaN;
        }
        ArrayList<C0403Hr> arrayList = this.A05;
        int size = arrayList.size();
        int accumulatedWeight = A07[3].length();
        if (accumulatedWeight == 12) {
            throw new RuntimeException();
        }
        A07[3] = "XkLaJBoD11zWycQ";
        float desiredWeight3 = arrayList.get(size - 1).A00;
        return desiredWeight3;
    }

    public final void A03(int r8, float f) {
        C0403Hr oldestSample;
        A00();
        int r0 = this.A02;
        if (r0 > 0) {
            C0403Hr[] c0403HrArr = this.A06;
            int r1 = r0 - 1;
            this.A02 = r1;
            oldestSample = c0403HrArr[r1];
        } else {
            oldestSample = new C0403Hr(null);
        }
        int r2 = this.A01;
        this.A01 = r2 + 1;
        oldestSample.A01 = r2;
        oldestSample.A02 = r8;
        oldestSample.A00 = f;
        this.A05.add(oldestSample);
        this.A03 += r8;
        while (true) {
            int r3 = this.A03;
            int r4 = this.A04;
            if (r3 > r4) {
                int excessWeight = r3 - r4;
                C0403Hr c0403Hr = this.A05.get(0);
                if (c0403Hr.A02 <= excessWeight) {
                    int r5 = this.A03;
                    int r6 = c0403Hr.A02;
                    if (A07[5].length() != 26) {
                        throw new RuntimeException();
                    }
                    A07[6] = "uvvU8EqEwFGMOcNu2z1EziqDegtCkn";
                    this.A03 = r5 - r6;
                    this.A05.remove(0);
                    int r7 = this.A02;
                    if (r7 < 5) {
                        C0403Hr[] c0403HrArr2 = this.A06;
                        this.A02 = r7 + 1;
                        c0403HrArr2[r7] = c0403Hr;
                    }
                } else {
                    c0403Hr.A02 -= excessWeight;
                    this.A03 -= excessWeight;
                }
            } else {
                return;
            }
        }
    }
}
