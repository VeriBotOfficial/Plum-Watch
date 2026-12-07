package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4D, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C4D implements Runnable {
    public static Comparator<C4C> A04;
    public static byte[] A05;
    public static String[] A06 = {"C", "g", "thIgEQWd9nx", "UJ", "nKFIv9xSQBz", "WKzZJ6F0j2u08DpGCnjDR9E", "2Nt4JwZoKXCf4OpJNcF1oxTto7W5gJbD", "RW"};
    public static final ThreadLocal<C4D> A07;
    public long A00;
    public long A01;
    public ArrayList<ED> A02 = new ArrayList<>();
    public ArrayList<C4C> A03 = new ArrayList<>();

    public static String A01(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 8);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A05 = new byte[]{97, 101, 47, 93, 116, -126, -125, 116, 115, 47, 95, -127, 116, 117, 116, -125, 114, 119, 92, 96, 42, 90, 124, 111, 112, 111, 126, 109, 114};
    }

    static {
        A03();
        A07 = new ThreadLocal<>();
        A04 = new Comparator<C4C>() { // from class: com.facebook.ads.redexgen.X.4B
            /* JADX INFO: Access modifiers changed from: private */
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final int compare(C4C c4c, C4C c4c2) {
                if ((c4c.A03 == null) != (c4c2.A03 == null)) {
                    return c4c.A03 == null ? 1 : -1;
                }
                if (c4c.A04 != c4c2.A04) {
                    return c4c.A04 ? -1 : 1;
                }
                int r1 = c4c2.A02 - c4c.A02;
                if (r1 != 0) {
                    return r1;
                }
                int r2 = c4c.A00;
                int deltaViewVelocity = c4c2.A00;
                int r3 = r2 - deltaViewVelocity;
                if (r3 != 0) {
                    return r3;
                }
                return 0;
            }
        };
    }

    private AbstractC01154u A00(ED ed, int r6, long j) {
        if (A08(ed, r6)) {
            return null;
        }
        C01054k c01054k = ed.A0r;
        try {
            ed.A1L();
            AbstractC01154u abstractC01154uA0I = c01054k.A0I(r6, false, j);
            if (abstractC01154uA0I != null) {
                if (abstractC01154uA0I.A0a() && !abstractC01154uA0I.A0b()) {
                    c01054k.A0X(abstractC01154uA0I.A0H);
                } else {
                    c01054k.A0d(abstractC01154uA0I, false);
                }
            }
            return abstractC01154uA0I;
        } finally {
            ed.A1r(false);
        }
    }

    private void A02() {
        C4C c4c;
        int size = this.A02.size();
        int r4 = 0;
        for (int r3 = 0; r3 < size; r3++) {
            ED ed = this.A02.get(r3);
            int viewCount = ed.getWindowVisibility();
            if (viewCount == 0) {
                ed.A02.A04(ed, false);
                int viewCount2 = ed.A02.A00;
                r4 += viewCount2;
            }
        }
        this.A03.ensureCapacity(r4);
        int j = 0;
        String[] strArr = A06;
        String str = strArr[3];
        String str2 = strArr[7];
        int totalTaskCount = str.length();
        int viewCount3 = str2.length();
        if (totalTaskCount != viewCount3) {
            throw new RuntimeException();
        }
        String[] strArr2 = A06;
        strArr2[3] = "OH";
        strArr2[7] = "7S";
        for (int r7 = 0; r7 < size; r7++) {
            ED ed2 = this.A02.get(r7);
            int viewCount4 = ed2.getWindowVisibility();
            if (viewCount4 == 0) {
                ZD zd = ed2.A02;
                int viewCount5 = zd.A01;
                int i = Math.abs(viewCount5);
                int viewCount6 = zd.A02;
                int i2 = i + Math.abs(viewCount6);
                for (int r5 = 0; r5 < viewCount * 2; r5 += 2) {
                    int viewCount7 = this.A03.size();
                    if (j >= viewCount7) {
                        c4c = new C4C();
                        this.A03.add(c4c);
                    } else {
                        c4c = this.A03.get(j);
                    }
                    int totalTaskCount2 = r5 + 1;
                    int totalTaskIndex = zd.A03[totalTaskCount2];
                    c4c.A04 = totalTaskIndex <= i2;
                    c4c.A02 = i2;
                    c4c.A00 = totalTaskIndex;
                    c4c.A03 = ed2;
                    int totalTaskCount3 = zd.A03[r5];
                    c4c.A01 = totalTaskCount3;
                    j++;
                }
            }
        }
        Collections.sort(this.A03, A04);
    }

    private void A04(long j) {
        for (int r2 = 0; r2 < i; r2++) {
            C4C task = this.A03.get(r2);
            if (task.A03 == null) {
                return;
            }
            A06(task, j);
            task.A00();
        }
    }

    private final void A05(long j) {
        A02();
        A04(j);
    }

    private void A06(C4C c4c, long j) {
        AbstractC01154u abstractC01154uA00 = A00(c4c.A03, c4c.A01, c4c.A04 ? Long.MAX_VALUE : j);
        if (abstractC01154uA00 != null && abstractC01154uA00.A09 != null && abstractC01154uA00.A0a() && !abstractC01154uA00.A0b()) {
            A07(abstractC01154uA00.A09.get(), j);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0056  */
    /* JADX WARN: Code duplicated, block: B:19:0x0064 A[Catch: all -> 0x006e, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x006e, blocks: (B:13:0x0030, B:14:0x0043, B:19:0x0064), top: B:27:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0030 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0077 A[EDGE_INSN: B:29:0x0077->B:25:0x0077 BREAK  A[LOOP:0: B:14:0x0043->B:31:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    private void A07(ED ed, long j) {
        ZD zd;
        int r3;
        int r5;
        int i;
        if (ed == null) {
            return;
        }
        if (ed.A0C) {
            AnonymousClass40 anonymousClass40 = ed.A01;
            if (A06[5].length() != 17) {
                A06[6] = "t2x0aSlbBonOFe0N5m1ttILNz4IaYpUW";
                if (anonymousClass40.A06() != 0) {
                    ed.A1O();
                }
                zd = ed.A02;
                zd.A04(ed, true);
                if (zd.A00 != 0) {
                    try {
                        C00532e.A01(A01(0, 18, 7));
                        ed.A0s.A05(ed.A04);
                        r3 = 0;
                        while (true) {
                            r5 = zd.A00 * 2;
                            i = A06[6].charAt(8);
                            if (i != 73) {
                                break;
                            }
                            String[] strArr = A06;
                            strArr[3] = "nG";
                            strArr[7] = "TD";
                            if (r3 < r5) {
                                A00(ed, zd.A03[r3], j);
                                r3 += 2;
                            } else {
                                C00532e.A00();
                                return;
                            }
                        }
                    } catch (Throwable th) {
                        C00532e.A00();
                        throw th;
                    }
                } else {
                    return;
                }
            }
        } else {
            zd = ed.A02;
            zd.A04(ed, true);
            if (zd.A00 != 0) {
                C00532e.A01(A01(0, 18, 7));
                ed.A0s.A05(ed.A04);
                r3 = 0;
                while (true) {
                    r5 = zd.A00 * 2;
                    i = A06[6].charAt(8);
                    if (i != 73) {
                        break;
                        break;
                    }
                    String[] strArr2 = A06;
                    strArr2[3] = "nG";
                    strArr2[7] = "TD";
                    if (r3 < r5) {
                        A00(ed, zd.A03[r3], j);
                        r3 += 2;
                    } else {
                        C00532e.A00();
                        return;
                    }
                }
            } else {
                return;
            }
        }
        throw new RuntimeException();
    }

    public static boolean A08(ED ed, int r5) {
        int r3 = ed.A01.A06();
        for (int r2 = 0; r2 < r3; r2++) {
            AbstractC01154u abstractC01154uA0F = ED.A0F(ed.A01.A0A(r2));
            int childCount = abstractC01154uA0F.A03;
            if (childCount == r5 && !abstractC01154uA0F.A0b()) {
                return true;
            }
        }
        return false;
    }

    public final void A09(ED ed) {
        this.A02.add(ed);
    }

    public final void A0A(ED ed) {
        this.A02.remove(ed);
    }

    public final void A0B(ED ed, int r7, int r8) {
        if (ed.isAttachedToWindow() && this.A01 == 0) {
            this.A01 = ed.getNanoTime();
            ed.post(this);
        }
        ed.A02.A03(r7, r8);
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C00532e.A01(A01(18, 11, 2));
            if (this.A02.isEmpty()) {
                this.A01 = 0L;
                C00532e.A00();
                return;
            }
            int size = this.A02.size();
            long jMax = 0;
            for (int r8 = 0; r8 < size; r8++) {
                ED ed = this.A02.get(r8);
                if (ed.getWindowVisibility() == 0) {
                    jMax = Math.max(ed.getDrawingTime(), jMax);
                }
            }
            if (jMax == 0) {
                this.A01 = 0L;
                if (A06[5].length() == 17) {
                    throw new RuntimeException();
                }
                A06[5] = "H4nD1dOrFb1";
                C00532e.A00();
                return;
            }
            A05(TimeUnit.MILLISECONDS.toNanos(jMax) + this.A00);
            this.A01 = 0L;
            C00532e.A00();
        } catch (Throwable th) {
            this.A01 = 0L;
            C00532e.A00();
            throw th;
        }
    }
}
