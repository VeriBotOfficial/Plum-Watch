package com.facebook.ads.redexgen.X;

import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC0681Sy extends AbstractC0553Nv {
    public static byte[] A06;
    public static String[] A07 = {"1qM0UqBuKeNFs4931PZdKXfB5ZchECK5", "3ZSmcCEAG5Dz0dWrJNlp2MNszP7YT25A", "Vrvau7r1HMpQKQXhvyVkTfJZAsfHOW4A", "oVRoE2FdK0le1s2SfNIozg00Kc9sH4MP", "npYoVlwUwM4clRwIxvjz9nauDkw8jySV", "7Yuh663Y", "kkRlGGIMUj7iwn7pYEfT9Vq54HRzcbQk", "UynwTjbvMY6JmtelA"};
    public static final int A08;
    public static final int A09;
    public static final int A0A;
    public static final int A0B;
    public static final int A0C;
    public static final int A0D;
    public static final int A0E;
    public static final int A0F;
    public static final int A0G;
    public static final int A0H;
    public K2 A00;
    public JX A01;
    public JT A02;
    public final AbstractC0881aS A03;
    public final C1D A04;
    public final NR A05;

    public static String A0C(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 22);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0D() {
        A06 = new byte[]{9, 5, 7, 68, 12, 11, 9, 15, 8, 5, 5, 1, 68, 11, 14, 25, 68, 3, 4, 30, 15, 24, 25, 30, 3, 30, 3, 11, 6, 68, 9, 6, 3, 9, 1, 15, 14, 92, 75, 89, 79, 92, 74, 75, 74, 113, 88, 71, 74, 75, 65};
    }

    static {
        A0D();
        A0B = (int) (C0477Ku.A02 * 48.0f);
        A0F = (int) (C0477Ku.A02 * 16.0f);
        A08 = (int) (C0477Ku.A02 * 4.0f);
        A0E = (int) (C0477Ku.A02 * 44.0f);
        A0C = (int) (C0477Ku.A02 * 8.0f);
        A0D = (int) (C0477Ku.A02 * 12.0f);
        A0H = (int) (C0477Ku.A02 * 12.0f);
        A0G = (int) (C0477Ku.A02 * 26.0f);
        int r1 = C00522d.A01(-1, 77);
        A09 = r1;
        A0A = C00522d.A01(r1, 90);
    }

    public AbstractC0681Sy(C0557Nz c0557Nz, boolean z) {
        super(c0557Nz, z);
        AbstractC0881aS abstractC0881aSA04 = c0557Nz.A04();
        this.A03 = abstractC0881aSA04;
        this.A04 = abstractC0881aSA04.A0v();
        this.A05 = A0B(c0557Nz);
        AbstractC0500Ls abstractC0500LsA08 = c0557Nz.A08();
        if (abstractC0500LsA08 != null) {
            abstractC0500LsA08.setLayoutParams(new RelativeLayout.LayoutParams(-1, abstractC0500LsA08.getToolbarHeight()));
            abstractC0500LsA08.setPageDetailsVisible(false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:14:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:17:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:9:0x005c  */
    private C0682Sz A0B(C0557Nz c0557Nz) {
        String strA0C;
        C0682Sz c0682Sz;
        boolean z;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        if (!c0557Nz.A04().A0O().equals(A0C(37, 14, 56))) {
            if (A07[5].length() != 7) {
                A07[7] = "aLegEIjbGKC4WYI41vdDU1g9u";
                strA0C = A0C(0, 37, 124);
                YA yaA05 = c0557Nz.A05();
                int r8 = A0B;
                if (this.A04.A0E().A00() == C1I.A05) {
                    z = true;
                } else {
                    z = false;
                }
                c0682Sz = new C0682Sz(yaA05, r8, z, getColors(), this.A04.A0F().A06(), strA0C, c0557Nz.A06(), c0557Nz.A09(), c0557Nz.A0B(), c0557Nz.A07(), c0557Nz.A04().A0x());
                this.A02 = new JT(c0682Sz, 400, 100, 0);
                LV.A0K(c0682Sz);
                c0682Sz.A0C(c0557Nz.A00());
                if (IP.A0z(c0557Nz.A05())) {
                    c0682Sz.A0B();
                    if (c0557Nz.A08() != null) {
                        c0557Nz.A08().setCTAClickListener(getCtaButton());
                    }
                }
                addView(c0682Sz, layoutParams);
                c0682Sz.getCTAButton().A0A(this.A03, c0557Nz.A08());
                return c0682Sz;
            }
            throw new RuntimeException();
        }
        EnumC0594Pm enumC0594Pm = EnumC0594Pm.A04;
        if (A07[7].length() != 22) {
            String[] strArr = A07;
            strArr[6] = "Ca3psE1IPVUhCMreDaAATfbsplsRsoNT";
            strArr[1] = "q1VyT2b1NhDnFBLs9y9UP0y4iho0jP8D";
            strA0C = enumC0594Pm.A02();
            YA yaA06 = c0557Nz.A05();
            int r9 = A0B;
            if (this.A04.A0E().A00() == C1I.A05) {
                z = true;
            } else {
                z = false;
            }
            c0682Sz = new C0682Sz(yaA06, r9, z, getColors(), this.A04.A0F().A06(), strA0C, c0557Nz.A06(), c0557Nz.A09(), c0557Nz.A0B(), c0557Nz.A07(), c0557Nz.A04().A0x());
            this.A02 = new JT(c0682Sz, 400, 100, 0);
            LV.A0K(c0682Sz);
            c0682Sz.A0C(c0557Nz.A00());
            if (IP.A0z(c0557Nz.A05())) {
                c0682Sz.A0B();
                if (c0557Nz.A08() != null) {
                    c0557Nz.A08().setCTAClickListener(getCtaButton());
                }
            }
            addView(c0682Sz, layoutParams);
            c0682Sz.getCTAButton().A0A(this.A03, c0557Nz.A08());
            return c0682Sz;
        }
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0553Nv
    public void A0z(C1D c1d, String str, double d, Bundle bundle) {
        super.A0z(c1d, str, d, bundle);
        this.A05.setInfo(c1d.A0E(), c1d.A0F(), str, this.A03.A0z().A01(), null);
    }

    public final int A12(AbstractC0500Ls abstractC0500Ls) {
        return abstractC0500Ls == null ? AbstractC0500Ls.A00 : abstractC0500Ls.getToolbarHeight();
    }

    public void A13() {
        View expandableLayout = getAdDetailsView().getExpandableLayout();
        if (expandableLayout != null) {
            K2 k2 = new K2(true);
            this.A00 = k2;
            JX jx = this.A01;
            if (jx != null) {
                k2.A0I(jx);
            }
            C1M c1mA01 = this.A03.A0u().A01();
            this.A00.A0I(new JV(getAdDetailsView().getCTAButton(), 300, -1, c1mA01.A09(true)));
            int r2 = A09;
            int r0 = A0A;
            int r1 = A08;
            Drawable drawableA08 = LV.A08(r2, r0, r1);
            Drawable startDrawable = LV.A05(c1mA01.A08(true), r1);
            this.A00.A0I(new JY(getAdDetailsView().getCTAButton(), 300, drawableA08, startDrawable));
            this.A00.A0I(new JW(expandableLayout, 150, false));
            this.A00.A0H(2300);
        }
    }

    public AbstractC0881aS getAdDataBundle() {
        return this.A03;
    }

    public JT getAdDetailsAnimation() {
        return this.A02;
    }

    public NR getAdDetailsView() {
        return this.A05;
    }

    public C1D getAdInfo() {
        return this.A04;
    }

    public K2 getAnimationPlugin() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0553Nv, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        getAdDetailsView().A0C(configuration.orientation);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int r7, int r8, int r9, int r10) {
        super.onLayout(z, r7, r8, r9, r10);
        View expandableLayout = getAdDetailsView().getExpandableLayout();
        if (expandableLayout == null || !z) {
            return;
        }
        JX jx = this.A01;
        if (A07[2].charAt(30) != '4') {
            throw new RuntimeException();
        }
        A07[0] = "AO2Vor543jhYYkt1oYijcT7buZTkR3eI";
        if (jx == null) {
            JX jx2 = new JX(expandableLayout, 300, expandableLayout.getHeight(), 0);
            this.A01 = jx2;
            this.A00.A0I(jx2);
            this.A00.A0G();
        }
    }
}
