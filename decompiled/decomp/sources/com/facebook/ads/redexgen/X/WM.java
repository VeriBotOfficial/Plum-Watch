package com.facebook.ads.redexgen.X;

import android.util.SparseArray;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WM implements InterfaceC0287Ct {
    public static byte[] A02;
    public static String[] A03 = {"W3zpeZwD9Fi1kBaR", "uMdULlbYt84VxY86rM0TiEJbhaqKcXZ1", "Usin4k2UYlEJmIUoIPMyl4MixoDpG9ii", "hBZpg4XSGRsBFeFqV0aqL6EoVOREEldE", "UimonN4w5kzXtUMO8SJw69s6gFNeuD2Z", "uuKAqm4Yer5CcRyJ", "zRTcmdaM3Tn4RRVoPrSr5tVrwuK6PMWw", "taTU185R1PVUiY2ntZzDAqagtcVNoAEE"};
    public final int A00;
    public final List<Format> A01;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private C0284Cp A00(C0286Cs c0286Cs) {
        String strA01;
        int r14;
        if (A03(32)) {
            return new C0284Cp(this.A01);
        }
        C0394Hh c0394Hh = new C0394Hh(c0286Cs.A03);
        List<Format> arrayList = this.A01;
        while (c0394Hh.A04() > 0) {
            int r1 = c0394Hh.A0E();
            int r6 = c0394Hh.A06() + c0394Hh.A0E();
            if (r1 == 134) {
                arrayList = new ArrayList<>();
                int r4 = c0394Hh.A0E() & 31;
                for (int r3 = 0; r3 < r4; r3++) {
                    String strA0S = c0394Hh.A0S(3);
                    int r8 = c0394Hh.A0E();
                    if ((r8 & 128) != 0) {
                        strA01 = A01(19, 19, 101);
                        r14 = r8 & 63;
                    } else {
                        strA01 = A01(0, 19, 66);
                        r14 = 1;
                    }
                    arrayList.add(Format.A08(null, strA01, null, -1, 0, strA0S, r14, null));
                    c0394Hh.A0Z(2);
                }
            }
            c0394Hh.A0Y(r6);
        }
        return new C0284Cp(arrayList);
    }

    public static String A01(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 51);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{16, 1, 1, 29, 24, 18, 16, 5, 24, 30, 31, 94, 18, 20, 16, 92, 71, 65, 73, 55, 38, 38, 58, 63, 53, 55, 34, 63, 57, 56, 121, 53, 51, 55, 123, 97, 102, 110};
    }

    static {
        A02();
    }

    public WM() {
        this(0);
    }

    public WM(int r2) {
        this(r2, Collections.emptyList());
    }

    public WM(int r5, List<Format> list) {
        this.A00 = r5;
        if (!A03(32) && list.isEmpty()) {
            list = Collections.singletonList(Format.A00(null, A01(0, 19, 66), 0, null));
        }
        this.A01 = list;
    }

    private boolean A03(int r2) {
        return (this.A00 & r2) != 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0287Ct
    public final SparseArray<InterfaceC0289Cv> A4a() {
        return new SparseArray<>();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0287Ct
    public final InterfaceC0289Cv A4f(int r6, C0286Cs c0286Cs) {
        switch (r6) {
            case 2:
                return new WD(new WJ());
            case 3:
            case 4:
                return new WD(new WE(c0286Cs.A01));
            case 15:
                if (A03(2)) {
                    return null;
                }
                return new WD(new WN(false, c0286Cs.A01));
            case 17:
                boolean zA03 = A03(2);
                String[] strArr = A03;
                if (strArr[4].charAt(2) == strArr[3].charAt(2)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A03;
                strArr2[2] = "Zsc3HcoanD4hgKlowrimr1mcCeCJ4aqm";
                strArr2[6] = "fbfbpCk06enibsJo0cAFVF7ae3oKLvDz";
                if (zA03) {
                    return null;
                }
                return new WD(new WF(c0286Cs.A01));
            case 21:
                return new WD(new WG());
            case 27:
                boolean zA04 = A03(4);
                String[] strArr3 = A03;
                if (strArr3[7].charAt(13) != strArr3[1].charAt(13)) {
                    throw new RuntimeException();
                }
                String[] strArr4 = A03;
                strArr4[2] = "MnHqmUaQQZIE89AoLzdx0BMakHNAXRZh";
                strArr4[6] = "UBVzW5fdc0gZ9W3oa8if0wBLwl14wyCB";
                if (zA04) {
                    return null;
                }
                return new WD(new WI(A00(c0286Cs), A03(1), A03(8)));
            case 36:
                return new WD(new WH(A00(c0286Cs)));
            case 89:
                return new WD(new WK(c0286Cs.A02));
            case 129:
            case 135:
                return new WD(new WQ(c0286Cs.A01));
            case 130:
            case 138:
                return new WD(new WL(c0286Cs.A01));
            case 134:
                if (A03(16)) {
                    return null;
                }
                return new WA(new W9());
            default:
                return null;
        }
    }
}
