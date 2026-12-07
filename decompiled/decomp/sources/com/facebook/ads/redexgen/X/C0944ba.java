package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ba, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0944ba {
    public InterfaceC0947bd A00;
    public InterfaceC0945bb A01;
    public C0932bO A02;
    public final InterfaceC0954bk A04;
    public final InterfaceC0946bc A05;
    public final LinkedHashMap<Integer, Runnable> A06 = new LinkedHashMap<>();
    public final InterfaceC0945bb A03 = new C0361Fx(this);

    public C0944ba(InterfaceC0954bk interfaceC0954bk, InterfaceC0946bc interfaceC0946bc) {
        this.A04 = interfaceC0954bk;
        this.A05 = interfaceC0946bc;
    }

    public static C0944ba A01() {
        return new C0944ba(new G1(), null);
    }

    private void A03(AbstractC0948be abstractC0948be, InterfaceC0952bi interfaceC0952bi, InterfaceC0360Fw interfaceC0360Fw) {
        C0932bO c0932bOA00 = C0932bO.A00(abstractC0948be, interfaceC0952bi, interfaceC0360Fw);
        this.A02 = c0932bOA00;
        InterfaceC0947bd interfaceC0947bd = this.A00;
        if (interfaceC0947bd != null) {
            c0932bOA00.A03(interfaceC0947bd);
        }
        this.A02.A04(this.A03);
    }

    public final void A04(View view) {
        C0932bO c0932bO = this.A02;
        if (c0932bO != null && view != null) {
            c0932bO.A01(view);
        }
    }

    public final void A05(View view, C0950bg c0950bg) {
        C0932bO c0932bO = this.A02;
        if (c0932bO != null && view != null && c0950bg != null) {
            c0932bO.A02(view, c0950bg);
        }
    }

    public final void A06(AbstractC0948be abstractC0948be, View view) {
        if (abstractC0948be != null && view != null) {
            C0362Fy c0362Fy = new C0362Fy(view, this.A04);
            final InterfaceC0946bc interfaceC0946bc = this.A05;
            A03(abstractC0948be, c0362Fy, new InterfaceC0360Fw(interfaceC0946bc) { // from class: com.facebook.ads.redexgen.X.3f
                public static byte[] A09;
                public static String[] A0A = {"okBgSYhQGmV0QyU32992deBLR6XrdaZQ", "E", "ZDdZ5rthnspWTI3gzSJHBR7aYCyAxUsq", "EsXM2pc2I6J3hYC1V9OQRTCtALa8wmqB", "DKA0ex9266tXplnV6PUb8C0vdYHWYjG4", "tBgdKBpc94v7LWesC8aTGIaQqZdJYwjy", "iZindrm9v6DBRttH7DMzAa7", "d9237vu9oQoOcpvZwewcjFUDz74P7MIA"};
                public static final String A0B;
                public long A00;
                public InterfaceC0947bd A01;
                public final InterfaceC0946bc A02;
                public final Map<String, C0936bS> A06 = new HashMap();
                public final C0937bT A04 = new C0937bT();
                public final C0937bT A03 = new C0937bT();
                public final List<Rect> A05 = new ArrayList(1);
                public final boolean A08 = false;
                public final boolean A07 = false;

                public static String A02(int r2, int r3, int r4) {
                    byte[] bArrCopyOfRange = Arrays.copyOfRange(A09, r2, r2 + r3);
                    for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
                        bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 91);
                    }
                    return new String(bArrCopyOfRange);
                }

                public static void A03() {
                    A09 = new byte[]{41, 21, 20, 14, 93, 11, 20, 24, 10, 13, 18, 20, 19, 9, 93, 21, 28, 14, 93, 19, 18, 9, 93, 31, 24, 24, 19, 93, 16, 24, 28, 14, 8, 15, 24, 25, 93, 18, 15, 93, 20, 14, 93, 28, 93, 26, 15, 18, 8, 13, 93, 10, 21, 20, 30, 21, 93, 10, 20, 17, 17, 93, 19, 24, 11, 24, 15, 93, 15, 24, 9, 8, 15, 19, 93, 28, 93, 16, 24, 28, 14, 8, 15, 24, 16, 24, 19, 9, 93, 14, 20, 19, 30, 24, 93, 20, 9, 90, 14, 93, 16, 28, 25, 24, 93, 8, 13, 93, 18, 27, 93, 14, 8, 31, 11, 20, 24, 10, 14, 93, 9, 21, 28, 9, 93, 30, 18, 8, 17, 25, 93, 31, 24, 93, 18, 27, 27, 14, 30, 15, 24, 24, 19, 118, 125, 111, 75, 123, 121, 118, 63, 36, 61, 61, 113, 39, 56, 52, 38, 113, 33, 35, 62, 33, 52, 35, 37, 40, 113, 55, 62, 35, 113, 35, 52, 60, 62, 39, 52, 53, 113, 56, 37, 52, 60, 113, 125, 97, 104, 122, 92, 107, 126, 97, 124, 122};
                }

                static {
                    A03();
                    A0B = C00783f.class.getSimpleName();
                }

                {
                    this.A02 = interfaceC0946bc;
                }

                public static Rect A00(C0936bS c0936bS) {
                    if (c0936bS != null && c0936bS.A02.top != Integer.MIN_VALUE && c0936bS.A02.left != Integer.MIN_VALUE) {
                        Rect rect = c0936bS.A02;
                        String[] strArr = A0A;
                        if (strArr[1].length() == strArr[6].length()) {
                            throw new RuntimeException();
                        }
                        String[] strArr2 = A0A;
                        strArr2[1] = "p";
                        strArr2[6] = "Kr6mbDoiLKwWSgNyXDF2oJW";
                        if (rect.right != Integer.MIN_VALUE && c0936bS.A02.bottom != Integer.MIN_VALUE) {
                            return c0936bS.A02;
                        }
                    }
                    throw new IllegalStateException(A02(0, 143, 38));
                }

                private C0936bS A01(C0950bg c0950bg, Rect rect, Rect rect2) {
                    C0936bS c0936bSA03 = this.A06.get(c0950bg.A04);
                    if (this.A04.A06(c0950bg)) {
                        if (c0936bSA03 != null) {
                            c0936bSA03.A01 = EnumC0940bW.A04;
                        } else {
                            c0936bSA03 = C0936bS.A03(this.A00);
                            this.A06.put(c0950bg.A04, c0936bSA03);
                        }
                    }
                    c0936bSA03.A02.set(rect2);
                    c0936bSA03.A03.add(new Rect(rect));
                    return c0936bSA03;
                }

                private void A04(C0937bT c0937bT) {
                    for (C0950bg c0950bg : c0937bT.A01()) {
                        C0936bS c0936bS = this.A06.get(c0950bg.A04);
                        if (c0936bS == null) {
                            if (this.A02 != null) {
                                String str = A02(150, 36, 10) + c0950bg.A04;
                                throw new NullPointerException(A02(186, 10, 85));
                            }
                        } else {
                            c0936bS.A01 = EnumC0940bW.A03;
                            c0936bS.A03.clear();
                            c0950bg.A03(this);
                            if (this.A08) {
                                Map<String, C0936bS> map = this.A06;
                                String[] strArr = A0A;
                                if (strArr[0].charAt(8) == strArr[2].charAt(8)) {
                                    throw new RuntimeException();
                                }
                                String[] strArr2 = A0A;
                                strArr2[0] = "dCpYPRypiVOHB4OlkAqBqk8EySqTLE1k";
                                strArr2[2] = "r3sjB169HJX8vOmMpko73ANLsggTEmi2";
                                map.remove(c0936bS);
                            } else {
                                continue;
                            }
                        }
                    }
                }

                private void A05(C0937bT c0937bT) {
                    Iterator it = c0937bT.A00().iterator();
                    while (it.hasNext()) {
                        ((C0950bg) it.next()).A03(this);
                    }
                }

                @Override // com.facebook.ads.redexgen.X.InterfaceC0360Fw
                public final void A3R(C0950bg c0950bg, Rect rect, Rect rect2) {
                    A01(c0950bg, rect, rect2);
                    C0950bg c0950bg2 = c0950bg.A01;
                    C0950bg parentViewpointData = C0950bg.A08;
                    if (c0950bg2 == parentViewpointData) {
                        return;
                    }
                    boolean zA06 = this.A03.A06(c0950bg2);
                    C0936bS parentViewProperties = this.A06.get(c0950bg2.A04);
                    if (zA06) {
                        if (parentViewProperties == null) {
                            parentViewProperties = C0936bS.A03(this.A00);
                            parentViewProperties.A02.set(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
                            this.A06.put(c0950bg2.A04, parentViewProperties);
                        } else {
                            parentViewProperties.A03.clear();
                            if (!this.A07 || c0950bg2.A04()) {
                                parentViewProperties.A01 = EnumC0940bW.A04;
                            }
                        }
                    }
                    parentViewProperties.A03.add(new Rect(rect));
                }

                @Override // com.facebook.ads.redexgen.X.InterfaceC0360Fw
                public final void A3x(long j, List<Rect> viewportRects) {
                    this.A00 = j;
                    this.A05.clear();
                    Iterator<Rect> it = viewportRects.iterator();
                    while (it.hasNext()) {
                        this.A05.add(new Rect(it.next()));
                    }
                    Iterator it2 = this.A04.A01().iterator();
                    while (it2.hasNext()) {
                        this.A06.remove(((C0950bg) it2.next()).A04);
                    }
                    Iterator it3 = this.A03.A01().iterator();
                    while (it3.hasNext()) {
                        this.A06.remove(((C0950bg) it3.next()).A04);
                    }
                    Iterator<C0936bS> it4 = this.A06.values().iterator();
                    while (it4.hasNext()) {
                        it4.next().A03.clear();
                    }
                    this.A04.A04();
                    this.A03.A04();
                }

                @Override // com.facebook.ads.redexgen.X.InterfaceC0360Fw
                public final void A5U() {
                    A05(this.A04);
                    A04(this.A04);
                    A05(this.A03);
                    A04(this.A03);
                    if (this.A01 != null) {
                        new C0935bR(toString(), this, this.A05, this.A04.A00(), this.A03.A00());
                        throw new NullPointerException(A02(143, 7, 67));
                    }
                }

                @Override // com.facebook.ads.redexgen.X.InterfaceC0939bV
                public final void A71(C0950bg c0950bg, Rect rect) {
                    rect.setEmpty();
                    Iterator it = this.A06.get(c0950bg.A04).A03.iterator();
                    while (it.hasNext()) {
                        rect.union((Rect) it.next());
                    }
                }

                @Override // com.facebook.ads.redexgen.X.InterfaceC0939bV
                public final EnumC0940bW A8A(C0950bg c0950bg) {
                    return this.A06.get(c0950bg.A04).A01;
                }

                @Override // com.facebook.ads.redexgen.X.InterfaceC0939bV
                public final void A8C(Rect rect) {
                    rect.setEmpty();
                    Iterator<Rect> it = this.A05.iterator();
                    while (it.hasNext()) {
                        rect.union(it.next());
                    }
                }

                @Override // com.facebook.ads.redexgen.X.InterfaceC0939bV
                public final float A8D(C0950bg c0950bg) {
                    C0936bS c0936bS = this.A06.get(c0950bg.A04);
                    if (c0936bS != null) {
                        Rect rectA00 = A00(c0936bS);
                        int r4 = rectA00.height() * rectA00.width();
                        int totalVisibleArea = 0;
                        for (Rect rect : c0936bS.A03) {
                            totalVisibleArea += rect.height() * rect.width();
                        }
                        return totalVisibleArea / r4;
                    }
                    return 0.0f;
                }

                @Override // com.facebook.ads.redexgen.X.InterfaceC0360Fw
                public final void AFW(InterfaceC0947bd interfaceC0947bd) {
                    this.A01 = interfaceC0947bd;
                }
            });
        }
    }
}
