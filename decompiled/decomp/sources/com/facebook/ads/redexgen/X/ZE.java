package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class ZE implements C4K {
    public static byte[] A08;
    public static String[] A09 = {"X1JWoRd1RTsi5LXg3YfkE890Z0SkAp6s", "8cHG76lMVFwKxBGRg2kgut24eHhxfbd", "G9TzZa55JFGh4eGgvGtqHGY1m3qrW6LM", "T7A4lgHZzGr7V1uQcw7LfDSO4lerGRH7", "wT7nveBXif1G6UL4LkiEJi9kfhK", "XR1Jqmc9zxsTs7lfyBsyi3NvUHLKhP3K", "pVA6ZWYUVwE4UScIoRBBosOqE3FsfWwK", "nWmw"};
    public int A00;
    public InterfaceC00612n<C00943x> A01;
    public final InterfaceC00933w A02;
    public final C4L A03;
    public final Runnable A04;
    public final ArrayList<C00943x> A05;
    public final ArrayList<C00943x> A06;
    public final boolean A07;

    public static String A02(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 66);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A08 = new byte[]{-100, -75, -78, -75, -74, -66, -75, 103, -68, -73, -85, -88, -69, -84, 103, -74, -73, 103, -69, -64, -73, -84, 103, -83, -74, -71, 103, -44, -45, -47, -34, -123, -41, -54, -46, -44, -37, -54, -123, -58, -45, -55, -123, -38, -43, -55, -58, -39, -54, -123, -44, -43, -40, -123, -56, -58, -45, -123, -57, -54, -123, -55, -50, -40, -43, -58, -39, -56, -51, -54, -55, -123, -50, -45, -123, -53, -50, -41, -40, -39, -123, -43, -58, -40, -40, -24, -23, -103, -20, -31, -24, -18, -27, -35, -103, -37, -34, -103, -21, -34, -26, -24, -17, -34, -103, -24, -21, -103, -18, -23, -35, -38, -19, -34, -89, 30, 19, 26, 32, 23, 15, -53, 25, 26, 31, -53, 15, 20, 30, 27, 12, 31, 14, 19, -53, 12, 15, 15, -53, 26, 29, -53, 24, 26, 33, 16, -53, 17, 26, 29, -53, 27, 29, 16, -53, 23, 12, 36, 26, 32, 31};
    }

    static {
        A03();
    }

    public ZE(InterfaceC00933w interfaceC00933w) {
        this(interfaceC00933w, false);
    }

    public ZE(InterfaceC00933w interfaceC00933w, boolean z) {
        this.A01 = new ZU(30);
        this.A05 = new ArrayList<>();
        this.A06 = new ArrayList<>();
        this.A00 = 0;
        this.A02 = interfaceC00933w;
        this.A07 = z;
        this.A03 = new C4L(this);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00d1  */
    private int A00(int r7, int r8) {
        int r4;
        int count;
        int count2 = this.A06.size();
        for (int r3 = count2 - 1; r3 >= 0; r3--) {
            C00943x c00943x = this.A06.get(r3);
            int count3 = c00943x.A00;
            if (count3 == 8) {
                int r5 = c00943x.A02;
                int count4 = c00943x.A01;
                if (r5 < count4) {
                    r4 = c00943x.A02;
                    count = c00943x.A01;
                } else {
                    r4 = c00943x.A01;
                    count = c00943x.A02;
                }
                if (r7 >= r4 && r7 <= count) {
                    int count5 = c00943x.A02;
                    if (r4 == count5) {
                        if (r8 == 1) {
                            int count6 = c00943x.A01;
                            c00943x.A01 = count6 + 1;
                        } else if (r8 == 2) {
                            int count7 = c00943x.A01;
                            c00943x.A01 = count7 - 1;
                        }
                        r7++;
                    } else {
                        if (r8 == 1) {
                            int count8 = c00943x.A02;
                            c00943x.A02 = count8 + 1;
                        } else if (r8 == 2) {
                            int count9 = c00943x.A02;
                            c00943x.A02 = count9 - 1;
                        }
                        r7--;
                    }
                } else {
                    int count10 = c00943x.A02;
                    if (r7 < count10) {
                        if (r8 == 1) {
                            int count11 = c00943x.A02;
                            c00943x.A02 = count11 + 1;
                            int count12 = c00943x.A01;
                            c00943x.A01 = count12 + 1;
                        } else if (r8 == 2) {
                            int count13 = c00943x.A02;
                            c00943x.A02 = count13 - 1;
                            int count14 = c00943x.A01;
                            c00943x.A01 = count14 - 1;
                        }
                    }
                }
            } else {
                int count15 = c00943x.A02;
                if (count15 <= r7) {
                    int count16 = c00943x.A00;
                    if (count16 == 1) {
                        int r6 = c00943x.A01;
                        int i = A09[7].length();
                        if (i != 4) {
                            throw new RuntimeException();
                        }
                        A09[7] = "N0sU";
                        r7 -= r6;
                    } else {
                        int count17 = c00943x.A00;
                        if (count17 == 2) {
                            int count18 = c00943x.A01;
                            r7 += count18;
                        }
                    }
                } else if (r8 == 1) {
                    int count19 = c00943x.A02;
                    c00943x.A02 = count19 + 1;
                } else if (r8 == 2) {
                    int count20 = c00943x.A02;
                    c00943x.A02 = count20 - 1;
                }
            }
        }
        for (int size = this.A06.size() - 1; size >= 0; size--) {
            C00943x c00943x2 = this.A06.get(size);
            int count21 = c00943x2.A00;
            if (count21 == 8) {
                int i2 = c00943x2.A01;
                int count22 = c00943x2.A02;
                if (i2 != count22) {
                    int count23 = c00943x2.A01;
                    if (count23 < 0) {
                        this.A06.remove(size);
                        AEJ(c00943x2);
                    }
                } else {
                    this.A06.remove(size);
                    AEJ(c00943x2);
                }
            } else {
                int count24 = c00943x2.A01;
                if (count24 <= 0) {
                    this.A06.remove(size);
                    AEJ(c00943x2);
                }
            }
        }
        return r7;
    }

    private final int A01(int r8, int r9) {
        int size = this.A06.size();
        while (r9 < size) {
            C00943x c00943x = this.A06.get(r9);
            int i = c00943x.A00;
            if (i == 8) {
                int count = c00943x.A02;
                if (count == r8) {
                    r8 = c00943x.A01;
                } else {
                    int count2 = c00943x.A02;
                    if (count2 < r8) {
                        r8--;
                    }
                    int count3 = c00943x.A01;
                    if (count3 <= r8) {
                        r8++;
                    }
                }
            } else {
                int count4 = c00943x.A02;
                if (count4 <= r8) {
                    int i2 = c00943x.A00;
                    if (i2 == 2) {
                        int i3 = c00943x.A02;
                        int count5 = c00943x.A01;
                        if (r8 < i3 + count5) {
                            return -1;
                        }
                        int count6 = c00943x.A01;
                        r8 -= count6;
                    } else {
                        int r4 = c00943x.A00;
                        String[] strArr = A09;
                        String str = strArr[6];
                        String str2 = strArr[5];
                        int i4 = str.charAt(31);
                        int count7 = str2.charAt(31);
                        if (i4 != count7) {
                            throw new RuntimeException();
                        }
                        A09[1] = "6d2Cvy1MfGwOem3AHh21iiz4RwVuOhP";
                        if (r4 == 1) {
                            int count8 = c00943x.A01;
                            r8 += count8;
                        }
                    }
                } else {
                    continue;
                }
            }
            r9++;
        }
        return r8;
    }

    private void A04(C00943x c00943x) {
        A09(c00943x);
    }

    private void A05(C00943x c00943x) {
        A09(c00943x);
    }

    private void A06(C00943x c00943x) {
        int r8 = c00943x.A02;
        int r7 = 0;
        int r9 = c00943x.A02;
        int tmpStart = c00943x.A01;
        int r10 = r9 + tmpStart;
        byte b = -1;
        int r5 = c00943x.A02;
        while (r5 < r10) {
            int tmpEnd = 0;
            if (this.A02.A5e(r5) != null || A0C(r5)) {
                if (b == 0) {
                    A08(AAI(2, r8, r7, null));
                    tmpEnd = 1;
                }
                b = 1;
            } else {
                if (b == 1) {
                    A09(AAI(2, r8, r7, null));
                    tmpEnd = 1;
                }
                b = 0;
            }
            if (tmpEnd != 0) {
                r5 -= r7;
                r10 -= r7;
                r7 = 1;
            } else {
                r7++;
            }
            r5++;
        }
        int tmpStart2 = c00943x.A01;
        if (r7 != tmpStart2) {
            AEJ(c00943x);
            c00943x = AAI(2, r8, r7, null);
        }
        if (b == 0) {
            A08(c00943x);
        } else {
            A09(c00943x);
        }
    }

    private void A07(C00943x c00943x) {
        int r6 = c00943x.A02;
        int r5 = 0;
        int r4 = c00943x.A02;
        int tmpStart = c00943x.A01;
        int position = r4 + tmpStart;
        byte b = -1;
        int type = c00943x.A02;
        while (true) {
            String[] strArr = A09;
            String str = strArr[6];
            String str2 = strArr[5];
            int tmpCount = str.charAt(31);
            int tmpStart2 = str2.charAt(31);
            if (tmpCount != tmpStart2) {
                throw new RuntimeException();
            }
            A09[0] = "QVMb2fRXyzWHiAZPpRD1aZXDVthvAAWC";
            if (type < position) {
                if (this.A02.A5e(type) != null || A0C(type)) {
                    if (b == 0) {
                        A08(AAI(4, r6, r5, c00943x.A03));
                        r5 = 0;
                        r6 = type;
                    }
                    b = 1;
                } else {
                    if (b == 1) {
                        A09(AAI(4, r6, r5, c00943x.A03));
                        r5 = 0;
                        r6 = type;
                    }
                    b = 0;
                }
                r5++;
                type++;
            } else {
                int tmpStart3 = c00943x.A01;
                if (r5 != tmpStart3) {
                    Object obj = c00943x.A03;
                    AEJ(c00943x);
                    c00943x = AAI(4, r6, r5, obj);
                }
                if (b == 0) {
                    A08(c00943x);
                    return;
                } else {
                    A09(c00943x);
                    return;
                }
            }
        }
    }

    private void A08(C00943x c00943x) {
        int r8;
        if (c00943x.A00 != 1) {
            int r3 = c00943x.A00;
            if (A09[4].length() == 28) {
                throw new RuntimeException();
            }
            A09[7] = "fuh7";
            if (r3 != 8) {
                int offsetPositionForPartial = A00(c00943x.A02, c00943x.A00);
                int tmpCnt = 1;
                int positionMultiplier = c00943x.A02;
                int tmpStart = c00943x.A00;
                switch (tmpStart) {
                    case 2:
                        r8 = 0;
                        break;
                    case 3:
                    default:
                        throw new IllegalArgumentException(A02(85, 30, 55) + c00943x);
                    case 4:
                        r8 = 1;
                        break;
                }
                for (int p = 1; p < tmpStart; p++) {
                    int tmpStart2 = r8 * p;
                    int r1 = c00943x.A02 + tmpStart2;
                    int tmpStart3 = c00943x.A00;
                    int r7 = A00(r1, tmpStart3);
                    int pos = 0;
                    int tmpStart4 = c00943x.A00;
                    switch (tmpStart4) {
                        case 2:
                            pos = r7 == offsetPositionForPartial ? 1 : 0;
                            break;
                        case 4:
                            int tmpStart5 = offsetPositionForPartial + 1;
                            pos = r7 == tmpStart5 ? 1 : 0;
                            break;
                    }
                    if (pos != 0) {
                        tmpCnt++;
                    } else {
                        C00943x c00943xAAI = AAI(c00943x.A00, offsetPositionForPartial, tmpCnt, c00943x.A03);
                        A0A(c00943xAAI, positionMultiplier);
                        AEJ(c00943xAAI);
                        if (c00943x.A00 == 4) {
                            positionMultiplier += tmpCnt;
                        }
                        offsetPositionForPartial = r7;
                        String[] strArr = A09;
                        String str = strArr[3];
                        String str2 = strArr[2];
                        int r2 = str.charAt(27);
                        int tmpStart6 = str2.charAt(27);
                        if (r2 != tmpStart6) {
                            tmpCnt = 1;
                        } else {
                            A09[1] = "yo86shE8ew7ry1OmrvVtBHjQ2wHk5Ec";
                            tmpCnt = 1;
                        }
                    }
                }
                Object payload = c00943x.A03;
                AEJ(c00943x);
                if (tmpCnt > 0) {
                    int tmpStart7 = c00943x.A00;
                    C00943x c00943xAAI2 = AAI(tmpStart7, offsetPositionForPartial, tmpCnt, payload);
                    if (A09[7].length() != 4) {
                        throw new RuntimeException();
                    }
                    A09[4] = "6SUXoeHtz7oI0Lc";
                    A0A(c00943xAAI2, positionMultiplier);
                    AEJ(c00943xAAI2);
                    return;
                }
                return;
            }
        }
        throw new IllegalArgumentException(A02(115, 46, 105));
    }

    private void A09(C00943x c00943x) {
        this.A06.add(c00943x);
        switch (c00943x.A00) {
            case 1:
                this.A02.AAJ(c00943x.A02, c00943x.A01);
                return;
            case 2:
                this.A02.AAM(c00943x.A02, c00943x.A01);
                return;
            case 3:
            case 5:
            case 6:
            case 7:
            default:
                throw new IllegalArgumentException(A02(0, 27, 5) + c00943x);
            case 4:
                this.A02.A9z(c00943x.A02, c00943x.A01, c00943x.A03);
                return;
            case 8:
                this.A02.AAK(c00943x.A02, c00943x.A01);
                return;
        }
    }

    private final void A0A(C00943x c00943x, int r5) {
        this.A02.AB4(c00943x);
        switch (c00943x.A00) {
            case 2:
                this.A02.AAL(r5, c00943x.A01);
                return;
            case 3:
            default:
                throw new IllegalArgumentException(A02(27, 58, 35));
            case 4:
                this.A02.A9z(r5, c00943x.A01, c00943x.A03);
                return;
        }
    }

    private final void A0B(List<C00943x> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            AEJ(list.get(i));
        }
        list.clear();
    }

    private boolean A0C(int r9) {
        int size = this.A06.size();
        for (int pos = 0; pos < size; pos++) {
            C00943x c00943x = this.A06.get(pos);
            int i = c00943x.A00;
            if (i == 8) {
                int i2 = c00943x.A01;
                int count = pos + 1;
                if (A01(i2, count) == r9) {
                    return true;
                }
            } else {
                int r7 = c00943x.A00;
                int i3 = A09[4].length();
                if (i3 == 28) {
                    throw new RuntimeException();
                }
                A09[7] = "h3FT";
                if (r7 == 1) {
                    int r2 = c00943x.A02;
                    int count2 = c00943x.A01;
                    int r3 = r2 + count2;
                    for (int i4 = c00943x.A02; i4 < r3; i4++) {
                        int count3 = pos + 1;
                        if (A01(i4, count3) == r9) {
                            return true;
                        }
                    }
                } else {
                    continue;
                }
            }
        }
        return false;
    }

    public final int A0D(int r2) {
        return A01(r2, 0);
    }

    public final int A0E(int r6) {
        int size = this.A05.size();
        for (int r3 = 0; r3 < size; r3++) {
            C00943x op = this.A05.get(r3);
            int size2 = op.A00;
            switch (size2) {
                case 1:
                    int size3 = op.A02;
                    if (size3 <= r6) {
                        int size4 = op.A01;
                        r6 += size4;
                    }
                    break;
                case 2:
                    int size5 = op.A02;
                    if (size5 <= r6) {
                        int i = op.A02;
                        int size6 = op.A01;
                        if (i + size6 > r6) {
                            return -1;
                        }
                        int size7 = op.A01;
                        r6 -= size7;
                    } else {
                        continue;
                    }
                    break;
                case 8:
                    int size8 = op.A02;
                    if (size8 == r6) {
                        r6 = op.A01;
                    } else {
                        int size9 = op.A02;
                        if (size9 < r6) {
                            r6--;
                        }
                        int size10 = op.A01;
                        if (size10 <= r6) {
                            r6++;
                        }
                    }
                    break;
            }
        }
        return r6;
    }

    public final void A0F() {
        int size = this.A06.size();
        for (int r2 = 0; r2 < size; r2++) {
            this.A02.AB6(this.A06.get(r2));
        }
        A0B(this.A06);
        this.A00 = 0;
    }

    public final void A0G() {
        A0F();
        int size = this.A05.size();
        for (int r4 = 0; r4 < size; r4++) {
            C00943x c00943x = this.A05.get(r4);
            int count = c00943x.A00;
            switch (count) {
                case 1:
                    this.A02.AB6(c00943x);
                    InterfaceC00933w interfaceC00933w = this.A02;
                    int i = c00943x.A02;
                    int count2 = c00943x.A01;
                    interfaceC00933w.AAJ(i, count2);
                    break;
                case 2:
                    this.A02.AB6(c00943x);
                    InterfaceC00933w interfaceC00933w2 = this.A02;
                    int i2 = c00943x.A02;
                    int count3 = c00943x.A01;
                    interfaceC00933w2.AAL(i2, count3);
                    break;
                case 4:
                    this.A02.AB6(c00943x);
                    InterfaceC00933w interfaceC00933w3 = this.A02;
                    int r2 = c00943x.A02;
                    int i3 = c00943x.A01;
                    interfaceC00933w3.A9z(r2, i3, c00943x.A03);
                    break;
                case 8:
                    this.A02.AB6(c00943x);
                    InterfaceC00933w interfaceC00933w4 = this.A02;
                    int i4 = c00943x.A02;
                    int count4 = c00943x.A01;
                    interfaceC00933w4.AAK(i4, count4);
                    break;
            }
            Runnable runnable = this.A04;
            if (runnable != null) {
                runnable.run();
            }
        }
        A0B(this.A05);
        this.A00 = 0;
        if (A09[0].charAt(28) != 'A') {
            throw new RuntimeException();
        }
        A09[1] = "6Qpi3zwbHCTXm3nhA4JhLro11ECL3LU";
    }

    public final void A0H() {
        this.A03.A05(this.A05);
        int size = this.A05.size();
        for (int r4 = 0; r4 < size; r4++) {
            C00943x c00943x = this.A05.get(r4);
            int r3 = c00943x.A00;
            String[] strArr = A09;
            String str = strArr[6];
            String str2 = strArr[5];
            int i = str.charAt(31);
            int count = str2.charAt(31);
            if (i != count) {
                throw new RuntimeException();
            }
            A09[1] = "1BDdKJQJlsgxETOK14Gjs1hC7fjbuKK";
            switch (r3) {
                case 1:
                    A04(c00943x);
                    break;
                case 2:
                    A06(c00943x);
                    break;
                case 4:
                    A07(c00943x);
                    break;
                case 8:
                    A05(c00943x);
                    break;
            }
            Runnable runnable = this.A04;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.A05.clear();
    }

    public final void A0I() {
        A0B(this.A05);
        A0B(this.A06);
        this.A00 = 0;
    }

    public final boolean A0J() {
        return this.A05.size() > 0;
    }

    public final boolean A0K() {
        return (this.A06.isEmpty() || this.A05.isEmpty()) ? false : true;
    }

    public final boolean A0L(int r2) {
        return (this.A00 & r2) != 0;
    }

    @Override // com.facebook.ads.redexgen.X.C4K
    public final C00943x AAI(int r2, int r3, int r4, Object obj) {
        C00943x op = this.A01.A2W();
        if (op == null) {
            return new C00943x(r2, r3, r4, obj);
        }
        op.A00 = r2;
        op.A02 = r3;
        op.A01 = r4;
        op.A03 = obj;
        return op;
    }

    @Override // com.facebook.ads.redexgen.X.C4K
    public final void AEJ(C00943x c00943x) {
        if (!this.A07) {
            c00943x.A03 = null;
            this.A01.AER(c00943x);
        }
    }
}
