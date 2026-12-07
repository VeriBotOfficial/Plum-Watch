package com.facebook.ads.redexgen.X;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class XX<T> implements InterfaceC01988p<T> {
    public static byte[] A06;
    public C01928h A00;
    public C01928h A01;
    public List<XX<T>.RecordFileBasedFetch> A02;
    public boolean A03;
    public final C01918g A04;
    public final C02058w A05;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 98);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A06 = new byte[]{-28, 2, 15, -63, 16, 15, 13, 26, -63, 5, 6, 13, 6, 21, 6, -63, 4, 22, 19, 20, 16, 19, 20, -63, 17, 16, 10, 15, 21, 10, 15, 8, -63, 2, 21, -63, 21, 9, 6, -63, 5, 2, 21, 2, 3, 2, 20, 6, -63, 20, 21, 2, 19, 21, -38, 12, 9, 10, 6, 9, -73, 7, 6, 10, 0, 11, 0, 6, 5, -73, 0, 10, -73, -8, 11, -73, -65, -68, -5, -61, -68, -5, -64, -61, -73, -8, 5, -5, -73, 9, -4, -6, 6, 9, -5, -73, -3, 0, 3, -4, -73, 10, -4, 8, 12, -4, 5, -6, -4, -73, 10, 11, -8, 9, 11, 10, -73, -8, 11, -73, -65, -68, -5, -61, -68, -5, -64, -47, -73, -5, -8, 11, -8, -73, -1, -8, 10, -73, 7, 9, 6, -7, -8, -7, 3, 16, -73, -7, -4, -4, 5, -73, 3, 6, 10, 11, -78, -28, -31, -30, -34, -31, -113, -33, -34, -30, -40, -29, -40, -34, -35, -113, -40, -30, -113, -48, -29, -113, -105, -108, -45, -101, -108, -45, -104, -101, -113, -47, -28, -29, -113, -31, -44, -46, -34, -31, -45, -113, -43, -40, -37, -44, -113, -30, -44, -32, -28, -44, -35, -46, -44, -113, -34, -35, -37, -24, -113, -41, -48, -30, -113, -43, -40, -37, -44, -113, -108, -45, -87, -113, -45, -48, -29, -48, -113, -41, -48, -30, -113, -33, -31, -34, -47, -48, -47, -37, -24, -113, -47, -44, -44, -35, -113, -37, -34, -30, -29, -27, 0, 8, 11, 4, 3, -65, 19, 14, -65, 0, 3, 3, -65, 3, 0, 19, 0, -65, 19, 14, -65, 11, 14, 6, -72, -45, -37, -34, -41, -42, -110, -26, -31, -110, -43, -34, -41, -45, -28, -110, -42, -45, -26, -45, -44, -45, -27, -41, -9, 18, 26, 29, 22, 21, -47, 37, 32, -47, 23, 22, 37, 20, 25, -47, 21, 18, 37, 18, -47, 23, 35, 32, 30, -47, 29, 32, 24, 34, 61, 69, 72, 65, 64, -4, 80, 75, -4, 67, 65, 80, -4, 78, 65, 63, 75, 78, 64, -4, 63, 75, 81, 74, 80, 5, 32, 40, 43, 36, 35, -33, 51, 46, -33, 52, 47, 35, 32, 51, 36, -33, 37, 40, 43, 36, -33, 50, 36, 48, 52, 36, 45, 34, 36, 43, 62, 60, 72, 75, 61, 31, 66, 69, 62, 27, 58, 76, 62, 61, 43, 62, 60, 72, 75, 61, 29, 58, 77, 58, 59, 58, 76, 62, -7, 60, 69, 72, 76, 62, 61, -8, 11, 9, 21, 24, 10, -20, 15, 18, 11, -24, 7, 25, 11, 10, -8, 11, 9, 21, 24, 10, -22, 7, 26, 7, 8, 7, 25, 11, -58, 15, 25, -58, 9, 18, 21, 25, 11, 10, -24, 1, -2, 1, 2, 10, 1, -77, -27, -8, -10, 2, 5, -9, -39, -4, -1, -8, -43, -12, 6, -8, -9, -27, -8, -10, 2, 5, -9, -41, -12, 7, -12, -11, -12, 6, -8, -77, -7, -8, 7, -10, -5, 11, 29, 26, 27, 23, 26, 5, 2, 21, 2};
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    /* JADX WARN: Incorrect inner types in method signature: (Lcom/facebook/ads/redexgen/X/XX<TT;>.RecordFileBasedFetch;)Z */
    public synchronized boolean A06(XY xy) {
        if (!this.A02.remove(xy)) {
            return false;
        }
        if (xy.A5b() > 0 && xy.A01().A02.A05(xy.A01().A01).equals(this.A01)) {
            this.A01 = xy.A00().A02;
        }
        return true;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XX != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    public XX(C01958m c01958m, InterfaceC02038u interfaceC02038u) throws IOException {
        this.A05 = new C02058w(c01958m.A04(A00(515, 4, 63)), interfaceC02038u);
        C01918g c01918g = new C01918g(new File(c01958m.A05(), A00(509, 6, 70)));
        this.A04 = c01918g;
        this.A00 = c01918g.A03();
        this.A02 = new ArrayList();
        A05(interfaceC02038u);
        this.A01 = this.A00;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XX != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    private void A02(int r3, int r4) throws IOException {
        C01928h c01928h = new C01928h(r3, r4);
        this.A00 = c01928h;
        this.A04.A04(c01928h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XX != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XY != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T>$RecordFileBasedFetch */
    /* JADX WARN: Incorrect inner types in method signature: (Lcom/facebook/ads/redexgen/X/XX<TT;>.RecordFileBasedFetch;)V */
    public synchronized void A03(XY xy) throws C02078y {
        if (!this.A03) {
            if (A06(xy)) {
                if (xy.A5b() == 0) {
                    return;
                }
                if (this.A00.A04(xy.A00().A02) == 0) {
                    try {
                        Iterator<C02028t> it = xy.A00.iterator();
                        while (it.hasNext()) {
                            if (it.next().A00 == this.A05.A07() && this.A05.A0D()) {
                                A02(this.A05.A06(), 0);
                            } else {
                                A02(this.A05.A06(), xy.A00().A00);
                                break;
                            }
                        }
                        if (this.A01.A04(this.A00) < 0) {
                            this.A01 = this.A00;
                        }
                        return;
                    } catch (IOException e) {
                        throw new C02078y(A00(361, 30, 93), e);
                    }
                }
                throw new C02078y(A00(0, 54, 63));
            }
            throw new C02078y(A00(466, 43, 49));
        }
        throw new C02078y(A00(427, 39, 68));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XX != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    private void A05(InterfaceC02038u interfaceC02038u) throws IOException {
        C01928h c01928h = new C01928h(this.A05.A06(), 0);
        C01928h recordSequenceStart = this.A00;
        if (c01928h.A04(recordSequenceStart) > 0) {
            Locale locale = Locale.US;
            C01928h recordSequenceStart2 = this.A00;
            C01928h recordSequenceStart3 = this.A00;
            interfaceC02038u.AEf(String.format(locale, A00(54, 102, 53), Integer.valueOf(recordSequenceStart2.A02()), Integer.valueOf(recordSequenceStart3.A03()), Integer.valueOf(c01928h.A02()), Integer.valueOf(c01928h.A03())));
            this.A00 = c01928h;
            return;
        }
        while (ı < recordSequenceStart.A02()) {
            if (this.A05.A0D()) {
                c01928h = new C01928h(this.A05.A06(), 0);
            } else {
                Locale locale2 = Locale.US;
                C01928h recordSequenceStart4 = this.A00;
                C01928h recordSequenceStart5 = this.A00;
                interfaceC02038u.AEf(String.format(locale2, A00(156, 101, 13), Integer.valueOf(recordSequenceStart4.A02()), Integer.valueOf(recordSequenceStart5.A03()), Integer.valueOf(c01928h.A02())));
                C01928h c01928h2 = new C01928h(this.A05.A06(), this.A05.A07());
                this.A00 = c01928h2;
                this.A04.A04(c01928h2);
            }
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XX != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XY != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T>$RecordFileBasedFetch */
    @Override // com.facebook.ads.redexgen.X.InterfaceC01988p
    public final synchronized InterfaceC01978o A5a(byte[] bArr, int[] r14) throws C02078y {
        XX<T>.RecordFileBasedFetch xy;
        if (!this.A03) {
            int r9 = 0;
            int r11 = 0;
            try {
                ArrayList arrayList = new ArrayList();
                boolean mayHaveMoreData = true;
                while (true) {
                    C01938k c01938kA0A = this.A05.A0A(this.A01.A02(), this.A01.A03(), bArr, r9, r14, r11);
                    int r2 = c01938kA0A.A01().A00();
                    int storageOffset = c01938kA0A.A01().A01();
                    int r3 = r2 - storageOffset;
                    int storageOffset2 = c01938kA0A.A01().A02();
                    r9 += storageOffset2;
                    r11 += r3;
                    if (c01938kA0A.A01().A03() == C8i.A02) {
                        arrayList.add(c01938kA0A);
                    }
                    if (c01938kA0A.A01().A03() == C8i.A03) {
                        break;
                    }
                    if (c01938kA0A.A01().A03() == C8i.A04) {
                        int countsOffset = this.A05.A06();
                        int storageOffset3 = this.A05.A08();
                        int countsOffset2 = countsOffset + storageOffset3;
                        int storageOffset4 = this.A01.A02();
                        if (countsOffset2 == storageOffset4 + 1) {
                            mayHaveMoreData = false;
                            break;
                        }
                        int storageOffset5 = this.A01.A02();
                        this.A01 = new C01928h(storageOffset5 + 1, 0);
                    } else {
                        this.A01 = this.A01.A05(r3);
                    }
                }
                xy = new XY(this, arrayList, mayHaveMoreData);
                this.A02.add(xy);
                if (!arrayList.isEmpty()) {
                    C01928h c01928h = xy.A01().A02;
                    int storageOffset6 = xy.A01().A01;
                    this.A01 = c01928h.A05(storageOffset6);
                }
            } catch (IOException e) {
                throw new C02078y(A00(306, 29, 79), e);
            }
        } else {
            throw new C02078y(A00(391, 36, 119));
        }
        return xy;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XX != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC01988p
    public final synchronized int A7f() throws C02078y {
        int r2;
        if (!this.A03) {
            try {
                r2 = this.A05.A09();
                int r1 = this.A00.A02();
                int count = this.A05.A06();
                if (r1 == count) {
                    int count2 = this.A00.A03();
                    r2 -= count2;
                }
            } catch (IOException e) {
                throw new C02078y(A00(335, 26, 122), e);
            }
        } else {
            throw new C02078y(A00(427, 39, 68));
        }
        return r2;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XX != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC01988p
    public final synchronized void AFq(byte[] bArr) throws C02078y {
        if (!this.A03) {
            try {
                this.A05.A0C(bArr);
            } catch (IOException e) {
                throw new C02078y(A00(257, 25, 61), e);
            }
        } else {
            throw new C02078y(A00(427, 39, 68));
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XX != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC01988p
    public final synchronized void clear() throws C02078y {
        try {
            this.A05.A0B();
            A02(this.A05.A06(), 0);
            this.A02.clear();
        } catch (IOException e) {
            throw new C02078y(A00(282, 24, 16), e);
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XX != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        if (this.A03) {
            return;
        }
        this.A03 = true;
        this.A02.clear();
        this.A04.close();
        this.A05.close();
    }
}
