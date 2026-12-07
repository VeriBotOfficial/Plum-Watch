package com.facebook.ads.redexgen.X;

import android.widget.RelativeLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class N9 extends RelativeLayout {
    public static InterfaceC0501Lt A05;
    public static byte[] A06;
    public static String[] A07 = {"CT308ms2RTF49ixw7iITcI5DvAIGWMXZ", "UVauKq3DlAHpB1vMyeeSD4Us6AaVXCYd", "G3Ivv2DNtSsvdOlvNnw6jHI40eb4uyYL", "qur6nZLrhU9XJET37yOODnXWYcrj37IJ", "OCLfHPrXkMpm02uq88EYR3Uw1JpI2kE3", "KopKmjllEHptdGx3", "mL4xXMXopKoNgp", "1VwEGJcTQNgN7iTbFc9O"};
    public static final int A08;
    public static final int A09;
    public static final int A0A;
    public AbstractC0826Yw A00;
    public YA A01;
    public C00040e A02;
    public TH A03;
    public C0540Nh A04;

    public static String A00(int r4, int r5, int r6) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, r4, r4 + r5);
        int r7 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A07[6].length() == 9) {
                throw new RuntimeException();
            }
            String[] strArr = A07;
            strArr[2] = "hwjeWCnyrgrPOyFOaJyYR4Ki88uO9bQs";
            strArr[0] = "4m7NTkn57B9pIqsgccGzW0RoTzQfESBy";
            if (r7 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[r7] = (byte) ((bArrCopyOfRange[r7] - r6) - 119);
            r7++;
        }
    }

    public static void A02() {
        A06 = new byte[]{-25, 5, 22, 19, 25, 23, 9, 16, -60, -14, 5, 24, 13, 26, 9, -60, 26, 13, 9, 27, -60, 5, 8, 9, 20, 24, 9, 22, -60, 13, 23, 18, -53, 24, -60, 7, 22, 9, 5, 24, 9, 8, -60, 20, 22, 19, 20, 9, 22, 16, 29, -5, -7, 2, -7, 6, -3, -9};
    }

    static {
        A02();
        int r0 = (int) (C0477Ku.A02 * 8.0f);
        A09 = r0;
        A08 = r0 * 10;
        A0A = (int) (C0477Ku.A02 * 15.0f);
        A05 = new TG();
    }

    public N9(YA ya) {
        super(ya);
        this.A01 = ya;
        C00040e c00040e = new C00040e(ya);
        this.A02 = c00040e;
        LV.A0K(c00040e);
        EE ee = new EE();
        this.A00 = ee;
        ee.A0G(this.A02);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        addView(this.A02, layoutParams);
    }

    private ArrayList<PC> A01(AbstractC0881aS abstractC0881aS) {
        if (abstractC0881aS == null) {
            return new ArrayList<>();
        }
        List<C1D> listA13 = abstractC0881aS.A13();
        ArrayList<PC> arrayList = new ArrayList<>(listA13.size());
        for (int r3 = 0; r3 < listA13.size(); r3++) {
            arrayList.add(new PC(r3, listA13.size(), listA13.get(r3)));
        }
        return arrayList;
    }

    public final void A04() {
        this.A02.setAdapter(null);
    }

    public final void A05(UJ uj, int r13) {
        ArrayList<PC> arrayListA01 = A01(uj.A0z());
        this.A02.setCardsInfo(arrayListA01);
        TH th = new TH(this.A01, arrayListA01, uj.A0z(), this.A01.A01().A09(), uj, A05, uj.A0z().A11(), this.A02.getCarouselCardBehaviorHelper(), null);
        this.A03 = th;
        this.A02.setAdapter(th);
        this.A03.A0F(r13 - A08, 16, 0);
        this.A03.A06();
        setupDotsLayout(uj, arrayListA01);
    }

    public final void A06(C0609Qb c0609Qb) {
        TH th = this.A03;
        if (th != null) {
            th.A0G(c0609Qb);
        } else {
            this.A01.A07().A9M(A00(51, 7, 29), C01827x.A1u, new C01837y(A00(0, 51, 45)));
        }
        this.A02.A23(c0609Qb);
    }

    public static InterfaceC0501Lt getDummyListener() {
        return A05;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int r6, int r7, int r8, int r9) {
        TH th;
        if (z && (th = this.A03) != null) {
            th.A0F((r8 - r6) - A08, 16, 0);
        }
        super.onLayout(z, r6, r7, r8, r9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUpLayoutForCardAtIndex(int r2) {
        C0540Nh c0540Nh = this.A04;
        if (c0540Nh != null) {
            c0540Nh.A00(r2);
        }
    }

    private void setupDotsLayout(UJ uj, ArrayList<PC> arrayList) {
        this.A02.getCarouselCardBehaviorHelper().A0Z(new TF(this));
        C0540Nh c0540Nh = new C0540Nh(this.A01, uj.A0z().A0u().A01(), arrayList.size());
        this.A04 = c0540Nh;
        LV.A0K(c0540Nh);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(3, this.A02.getId());
        layoutParams.setMargins(0, A0A, 0, 0);
        addView(this.A04, layoutParams);
    }
}
