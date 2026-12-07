package com.facebook.ads.redexgen.X;

import java.util.ArrayList;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class A1 {
    public static String[] A06 = {"rmgpPCWB7BYHQ3azE8yCiRChgWLX4K1O", "ESYL8WQp59BjyyK9DI9xkUBJ1yOk4QLd", "YweXfGig2PVNilG2mJZlv3ovQAOkP8UY", "CAftEyLXQvcAYYqOnK17yfwScyM6Y9GQ", "5ZUx", "CHSAxwc6W9B6bhcUywJKjVUar2kzl0Sb", "G9dVYOs473", "8VVZpCzafohaQpJb3SOOvVZNRfYg5osa"};
    public A2 A01;
    public A2 A02;
    public boolean A03;
    public final ArrayList<A2> A05 = new ArrayList<>();
    public final C02309x A04 = new C02309x();
    public AbstractC02329z A00 = AbstractC02329z.A01;

    private A2 A00(A2 a2, AbstractC02329z abstractC02329z) {
        if (abstractC02329z.A0E() || this.A00.A0E()) {
            return a2;
        }
        AbstractC02329z abstractC02329z2 = this.A00;
        int r3 = a2.A01.A02;
        if (A06[5].charAt(2) == 'm') {
            throw new RuntimeException();
        }
        A06[3] = "6Z7kXvoTE0GMRlV8X7ahHWF28Ir1JA8U";
        Object uid = abstractC02329z2.A0A(r3, this.A04, true).A03;
        int newPeriodIndex = abstractC02329z.A04(uid);
        if (newPeriodIndex == -1) {
            return a2;
        }
        int newWindowIndex = abstractC02329z.A09(newPeriodIndex, this.A04).A00;
        return new A2(newWindowIndex, a2.A01.A00(newPeriodIndex));
    }

    private void A02() {
        if (!this.A05.isEmpty()) {
            this.A01 = this.A05.get(0);
        }
    }

    public final A2 A03() {
        return this.A01;
    }

    public final A2 A04() {
        if (this.A05.isEmpty()) {
            return null;
        }
        ArrayList<A2> arrayList = this.A05;
        int size = arrayList.size() - 1;
        if (A06[3].charAt(28) == 'b') {
            throw new RuntimeException();
        }
        String[] strArr = A06;
        strArr[6] = "IuVtQJyFuB";
        strArr[7] = "VEjGs0KHAo6Qkjlg0Fq6YAYYmbb9RMII";
        return arrayList.get(size);
    }

    public final A2 A05() {
        if (this.A05.isEmpty() || this.A00.A0E() || this.A03) {
            return null;
        }
        return this.A05.get(0);
    }

    public final A2 A06() {
        return this.A02;
    }

    public final EW A07(int r8) {
        EW ew = null;
        AbstractC02329z abstractC02329z = this.A00;
        if (abstractC02329z != null) {
            int r5 = abstractC02329z.A00();
            for (int periodIndex = 0; periodIndex < this.A05.size(); periodIndex++) {
                A2 mediaPeriod = this.A05.get(periodIndex);
                EW match = mediaPeriod.A01;
                int i = match.A02;
                if (i < r5 && this.A00.A09(i, this.A04).A00 == r8) {
                    if (ew != null) {
                        return null;
                    }
                    ew = mediaPeriod.A01;
                }
            }
        }
        return ew;
    }

    public final void A08() {
        this.A03 = false;
        A02();
    }

    public final void A09() {
        this.A03 = true;
    }

    public final void A0A(int r1) {
        A02();
    }

    public final void A0B(int r3, EW ew) {
        this.A05.add(new A2(r3, ew));
        if (this.A05.size() == 1 && !this.A00.A0E()) {
            A02();
        }
    }

    public final void A0C(int r3, EW ew) {
        A2 mediaPeriod;
        A2 a2 = new A2(r3, ew);
        this.A05.remove(a2);
        A2 mediaPeriod2 = this.A02;
        if (a2.equals(mediaPeriod2)) {
            if (this.A05.isEmpty()) {
                mediaPeriod = null;
            } else {
                A2 mediaPeriod3 = this.A05.get(0);
                mediaPeriod = mediaPeriod3;
            }
            this.A02 = mediaPeriod;
        }
    }

    public final void A0D(int r2, EW ew) {
        this.A02 = new A2(r2, ew);
    }

    public final void A0E(AbstractC02329z abstractC02329z) {
        for (int r2 = 0; r2 < i; r2++) {
            ArrayList<A2> arrayList = this.A05;
            arrayList.set(r2, A00(arrayList.get(r2), abstractC02329z));
        }
        A2 a2 = this.A02;
        if (a2 != null) {
            this.A02 = A00(a2, abstractC02329z);
        }
        this.A00 = abstractC02329z;
        A02();
    }

    public final boolean A0F() {
        return this.A03;
    }
}
