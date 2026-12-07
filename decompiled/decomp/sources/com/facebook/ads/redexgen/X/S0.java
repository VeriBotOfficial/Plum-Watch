package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class S0 extends AbstractC01044h {
    public static byte[] A0H;
    public static String[] A0I = {"vVts3290hN8iYOphvTtUHsw8p", "g", "QXZRYfiopoOIgyOb", "uRY3EBcOhcPzIFCW", "1yhQGC5wOot73mjsntHrCCOy6H7", "ngPHprqJPXgJBcmGEhNrmzVf2B4dA5Oh", "DCeBbFrEMIUsiq6", "addqTveDrmk"};
    public OM A02;
    public C0609Qb A04;
    public List<PC> A05;
    public boolean A09;
    public final int A0A;
    public final Context A0B;
    public final ZC A0C;
    public final AbstractC01104p A0D;
    public final Set<Integer> A0G = new HashSet();
    public boolean A08 = true;
    public boolean A06 = true;
    public boolean A07 = true;
    public int A01 = -1;
    public float A00 = 0.0f;
    public final OQ A0F = new S3(this);
    public OO A03 = new S2(this);
    public final OP A0E = new S1(this);

    public static String A05(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0H, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 126);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        A0H = new byte[]{-26, -6, -7, -12, 4, -11, -15, -26, -2, 4, -22, -13, -26, -25, -15, -22, -23, 4, -11, -26, -9, -26, -14, 7, 17, 29, 4, 7, 16, 17, 18, 29, 20, 7, 2, 3, 13, 29, 14, -1, 16, -1, 11, -5, -12, -15, -6, -14, -22, 4, -15, -22, -5, -22, -15, 4, -11, -26, -9, -26, -14};
    }

    static {
        A08();
    }

    public S0(C2O c2o, int r4, List<PC> list, C0609Qb c0609Qb, Bundle bundle) {
        this.A0C = c2o.getLayoutManager();
        this.A0A = r4;
        this.A05 = list;
        this.A04 = c0609Qb;
        this.A0D = new ZB(c2o.getContext());
        this.A0B = c2o.getContext();
        c2o.A1k(this);
        A0D(bundle);
    }

    private AbstractC0667Sk A03(int r2, int r3) {
        return A04(r2, r3, true);
    }

    private AbstractC0667Sk A04(int r7, int r8, boolean z) {
        AbstractC0667Sk abstractC0667Sk = null;
        while (r7 <= r8) {
            AbstractC0667Sk abstractC0667Sk2 = (AbstractC0667Sk) this.A0C.A1q(r7);
            if (abstractC0667Sk2 == null || abstractC0667Sk2.A16()) {
                return null;
            }
            boolean zA0b = A0b(abstractC0667Sk2);
            int i = A0I[2].length();
            if (i != 16) {
                throw new RuntimeException();
            }
            A0I[0] = "";
            if (abstractC0667Sk == null && abstractC0667Sk2.A17() && zA0b && !this.A0G.contains(Integer.valueOf(r7)) && (!z || A0I(abstractC0667Sk2, this.A0A))) {
                abstractC0667Sk = abstractC0667Sk2;
            }
            if (abstractC0667Sk2.A17() && !zA0b) {
                A0C(r7, false);
            }
            r7++;
        }
        return abstractC0667Sk;
    }

    private void A06() {
        if (!this.A07) {
            return;
        }
        int lastVisibleItem = this.A0C.A28();
        int firstVisibleItem = this.A0C.A29();
        AbstractC0667Sk abstractC0667SkA03 = A03(lastVisibleItem, firstVisibleItem);
        if (abstractC0667SkA03 != null) {
            abstractC0667SkA03.A14();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A07() {
        int r1 = this.A0C.A27();
        if (r1 != -1) {
            int curPos = this.A05.size();
            if (r1 < curPos - 1) {
                int curPos2 = r1 + 1;
                A0V(curPos2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A09(int r4) {
        AbstractC0667Sk abstractC0667SkA04 = A04(r4 + 1, this.A0C.A29(), false);
        if (abstractC0667SkA04 != null) {
            abstractC0667SkA04.A14();
            A0V(((Integer) abstractC0667SkA04.getTag(-1593835536)).intValue());
        }
    }

    private void A0A(int r1, int r2) {
        while (r1 <= r2) {
            A0T(r1);
            r1++;
        }
    }

    private final void A0B(int r1, int r2) {
        A0S(r1);
        A0S(r2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0C(int r3, boolean z) {
        if (z) {
            this.A0G.add(Integer.valueOf(r3));
        } else {
            this.A0G.remove(Integer.valueOf(r3));
        }
    }

    private void A0D(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        this.A00 = bundle.getFloat(A05(43, 18, 39), 0.0f);
        this.A07 = bundle.getBoolean(A05(0, 23, 39), true);
        this.A08 = bundle.getBoolean(A05(23, 20, 64), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A0H() {
        return IP.A2H(this.A0B) || this.A0A == 1;
    }

    public static boolean A0I(AbstractC0553Nv abstractC0553Nv, int r8) {
        int allowedAreaMaxX;
        int furthestX;
        if (r8 != 2) {
            allowedAreaMaxX = (int) (((abstractC0553Nv.getWidth() + C0477Ku.A03.widthPixels) * 1.3f) / 2.0f);
        } else {
            int r3 = C0477Ku.A03.widthPixels;
            if (A0I[5].charAt(29) != '5') {
                throw new RuntimeException();
            }
            A0I[0] = "Sny8hSa0LYjBAej7q";
            allowedAreaMaxX = r3 - 1;
        }
        if (r8 == 2) {
            furthestX = 1;
        } else {
            int r1 = C0477Ku.A03.widthPixels;
            int allowedAreaMinX = abstractC0553Nv.getWidth();
            furthestX = (int) (((r1 - allowedAreaMinX) * 0.7f) / 2.0f);
        }
        float x = abstractC0553Nv.getX();
        int allowedAreaMinX2 = abstractC0553Nv.getWidth();
        return ((int) (x + ((float) allowedAreaMinX2))) <= allowedAreaMaxX && abstractC0553Nv.getX() >= ((float) furthestX);
    }

    private boolean A0J(AbstractC0667Sk abstractC0667Sk) {
        if (!this.A08 || !abstractC0667Sk.A17()) {
            return false;
        }
        this.A08 = false;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC01044h
    public void A0L(ED ed, int r3) {
        super.A0L(ed, r3);
        if (r3 == 0) {
            this.A09 = true;
            A06();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC01044h
    public void A0M(ED ed, int r4, int r5) {
        super.A0M(ed, r4, r5);
        this.A09 = false;
        if (this.A06) {
            this.A09 = true;
            A06();
            this.A06 = false;
        }
        int lastVisibleItem = this.A0C.A28();
        int firstVisibleItem = this.A0C.A29();
        A0B(lastVisibleItem, firstVisibleItem);
        A0A(lastVisibleItem, firstVisibleItem);
        A0W(lastVisibleItem, firstVisibleItem, r4);
    }

    public final OO A0N() {
        return this.A03;
    }

    public final OP A0O() {
        return this.A0E;
    }

    public final OQ A0P() {
        return this.A0F;
    }

    public final void A0Q() {
        this.A01 = -1;
        int i = this.A0C.A29();
        for (int r3 = this.A0C.A28(); r3 <= i && r3 >= 0; r3++) {
            AbstractC0667Sk abstractC0667Sk = (AbstractC0667Sk) this.A0C.A1q(r3);
            if (abstractC0667Sk != null && abstractC0667Sk.A16()) {
                this.A01 = r3;
                abstractC0667Sk.A13();
                return;
            }
        }
    }

    public final void A0R() {
        AbstractC0667Sk abstractC0667Sk = (AbstractC0667Sk) this.A0C.A1q(this.A01);
        if (abstractC0667Sk != null && this.A01 >= 0) {
            abstractC0667Sk.A14();
        }
    }

    public final void A0S(int r6) {
        AbstractC0667Sk abstractC0667Sk = (AbstractC0667Sk) this.A0C.A1q(r6);
        if (abstractC0667Sk == null || A0b(abstractC0667Sk)) {
            return;
        }
        String[] strArr = A0I;
        if (strArr[6].length() == strArr[7].length()) {
            throw new RuntimeException();
        }
        A0I[0] = "Vxamqv9qm4zlsVVB8";
        A0a(abstractC0667Sk, false);
    }

    public final void A0T(int r4) {
        List<PC> list;
        AbstractC0667Sk abstractC0667Sk = (AbstractC0667Sk) this.A0C.A1q(r4);
        if (abstractC0667Sk == null) {
            return;
        }
        if (A0b(abstractC0667Sk)) {
            A0a(abstractC0667Sk, true);
        }
        if (A0J(abstractC0667Sk) && (list = this.A05) != null) {
            this.A0F.setVolume(list.get(((Integer) abstractC0667Sk.getTag(-1593835536)).intValue()).A03().A0D().A09() ? 0.0f : 1.0f);
        }
    }

    public final void A0U(int r1) {
        A0A(r1, r1);
    }

    public final void A0V(int r3) {
        this.A0D.A0A(r3);
        this.A0C.A1L(this.A0D);
    }

    public final void A0W(int r3, int r4, int r5) {
        if (!A0H() || this.A02 == null) {
            return;
        }
        int recomputeFrom = this.A0C.A27();
        if (recomputeFrom == -1) {
            recomputeFrom = r5 < 0 ? r3 : r4;
        }
        this.A02.AG4(recomputeFrom);
    }

    public final void A0X(Bundle bundle) {
        bundle.putFloat(A05(43, 18, 39), this.A00);
        bundle.putBoolean(A05(0, 23, 39), this.A07);
        bundle.putBoolean(A05(23, 20, 64), this.A08);
    }

    public void A0Y(View view, boolean z) {
        view.setAlpha(z ? 1.0f : 0.5f);
    }

    public final void A0Z(OM om) {
        this.A02 = om;
    }

    public void A0a(AbstractC0667Sk abstractC0667Sk, boolean z) {
        if (A0H()) {
            A0Y(abstractC0667Sk, z);
        }
        if (z) {
            return;
        }
        boolean zA16 = abstractC0667Sk.A16();
        String[] strArr = A0I;
        if (strArr[6].length() == strArr[7].length()) {
            throw new RuntimeException();
        }
        A0I[2] = "slnyAJQBNPORwedJ";
        if (zA16) {
            abstractC0667Sk.A13();
        }
    }

    public boolean A0b(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        return ((float) rect.width()) / ((float) view.getWidth()) >= 0.15f;
    }
}
