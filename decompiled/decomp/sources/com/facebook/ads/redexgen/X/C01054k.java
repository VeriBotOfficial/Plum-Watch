package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4k, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C01054k {
    public static byte[] A09;
    public static String[] A0A = {"ulA9tMpXJ0Fgz3L6", "kmBp6JcSqPlb9eogqvbvj6g5ppHVaWSS", "klPqAM4BpBJNr6xIOjiQhoS6UO4TrOHS", "7VyM9GgXJuu8YzSYQI3HrMroeBYRJajD", "jF2bnw6E6wYHKm8plX11kYiLrSAbSJmD", "6pBnRch9VxXRPJwtqH0gd323b09mKXXU", "Clk2oRExhn8z5HC1wWkAqM8aEwWEfAA8", "Myq33IQdIYqIzBMhSJhfspyke76FBM0c"};
    public int A00;
    public C4j A01;
    public ArrayList<AbstractC01154u> A02;
    public int A03;
    public AbstractC01134s A04;
    public final ArrayList<AbstractC01154u> A05;
    public final ArrayList<AbstractC01154u> A06;
    public final List<AbstractC01154u> A07;
    public final /* synthetic */ ED A08;

    public static String A04(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A09, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 58);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A09 = new byte[]{-91, -18, -8, -58, -7, -7, -26, -24, -19, -22, -23, -65, -59, -32, 39, 30, 30, 43, 29, 44, -14, -53, -48, -62, -21, 22, 7, 15, -62, 5, 17, 23, 16, 22, -36, -38, -33, 36, 37, 18, 37, 22, -21, -99, -69, -58, -58, -65, -66, 122, -51, -67, -52, -69, -54, 122, -48, -61, -65, -47, 122, -47, -61, -50, -62, 122, -69, -56, 122, -61, -56, -48, -69, -58, -61, -66, 122, -48, -61, -65, -47, -120, 122, -93, -56, -48, -69, -58, -61, -66, 122, -48, -61, -65, -47, -51, 122, -67, -69, -56, -56, -55, -50, 122, -68, -65, 122, -52, -65, -49, -51, -65, -66, 122, -64, -52, -55, -57, 122, -51, -67, -52, -69, -54, -122, 122, -50, -62, -65, -45, 122, -51, -62, -55, -49, -58, -66, 122, -52, -65, -68, -55, -49, -56, -66, 122, -64, -52, -55, -57, 122, -52, -65, -67, -45, -67, -58, -65, -52, 122, -54, -55, -55, -58, -120, -7, 30, 19, 31, 30, 35, 25, 35, 36, 21, 30, 19, 41, -48, 20, 21, 36, 21, 19, 36, 21, 20, -34, -48, -7, 30, 38, 17, 28, 25, 20, -48, 25, 36, 21, 29, -48, 32, 31, 35, 25, 36, 25, 31, 30, -48, -13, 24, 13, 25, 24, 29, 19, 29, 30, 15, 24, 13, 35, -54, 14, 15, 30, 15, 13, 30, 15, 14, -40, -54, -13, 24, 32, 11, 22, 19, 14, -54, 32, 19, 15, 33, -54, 18, 25, 22, 14, 15, 28, -54, 11, 14, 11, 26, 30, 15, 28, -54, 26, 25, 29, 19, 30, 19, 25, 24, -125, -88, -80, -101, -90, -93, -98, 90, -93, -82, -97, -89, 90, -86, -87, -83, -93, -82, -93, -87, -88, 90, -63, -47, -32, -49, -34, -34, -45, -46, -114, -35, -32, -114, -49, -30, -30, -49, -47, -42, -45, -46, -114, -28, -41, -45, -27, -31, -114, -37, -49, -25, -114, -36, -35, -30, -114, -48, -45, -114, -32, -45, -47, -25, -47, -38, -45, -46, -100, -114, -41, -31, -63, -47, -32, -49, -34, -88, -35, -10, -7, -87, -19, -18, -3, -22, -20, -15, -18, -19, -87, -1, -14, -18, 0, -87, -4, -15, -8, -2, -11, -19, -87, -21, -18, -87, -5, -18, -10, -8, -1, -18, -19, -87, -17, -5, -8, -10, -87, -37, -18, -20, 2, -20, -11, -18, -5, -33, -14, -18, 0, -87, -21, -18, -17, -8, -5, -18, -87, -14, -3, -87, -20, -22, -9, -87, -21, -18, -87, -5, -18, -20, 2, -20, -11, -18, -19, -61, -87, -102, -72, -65, -81, -76, -83, 102, -70, -75, 102, -72, -85, -87, -65, -87, -78, -85, 102, -89, -76, 102, -81, -83, -76, -75, -72, -85, -86, 102, -68, -81, -85, -67, 102, -82, -75, -78, -86, -85, -72, 116, 102, -97, -75, -69, 102, -71, -82, -75, -69, -78, -86, 102, -84, -81, -72, -71, -70, 102, -87, -89, -78, -78, 102, -71, -70, -75, -74, -113, -83, -76, -75, -72, -81, -76, -83, -100, -81, -85, -67, 110, -68, -81, -85, -67, 111, 102, -88, -85, -84, -75, -72, -85, 102, -87, -89, -78, -78, -81, -76, -83, 102, -72, -85, -87, -65, -87, -78, -85, 116, -19, -21, -6, -36, -17, -21, -3, -52, -11, -8, -42, -11, -7, -17, -6, -17, -11, -12, -57, -12, -22, -38, -1, -10, -21, -90, -8, -21, -6, -5, -8, -12, -21, -22, -90, -25, -90, -4, -17, -21, -3, -90, -6, -18, -25, -6, -90, -17, -7, -90, -17, -19, -12, -11, -8, -21, -22, -76, -90, -33, -11, -5, -90, -13, -5, -7, -6, -90, -23, -25, -14, -14, -90, -7, -6, -11, -10, -49, -19, -12, -11, -8, -17, -12, -19, -90, -24, -21, -20, -11, -8, -21, -90, -8, -21, -6, -5, -8, -12, -17, -12, -19, -90, -6, -18, -17, -7, -90, -4, -17, -21, -3, -76, -78, -80, -65, -95, -76, -80, -62, -111, -70, -67, -101, -70, -66, -76, -65, -76, -70, -71, -116, -71, -81, -97, -60, -69, -80, 107, -67, -80, -65, -64, -67, -71, -80, -81, 107, -84, 107, -63, -76, -80, -62, 107, -62, -77, -76, -82, -77, 107, -81, -70, -80, -66, 107, -71, -70, -65, 107, -77, -84, -63, -80, 107, -84, 107, -95, -76, -80, -62, -109, -70, -73, -81, -80, -67, -63, -74, -50, -60, -54, -55, 117, -66, -61, -71, -70, -51, 117, -56, -67, -60, -54, -63, -71, 117, -61, -60, -55, 117, -73, -70, 117, -126, -122, 117, -74, -69, -55, -70, -57, 117, -54, -61, -67, -66, -71, -66, -61, -68, 117, -74, 117, -53, -66, -70, -52, -113, -25, -26, -50, -31, -35, -17, -54, -35, -37, -15, -37, -28, -35, -36};
    }

    static {
        A05();
    }

    public C01054k(ED ed) {
        this.A08 = ed;
        ArrayList<AbstractC01154u> arrayList = new ArrayList<>();
        this.A05 = arrayList;
        this.A02 = null;
        this.A06 = new ArrayList<>();
        this.A07 = Collections.unmodifiableList(arrayList);
        this.A03 = 2;
        this.A00 = 2;
    }

    private final View A00(int r3, boolean z) {
        return A0I(r3, z, Long.MAX_VALUE).A0H;
    }

    private final AbstractC01154u A01(int r11) {
        int size;
        int r1;
        ArrayList<AbstractC01154u> arrayList = this.A02;
        if (arrayList == null || (size = arrayList.size()) == 0) {
            return null;
        }
        for (int r2 = 0; r2 < size; r2++) {
            AbstractC01154u abstractC01154u = this.A02.get(r2);
            if (!abstractC01154u.A0i()) {
                int i = abstractC01154u.A0I();
                if (i == r11) {
                    abstractC01154u.A0T(32);
                    return abstractC01154u;
                }
            }
        }
        if (this.A08.A04.A0A() && (r1 = this.A08.A00.A0D(r11)) > 0) {
            int offsetPosition = this.A08.A04.A0D();
            if (r1 < offsetPosition) {
                long jA04 = this.A08.A04.A04(r1);
                for (int r4 = 0; r4 < size; r4++) {
                    AbstractC01154u abstractC01154u2 = this.A02.get(r4);
                    if (!abstractC01154u2.A0i() && abstractC01154u2.A0K() == jA04) {
                        abstractC01154u2.A0T(32);
                        return abstractC01154u2;
                    }
                }
            }
        }
        return null;
    }

    private final AbstractC01154u A02(int r6, boolean z) {
        View viewA08;
        int size = this.A05.size();
        for (int r2 = 0; r2 < size; r2++) {
            AbstractC01154u abstractC01154u = this.A05.get(r2);
            if (!abstractC01154u.A0i()) {
                int scrapCount = abstractC01154u.A0I();
                if (scrapCount == r6 && !abstractC01154u.A0b() && (this.A08.A0s.A09 || !abstractC01154u.A0c())) {
                    abstractC01154u.A0T(32);
                    return abstractC01154u;
                }
            }
        }
        if (!z && (viewA08 = this.A08.A01.A08(r6)) != null) {
            AbstractC01154u abstractC01154uA0F = ED.A0F(viewA08);
            this.A08.A01.A0G(viewA08);
            int r1 = this.A08.A01.A07(viewA08);
            if (r1 != -1) {
                this.A08.A01.A0C(r1);
                A0W(viewA08);
                abstractC01154uA0F.A0T(8224);
                return abstractC01154uA0F;
            }
            throw new IllegalStateException(A04(727, 52, 27) + abstractC01154uA0F + this.A08.A1I());
        }
        int size2 = this.A06.size();
        for (int i = 0; i < size2; i++) {
            AbstractC01154u abstractC01154u2 = this.A06.get(i);
            if (!abstractC01154u2.A0b()) {
                int scrapCount2 = abstractC01154u2.A0I();
                if (scrapCount2 == r6) {
                    if (!z) {
                        this.A06.remove(i);
                    }
                    return abstractC01154u2;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009a  */
    /* JADX WARN: Code duplicated, block: B:31:0x00af  */
    /* JADX WARN: Code duplicated, block: B:33:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:49:0x0130  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00ec A[SYNTHETIC] */
    private final AbstractC01154u A03(long j, int r10, boolean z) {
        ArrayList<AbstractC01154u> arrayList;
        int cacheSize;
        int count;
        int cacheSize2;
        int count2;
        int count3 = this.A05.size();
        for (int r4 = count3 - 1; r4 >= 0; r4--) {
            AbstractC01154u abstractC01154u = this.A05.get(r4);
            if (abstractC01154u.A0K() == j && !abstractC01154u.A0i()) {
                int count4 = abstractC01154u.A0H();
                if (r10 == count4) {
                    abstractC01154u.A0T(32);
                    if (abstractC01154u.A0c()) {
                        ED ed = this.A08;
                        int i = A0A[4].charAt(3);
                        if (i == 98) {
                            A0A[0] = "q3aWXTgT7NsVf007";
                            if (!ed.A0s.A07()) {
                                String[] strArr = A0A;
                                String str = strArr[2];
                                String str2 = strArr[1];
                                int cacheSize3 = str.charAt(0);
                                int count5 = str2.charAt(0);
                                if (cacheSize3 != count5) {
                                    A0A[4] = "NC6bFXUosLdTEwJsXrsHGkbXBsQUMG7q";
                                    abstractC01154u.A0U(2, 14);
                                } else {
                                    String[] strArr2 = A0A;
                                    strArr2[2] = "kBSMDIkt47Rx4hHhTamY1xnSrMWRxYxp";
                                    strArr2[1] = "kToZLwND7zKVFlbtf8XZb6UwHA5zPLAu";
                                    abstractC01154u.A0U(2, 14);
                                }
                            }
                        }
                        throw new RuntimeException();
                    }
                    return abstractC01154u;
                }
                if (!z) {
                    this.A05.remove(r4);
                    this.A08.removeDetachedView(abstractC01154u.A0H, false);
                    A0V(abstractC01154u.A0H);
                }
            }
        }
        int count6 = this.A06.size();
        for (int r5 = count6 - 1; r5 >= 0; r5--) {
            AbstractC01154u abstractC01154u2 = this.A06.get(r5);
            if (abstractC01154u2.A0K() == j) {
                int r6 = abstractC01154u2.A0H();
                int cacheSize4 = A0A[0].length();
                if (cacheSize4 != 16) {
                    String[] strArr3 = A0A;
                    strArr3[7] = "lrD7iCy3KBiO8gA6PsFToJiVZrW1xMAl";
                    strArr3[6] = "amz9CZtibeJcU8bEqG7a4ZYgRNeZgxWk";
                    if (r10 == r6) {
                        if (!z) {
                            arrayList = this.A06;
                            String[] strArr4 = A0A;
                            String str3 = strArr4[5];
                            String str4 = strArr4[3];
                            cacheSize = str3.charAt(0);
                            count = str4.charAt(0);
                            if (cacheSize != count) {
                                String[] strArr5 = A0A;
                                strArr5[5] = "or4YmCu0ppqzW1VFAnuQtpcwvOCNSyKL";
                                strArr5[3] = "x7G8xrEgau2heO3LEdjWfX9qC3RDyC0d";
                                arrayList.remove(r5);
                            } else {
                                arrayList.remove(r5);
                            }
                        }
                        return abstractC01154u2;
                    }
                    if (!z) {
                        A07(r5);
                        String[] strArr6 = A0A;
                        String str5 = strArr6[2];
                        String str6 = strArr6[1];
                        cacheSize2 = str5.charAt(0);
                        count2 = str6.charAt(0);
                        if (cacheSize2 == count2) {
                            A0A[4] = "2lrbY7WLbUziAPe6QkcwvBQ2VEr9QFta";
                            return null;
                        }
                        throw new RuntimeException();
                    }
                } else {
                    String[] strArr7 = A0A;
                    strArr7[2] = "kYzWBiiTSiU3KogqfJ4EJctPAodLTQqF";
                    strArr7[1] = "kIBKgO4naDZyukeXVXxcwMENrZxoY36q";
                    if (r10 == r6) {
                        if (!z) {
                            arrayList = this.A06;
                            String[] strArr8 = A0A;
                            String str7 = strArr8[5];
                            String str8 = strArr8[3];
                            cacheSize = str7.charAt(0);
                            count = str8.charAt(0);
                            if (cacheSize != count) {
                                String[] strArr9 = A0A;
                                strArr9[5] = "or4YmCu0ppqzW1VFAnuQtpcwvOCNSyKL";
                                strArr9[3] = "x7G8xrEgau2heO3LEdjWfX9qC3RDyC0d";
                                arrayList.remove(r5);
                            } else {
                                arrayList.remove(r5);
                            }
                        }
                        return abstractC01154u2;
                    }
                    if (!z) {
                        A07(r5);
                        String[] strArr10 = A0A;
                        String str9 = strArr10[2];
                        String str10 = strArr10[1];
                        cacheSize2 = str9.charAt(0);
                        count2 = str10.charAt(0);
                        if (cacheSize2 == count2) {
                            A0A[4] = "2lrbY7WLbUziAPe6QkcwvBQ2VEr9QFta";
                            return null;
                        }
                        throw new RuntimeException();
                    }
                }
            }
        }
        return null;
    }

    private final void A06() {
        int count = this.A06.size();
        for (int count2 = count - 1; count2 >= 0; count2--) {
            A07(count2);
        }
        this.A06.clear();
        if (ED.A1E) {
            this.A08.A02.A02();
        }
    }

    private final void A07(int r3) {
        A0d(this.A06.get(r3), true);
        this.A06.remove(r3);
    }

    private void A08(ViewGroup viewGroup, boolean z) {
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            if (childAt instanceof ViewGroup) {
                String[] strArr = A0A;
                String str = strArr[7];
                String str2 = strArr[6];
                int r1 = str.charAt(8);
                int i = str2.charAt(8);
                if (r1 == i) {
                    throw new RuntimeException();
                }
                A0A[4] = "0ZJbYELQTNKw4GYvMFOIJ2JFgvUoupt2";
                A08((ViewGroup) childAt, true);
            }
        }
        if (!z) {
            return;
        }
        if (viewGroup.getVisibility() == 4) {
            viewGroup.setVisibility(0);
            viewGroup.setVisibility(4);
        } else {
            int visibility = viewGroup.getVisibility();
            viewGroup.setVisibility(4);
            viewGroup.setVisibility(visibility);
        }
    }

    private void A09(AbstractC01154u abstractC01154u) {
        if (this.A08.A1t()) {
            View view = abstractC01154u.A0H;
            if (C3H.A00(view) == 0) {
                C3H.A09(view, 1);
            }
            if (!C3H.A0F(view)) {
                abstractC01154u.A0T(16384);
                C3H.A0B(view, this.A08.A09.A0A());
            }
        }
    }

    private void A0A(AbstractC01154u abstractC01154u) {
        if (abstractC01154u.A0H instanceof ViewGroup) {
            A08((ViewGroup) abstractC01154u.A0H, false);
        }
    }

    private final void A0B(AbstractC01154u abstractC01154u) {
        if (this.A08.A07 != null) {
            throw new NullPointerException(A04(779, 14, 62));
        }
        C4Q c4q = this.A08.A04;
        if (this.A08.A0s != null) {
            this.A08.A0t.A0B(abstractC01154u);
        }
    }

    private final boolean A0C(AbstractC01154u abstractC01154u) {
        if (abstractC01154u.A0c()) {
            return this.A08.A0s.A07();
        }
        if (abstractC01154u.A03 >= 0 && abstractC01154u.A03 < this.A08.A04.A0D()) {
            if (!this.A08.A0s.A07()) {
                int r1 = this.A08.A04.A03(abstractC01154u.A03);
                int type = abstractC01154u.A0H();
                if (r1 != type) {
                    return false;
                }
            }
            return !this.A08.A04.A0A() || abstractC01154u.A0K() == this.A08.A04.A04(abstractC01154u.A03);
        }
        throw new IndexOutOfBoundsException(A04(211, 60, 112) + abstractC01154u + this.A08.A1I());
    }

    private boolean A0D(AbstractC01154u abstractC01154u, int r11, int r12, long startBindNs) {
        abstractC01154u.A08 = this.A08;
        int r4 = abstractC01154u.A0H();
        long nanoTime = this.A08.getNanoTime();
        if (startBindNs != Long.MAX_VALUE) {
            C4j c4j = this.A01;
            String[] strArr = A0A;
            String str = strArr[5];
            String str2 = strArr[3];
            int r1 = str.charAt(0);
            int viewType = str2.charAt(0);
            if (r1 == viewType) {
                throw new RuntimeException();
            }
            A0A[0] = "We3abAYlnqMpJzTP";
            if (!c4j.A0A(r4, nanoTime, startBindNs)) {
                return false;
            }
        }
        this.A08.A04.A09(abstractC01154u, r11);
        this.A01.A05(abstractC01154u.A0H(), this.A08.getNanoTime() - nanoTime);
        A09(abstractC01154u);
        if (this.A08.A0s.A07()) {
            abstractC01154u.A04 = r12;
            return true;
        }
        return true;
    }

    public final int A0E() {
        return this.A05.size();
    }

    public final View A0F(int r2) {
        return this.A05.get(r2).A0H;
    }

    public final View A0G(int r2) {
        return A00(r2, false);
    }

    public final C4j A0H() {
        if (this.A01 == null) {
            this.A01 = new C4j();
        }
        return this.A01;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x026c  */
    /* JADX WARN: Code duplicated, block: B:102:0x027a  */
    /* JADX WARN: Code duplicated, block: B:106:0x028d  */
    /* JADX WARN: Code duplicated, block: B:107:0x0297  */
    /* JADX WARN: Code duplicated, block: B:109:0x029d  */
    /* JADX WARN: Code duplicated, block: B:113:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:84:0x0216  */
    /* JADX WARN: Code duplicated, block: B:92:0x024c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0262  */
    /* JADX WARN: Code duplicated, block: B:99:0x0264  */
    public final AbstractC01154u A0I(int r23, boolean z, long j) {
        boolean zA0D;
        ViewGroup.LayoutParams layoutParams;
        C01004d c01004d;
        ED edA0H;
        AbstractC01134s abstractC01134s;
        View viewA00;
        if (r23 >= 0 && r23 < this.A08.A0s.A03()) {
            boolean z2 = false;
            AbstractC01154u abstractC01154uA05 = null;
            boolean fromScrapOrHiddenOrCache = this.A08.A0s.A07();
            if (fromScrapOrHiddenOrCache) {
                abstractC01154uA05 = A01(r23);
                z2 = abstractC01154uA05 != null;
            }
            if (abstractC01154uA05 == null && (abstractC01154uA05 = A02(r23, z)) != null) {
                boolean fromScrapOrHiddenOrCache2 = A0C(abstractC01154uA05);
                if (!fromScrapOrHiddenOrCache2) {
                    if (!z) {
                        abstractC01154uA05.A0T(4);
                        boolean fromScrapOrHiddenOrCache3 = abstractC01154uA05.A0d();
                        if (fromScrapOrHiddenOrCache3) {
                            this.A08.removeDetachedView(abstractC01154uA05.A0H, false);
                            abstractC01154uA05.A0S();
                        } else {
                            boolean fromScrapOrHiddenOrCache4 = abstractC01154uA05.A0i();
                            if (fromScrapOrHiddenOrCache4) {
                                abstractC01154uA05.A0O();
                            }
                        }
                        A0b(abstractC01154uA05);
                    }
                    abstractC01154uA05 = null;
                } else {
                    z2 = true;
                }
            }
            if (abstractC01154uA05 == null) {
                int r5 = this.A08.A00.A0D(r23);
                if (r5 < 0 || r5 >= this.A08.A04.A0D()) {
                    throw new IndexOutOfBoundsException(A04(165, 46, 118) + r23 + A04(13, 8, 126) + r5 + A04(35, 8, 119) + this.A08.A0s.A03() + this.A08.A1I());
                }
                int r6 = this.A08.A04.A03(r5);
                boolean fromScrapOrHiddenOrCache5 = this.A08.A04.A0A();
                if (fromScrapOrHiddenOrCache5 && (abstractC01154uA05 = A03(this.A08.A04.A04(r5), r6, z)) != null) {
                    abstractC01154uA05.A03 = r5;
                    z2 = true;
                }
                if (abstractC01154uA05 == null && (abstractC01134s = this.A04) != null && (viewA00 = abstractC01134s.A00(this, r23, r6)) != null) {
                    abstractC01154uA05 = this.A08.A1H(viewA00);
                    if (abstractC01154uA05 != null) {
                        boolean fromScrapOrHiddenOrCache6 = abstractC01154uA05.A0h();
                        if (fromScrapOrHiddenOrCache6) {
                            throw new IllegalArgumentException(A04(540, 113, 76) + this.A08.A1I());
                        }
                    } else {
                        throw new IllegalArgumentException(A04(653, 74, 17) + this.A08.A1I());
                    }
                }
                if (abstractC01154uA05 == null) {
                    C4j c4jA0H = A0H();
                    String[] strArr = A0A;
                    if (strArr[5].charAt(0) != strArr[3].charAt(0)) {
                        A0A[4] = "3K2bfdY4Lns5cH4Uqi6qZhk44zURNmgZ";
                        abstractC01154uA05 = c4jA0H.A03(r6);
                        if (abstractC01154uA05 != null) {
                            abstractC01154uA05.A0Q();
                            boolean fromScrapOrHiddenOrCache7 = ED.A1C;
                            if (fromScrapOrHiddenOrCache7) {
                                A0A(abstractC01154uA05);
                            }
                        }
                    }
                }
                if (abstractC01154uA05 == null) {
                    long nanoTime = this.A08.getNanoTime();
                    if (j != Long.MAX_VALUE) {
                        boolean fromScrapOrHiddenOrCache8 = this.A01.A0B(r6, nanoTime, j);
                        if (!fromScrapOrHiddenOrCache8) {
                            return null;
                        }
                    }
                    C4Q c4q = this.A08.A04;
                    ED ed = this.A08;
                    String[] strArr2 = A0A;
                    if (strArr2[5].charAt(0) == strArr2[3].charAt(0)) {
                        throw new RuntimeException();
                    }
                    String[] strArr3 = A0A;
                    strArr3[5] = "ofPrqBOY4KV1O5mmTOXtQojU6rRVoJMb";
                    strArr3[3] = "dfUBDtyf096LhSCdUEMmmzbvfUZbBbNe";
                    abstractC01154uA05 = c4q.A05(ed, r6);
                    boolean fromScrapOrHiddenOrCache9 = ED.A1E;
                    if (fromScrapOrHiddenOrCache9 && (edA0H = ED.A0H(abstractC01154uA05.A0H)) != null) {
                        abstractC01154uA05.A09 = new WeakReference<>(edA0H);
                    }
                    this.A01.A06(r6, this.A08.getNanoTime() - nanoTime);
                }
                if (z2) {
                    abstractC01154uA05.A0U(0, 8192);
                    if (this.A08.A0s.A0C) {
                        int changeFlags = C4Y.A00(abstractC01154uA05);
                        C4X info = this.A08.A05.A09(this.A08.A0s, abstractC01154uA05, changeFlags | 4096, abstractC01154uA05.A0L());
                        this.A08.A1n(abstractC01154uA05, info);
                    }
                }
                zA0D = false;
                if (!this.A08.A0s.A07()) {
                    if (abstractC01154uA05.A0a()) {
                        zA0D = A0D(abstractC01154uA05, this.A08.A00.A0D(r23), r23, j);
                    } else {
                        zA0D = A0D(abstractC01154uA05, this.A08.A00.A0D(r23), r23, j);
                    }
                } else if (abstractC01154uA05.A0a()) {
                    zA0D = A0D(abstractC01154uA05, this.A08.A00.A0D(r23), r23, j);
                } else {
                    zA0D = A0D(abstractC01154uA05, this.A08.A00.A0D(r23), r23, j);
                }
                layoutParams = abstractC01154uA05.A0H.getLayoutParams();
                if (layoutParams == null) {
                    c01004d = (C01004d) this.A08.generateDefaultLayoutParams();
                    abstractC01154uA05.A0H.setLayoutParams(c01004d);
                } else if (!this.A08.checkLayoutParams(layoutParams)) {
                    c01004d = (C01004d) this.A08.generateLayoutParams(layoutParams);
                    abstractC01154uA05.A0H.setLayoutParams(c01004d);
                } else if (A0A[0].length() == 16) {
                    A0A[4] = "WeHbAL2DpvJL4iRMn0O7hIhaGbvumhB7";
                    c01004d = (C01004d) layoutParams;
                }
                c01004d.A00 = abstractC01154uA05;
                c01004d.A02 = !z2 && zA0D;
                return abstractC01154uA05;
            }
            if (z2 && !this.A08.A0s.A07() && abstractC01154uA05.A0k(8192)) {
                abstractC01154uA05.A0U(0, 8192);
                if (this.A08.A0s.A0C) {
                    int changeFlags2 = C4Y.A00(abstractC01154uA05);
                    C4X info2 = this.A08.A05.A09(this.A08.A0s, abstractC01154uA05, changeFlags2 | 4096, abstractC01154uA05.A0L());
                    this.A08.A1n(abstractC01154uA05, info2);
                }
            }
            zA0D = false;
            if (!this.A08.A0s.A07() && abstractC01154uA05.A0a()) {
                abstractC01154uA05.A04 = r23;
            } else if (abstractC01154uA05.A0a() || abstractC01154uA05.A0g() || abstractC01154uA05.A0b()) {
                zA0D = A0D(abstractC01154uA05, this.A08.A00.A0D(r23), r23, j);
            }
            layoutParams = abstractC01154uA05.A0H.getLayoutParams();
            if (layoutParams == null) {
                c01004d = (C01004d) this.A08.generateDefaultLayoutParams();
                abstractC01154uA05.A0H.setLayoutParams(c01004d);
            } else if (!this.A08.checkLayoutParams(layoutParams)) {
                c01004d = (C01004d) this.A08.generateLayoutParams(layoutParams);
                abstractC01154uA05.A0H.setLayoutParams(c01004d);
            } else if (A0A[0].length() == 16) {
                A0A[4] = "WeHbAL2DpvJL4iRMn0O7hIhaGbvumhB7";
                c01004d = (C01004d) layoutParams;
            }
            c01004d.A00 = abstractC01154uA05;
            c01004d.A02 = !z2 && zA0D;
            return abstractC01154uA05;
            throw new RuntimeException();
        }
        throw new IndexOutOfBoundsException(A04(271, 22, 0) + r23 + A04(12, 1, 99) + r23 + A04(21, 14, 104) + this.A08.A0s.A03() + this.A08.A1I());
    }

    public final List<AbstractC01154u> A0J() {
        return this.A07;
    }

    public final void A0K() {
        int size = this.A06.size();
        for (int i = 0; i < size; i++) {
            this.A06.get(i).A0M();
        }
        int i2 = this.A05.size();
        for (int scrapCount = 0; scrapCount < i2; scrapCount++) {
            this.A05.get(scrapCount).A0M();
        }
        ArrayList<AbstractC01154u> arrayList = this.A02;
        String[] strArr = A0A;
        String str = strArr[2];
        String str2 = strArr[1];
        int scrapCount2 = str.charAt(0);
        int cachedCount = str2.charAt(0);
        if (scrapCount2 != cachedCount) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0A;
        strArr2[7] = "w7WcMXH384MQxArKBWq9tfOfmOANhXYh";
        strArr2[6] = "ji6HgViVTGyvfONq8Vqt8Uaju4D1iJHU";
        if (arrayList != null) {
            int changedScrapCount = arrayList.size();
            for (int scrapCount3 = 0; scrapCount3 < changedScrapCount; scrapCount3++) {
                this.A02.get(scrapCount3).A0M();
            }
        }
    }

    public final void A0L() {
        this.A05.clear();
        ArrayList<AbstractC01154u> arrayList = this.A02;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    public final void A0M() {
        int size = this.A06.size();
        for (int r2 = 0; r2 < size; r2++) {
            C01004d c01004d = (C01004d) this.A06.get(r2).A0H.getLayoutParams();
            if (c01004d != null) {
                c01004d.A01 = true;
            }
        }
    }

    public final void A0N() {
        if (this.A08.A04 != null && this.A08.A04.A0A()) {
            int size = this.A06.size();
            for (int r4 = 0; r4 < size; r4++) {
                AbstractC01154u abstractC01154u = this.A06.get(r4);
                int i = A0A[0].length();
                if (i != 16) {
                    throw new RuntimeException();
                }
                String[] strArr = A0A;
                strArr[2] = "kx9etu5Uswf3mlSSd54JM5SDJxoMGNTv";
                strArr[1] = "kxxNK4Rys8aPJuu822sP3fs8sDM7v1G0";
                if (abstractC01154u != null) {
                    abstractC01154u.A0T(6);
                    abstractC01154u.A0Y(null);
                }
            }
            return;
        }
        A06();
    }

    public final void A0O() {
        int r1;
        if (this.A08.A06 != null) {
            AbstractC00994c abstractC00994c = this.A08.A06;
            if (A0A[0].length() == 16) {
                String[] strArr = A0A;
                strArr[2] = "kSelswvDf1EbxUzrii1mBr6dHJR0d4zj";
                strArr[1] = "kcuGN1lunmBh6z5P1vsNJWvgiUTpOK0Q";
                r1 = abstractC00994c.A00;
            }
            throw new RuntimeException();
        }
        r1 = 0;
        int extraCache = this.A03;
        this.A00 = extraCache + r1;
        int extraCache2 = this.A06.size();
        for (int r4 = extraCache2 - 1; r4 >= 0; r4--) {
            int size = this.A06.size();
            String[] strArr2 = A0A;
            String str = strArr2[2];
            String str2 = strArr2[1];
            int i = str.charAt(0);
            int extraCache3 = str2.charAt(0);
            if (i != extraCache3) {
                throw new RuntimeException();
            }
            String[] strArr3 = A0A;
            strArr3[2] = "kpxxdOz3cEfo3MLV8RPQuR2Jasv2n6jF";
            strArr3[1] = "kgO1H2GjmHeLX2ZusVi9gFRUJKE1zGI0";
            int extraCache4 = this.A00;
            if (size > extraCache4) {
                A07(r4);
            } else {
                return;
            }
        }
    }

    public final void A0P() {
        this.A05.clear();
        A06();
    }

    public final void A0Q(int r1) {
        this.A03 = r1;
        A0O();
    }

    public final void A0R(int r5, int r6) {
        int size = this.A06.size();
        for (int r2 = 0; r2 < size; r2++) {
            AbstractC01154u abstractC01154u = this.A06.get(r2);
            if (abstractC01154u != null) {
                int cachedCount = abstractC01154u.A03;
                if (cachedCount >= r5) {
                    abstractC01154u.A0W(r6, true);
                }
            }
        }
    }

    public final void A0S(int r11, int r12) {
        int r8;
        int r7;
        int r6;
        if (r11 < r12) {
            r8 = r11;
            r7 = r12;
            r6 = -1;
        } else {
            r8 = r12;
            r7 = r11;
            r6 = 1;
        }
        int size = this.A06.size();
        for (int i = 0; i < size; i++) {
            AbstractC01154u abstractC01154u = this.A06.get(i);
            if (abstractC01154u != null) {
                int start = abstractC01154u.A03;
                if (start >= r8) {
                    int start2 = abstractC01154u.A03;
                    if (start2 > r7) {
                        continue;
                    } else {
                        int r9 = abstractC01154u.A03;
                        String[] strArr = A0A;
                        String str = strArr[5];
                        String str2 = strArr[3];
                        int end = str.charAt(0);
                        int start3 = str2.charAt(0);
                        if (end == start3) {
                            throw new RuntimeException();
                        }
                        String[] strArr2 = A0A;
                        strArr2[2] = "kvvW4F2OCwdEIl1qwIuxYVFpmp0ugJY5";
                        strArr2[1] = "kzcCp2wTfEGQm2KGuN32b5oIYABnQWPG";
                        if (r9 == r11) {
                            int start4 = r12 - r11;
                            abstractC01154u.A0W(start4, false);
                        } else {
                            abstractC01154u.A0W(r6, false);
                        }
                    }
                } else {
                    continue;
                }
            }
        }
    }

    public final void A0T(int r5, int r6) {
        int positionEnd;
        int r3 = r5 + r6;
        for (int i = this.A06.size() - 1; i >= 0; i--) {
            AbstractC01154u abstractC01154u = this.A06.get(i);
            if (abstractC01154u != null && (positionEnd = abstractC01154u.A03) >= r5 && positionEnd < r3) {
                abstractC01154u.A0T(2);
                A07(i);
            }
        }
    }

    public final void A0U(int r5, int r6, boolean z) {
        int r3 = r5 + r6;
        int removedEnd = this.A06.size();
        for (int i = removedEnd - 1; i >= 0; i--) {
            AbstractC01154u abstractC01154u = this.A06.get(i);
            if (abstractC01154u != null) {
                int removedEnd2 = abstractC01154u.A03;
                if (removedEnd2 >= r3) {
                    int removedEnd3 = -r6;
                    abstractC01154u.A0W(removedEnd3, z);
                } else {
                    int removedEnd4 = abstractC01154u.A03;
                    if (removedEnd4 >= r5) {
                        abstractC01154u.A0T(8);
                        A07(i);
                    }
                }
            }
        }
    }

    public final void A0V(View view) {
        AbstractC01154u abstractC01154uA0F = ED.A0F(view);
        abstractC01154uA0F.A0F = null;
        abstractC01154uA0F.A0G = false;
        abstractC01154uA0F.A0O();
        A0b(abstractC01154uA0F);
    }

    public final void A0W(View view) {
        AbstractC01154u abstractC01154uA0F = ED.A0F(view);
        if (abstractC01154uA0F.A0k(12) || !abstractC01154uA0F.A0f() || this.A08.A21(abstractC01154uA0F)) {
            boolean zA0b = abstractC01154uA0F.A0b();
            if (A0A[0].length() != 16) {
                throw new RuntimeException();
            }
            String[] strArr = A0A;
            strArr[5] = "cscHAR4ImnAFzAxZJ9yqjMNa91RcN8Vb";
            strArr[3] = "pspTzLDNU823NSI2ymIgIumCpfqVQlal";
            if (!zA0b || abstractC01154uA0F.A0c() || this.A08.A04.A0A()) {
                abstractC01154uA0F.A0X(this, false);
                this.A05.add(abstractC01154uA0F);
                return;
            }
            throw new IllegalArgumentException(A04(43, 122, 32) + this.A08.A1I());
        }
        if (this.A02 == null) {
            this.A02 = new ArrayList<>();
        }
        abstractC01154uA0F.A0X(this, true);
        this.A02.add(abstractC01154uA0F);
    }

    public final void A0X(View view) {
        AbstractC01154u abstractC01154uA0F = ED.A0F(view);
        if (abstractC01154uA0F.A0e()) {
            this.A08.removeDetachedView(view, false);
        }
        if (abstractC01154uA0F.A0d()) {
            abstractC01154uA0F.A0S();
        } else if (abstractC01154uA0F.A0i()) {
            abstractC01154uA0F.A0O();
        }
        A0b(abstractC01154uA0F);
    }

    public final void A0Y(C4Q c4q, C4Q c4q2, boolean z) {
        A0P();
        A0H().A08(c4q, c4q2, z);
    }

    public final void A0Z(C4j c4j) {
        C4j c4j2 = this.A01;
        if (c4j2 != null) {
            c4j2.A04();
        }
        this.A01 = c4j;
        if (c4j != null) {
            c4j.A07(this.A08.getAdapter());
        }
    }

    public final void A0a(AbstractC01134s abstractC01134s) {
        this.A04 = abstractC01134s;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:41:0x00e3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:44:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:51:0x0113  */
    /* JADX WARN: Code duplicated, block: B:58:0x0128 A[LOOP:0: B:45:0x00f3->B:58:0x0128, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:59:0x012b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0135  */
    /* JADX WARN: Code duplicated, block: B:68:0x0109 A[EDGE_INSN: B:68:0x0109->B:48:0x0109 BREAK  A[LOOP:0: B:45:0x00f3->B:58:0x0128], SYNTHETIC] */
    public final void A0b(AbstractC01154u abstractC01154u) {
        boolean transientStatePreventsRecycling;
        int r5;
        String[] strArr;
        boolean transientStatePreventsRecycling2;
        int size;
        boolean transientStatePreventsRecycling3;
        boolean transientStatePreventsRecycling4;
        int r2;
        boolean transientStatePreventsRecycling5;
        if (abstractC01154u.A0d() || abstractC01154u.A0H.getParent() != null) {
            throw new IllegalArgumentException(A04(293, 56, 52) + abstractC01154u.A0d() + A04(0, 12, 75) + (abstractC01154u.A0H.getParent() != null) + this.A08.A1I());
        }
        boolean zA0e = abstractC01154u.A0e();
        String[] strArr2 = A0A;
        if (strArr2[2].charAt(0) != strArr2[1].charAt(0)) {
            throw new RuntimeException();
        }
        A0A[4] = "QZZbfikyhDCMiV1imXgamooHNWBI4VfH";
        if (!zA0e) {
            if (abstractC01154u.A0h()) {
                throw new IllegalArgumentException(A04(430, 110, 12) + this.A08.A1I());
            }
            boolean zA09 = abstractC01154u.A09();
            if (this.A08.A04 != null && zA09) {
                boolean transientStatePreventsRecycling6 = this.A08.A04.A0B(abstractC01154u);
                if (transientStatePreventsRecycling6) {
                    transientStatePreventsRecycling = true;
                } else {
                    transientStatePreventsRecycling = false;
                }
            } else {
                transientStatePreventsRecycling = false;
            }
            boolean z = false;
            boolean z2 = false;
            if (transientStatePreventsRecycling) {
                r5 = this.A00;
                strArr = A0A;
                if (strArr[2].charAt(0) != strArr[1].charAt(0)) {
                    A0A[4] = "JXkbPmQXP2BcwiEI3FqqjfiGok6rwhAB";
                    if (r5 > 0) {
                        transientStatePreventsRecycling2 = abstractC01154u.A0k(526);
                        if (!transientStatePreventsRecycling2) {
                            size = this.A06.size();
                            if (size >= this.A00) {
                                A07(0);
                                size--;
                            }
                            transientStatePreventsRecycling3 = ED.A1E;
                            if (transientStatePreventsRecycling3) {
                                transientStatePreventsRecycling4 = this.A08.A02.A05(abstractC01154u.A03);
                                if (!transientStatePreventsRecycling4) {
                                    r2 = size - 1;
                                    while (r2 >= 0) {
                                        int targetCacheIndex = this.A06.get(r2).A03;
                                        transientStatePreventsRecycling5 = this.A08.A02.A05(targetCacheIndex);
                                        if (!transientStatePreventsRecycling5) {
                                            break;
                                            break;
                                        }
                                        r2--;
                                    }
                                    size = r2 + 1;
                                }
                            }
                            this.A06.add(size, abstractC01154u);
                            z = true;
                        }
                    }
                } else {
                    A0A[4] = "iMRb6lH7bzEtCSJD4TfZYArDATXy6kqw";
                    if (r5 > 0) {
                        transientStatePreventsRecycling2 = abstractC01154u.A0k(526);
                        if (!transientStatePreventsRecycling2) {
                            size = this.A06.size();
                            if (size >= this.A00) {
                                A07(0);
                                size--;
                            }
                            transientStatePreventsRecycling3 = ED.A1E;
                            if (transientStatePreventsRecycling3) {
                                transientStatePreventsRecycling4 = this.A08.A02.A05(abstractC01154u.A03);
                                if (!transientStatePreventsRecycling4) {
                                    r2 = size - 1;
                                    while (r2 >= 0) {
                                        int targetCacheIndex2 = this.A06.get(r2).A03;
                                        transientStatePreventsRecycling5 = this.A08.A02.A05(targetCacheIndex2);
                                        if (!transientStatePreventsRecycling5) {
                                            break;
                                            break;
                                        }
                                        r2--;
                                    }
                                    size = r2 + 1;
                                }
                            }
                            this.A06.add(size, abstractC01154u);
                            z = true;
                        }
                    }
                }
                if (!z) {
                    A0d(abstractC01154u, true);
                    z2 = true;
                }
            } else {
                boolean transientStatePreventsRecycling7 = abstractC01154u.A0j();
                if (transientStatePreventsRecycling7) {
                    r5 = this.A00;
                    strArr = A0A;
                    if (strArr[2].charAt(0) != strArr[1].charAt(0)) {
                        A0A[4] = "JXkbPmQXP2BcwiEI3FqqjfiGok6rwhAB";
                        if (r5 > 0) {
                            transientStatePreventsRecycling2 = abstractC01154u.A0k(526);
                            if (!transientStatePreventsRecycling2) {
                                size = this.A06.size();
                                if (size >= this.A00 && size > 0) {
                                    A07(0);
                                    size--;
                                }
                                transientStatePreventsRecycling3 = ED.A1E;
                                if (transientStatePreventsRecycling3 && size > 0) {
                                    transientStatePreventsRecycling4 = this.A08.A02.A05(abstractC01154u.A03);
                                    if (!transientStatePreventsRecycling4) {
                                        r2 = size - 1;
                                        while (r2 >= 0) {
                                            int targetCacheIndex3 = this.A06.get(r2).A03;
                                            transientStatePreventsRecycling5 = this.A08.A02.A05(targetCacheIndex3);
                                            if (!transientStatePreventsRecycling5) {
                                                break;
                                            } else {
                                                r2--;
                                            }
                                        }
                                        size = r2 + 1;
                                    }
                                }
                                this.A06.add(size, abstractC01154u);
                                z = true;
                            }
                        }
                    } else {
                        A0A[4] = "iMRb6lH7bzEtCSJD4TfZYArDATXy6kqw";
                        if (r5 > 0) {
                            transientStatePreventsRecycling2 = abstractC01154u.A0k(526);
                            if (!transientStatePreventsRecycling2) {
                                size = this.A06.size();
                                if (size >= this.A00) {
                                    A07(0);
                                    size--;
                                }
                                transientStatePreventsRecycling3 = ED.A1E;
                                if (transientStatePreventsRecycling3) {
                                    transientStatePreventsRecycling4 = this.A08.A02.A05(abstractC01154u.A03);
                                    if (!transientStatePreventsRecycling4) {
                                        r2 = size - 1;
                                        while (r2 >= 0) {
                                            int targetCacheIndex4 = this.A06.get(r2).A03;
                                            transientStatePreventsRecycling5 = this.A08.A02.A05(targetCacheIndex4);
                                            if (!transientStatePreventsRecycling5) {
                                                break;
                                                break;
                                            }
                                            r2--;
                                        }
                                        size = r2 + 1;
                                    }
                                }
                                this.A06.add(size, abstractC01154u);
                                z = true;
                            }
                        }
                    }
                    if (!z) {
                        A0d(abstractC01154u, true);
                        z2 = true;
                    }
                }
            }
            this.A08.A0t.A0B(abstractC01154u);
            if (!z && !z2 && zA09) {
                abstractC01154u.A08 = null;
                return;
            }
            return;
        }
        throw new IllegalArgumentException(A04(349, 81, 79) + abstractC01154u + this.A08.A1I());
    }

    public final void A0c(AbstractC01154u abstractC01154u) {
        if (abstractC01154u.A0G) {
            this.A02.remove(abstractC01154u);
        } else {
            this.A05.remove(abstractC01154u);
        }
        abstractC01154u.A0F = null;
        abstractC01154u.A0G = false;
        abstractC01154u.A0O();
    }

    public final void A0d(AbstractC01154u abstractC01154u, boolean z) {
        ED.A0s(abstractC01154u);
        if (abstractC01154u.A0k(16384)) {
            abstractC01154u.A0U(0, 16384);
            C3H.A0B(abstractC01154u.A0H, null);
        }
        if (z) {
            A0B(abstractC01154u);
        }
        abstractC01154u.A08 = null;
        A0H().A09(abstractC01154u);
    }
}
