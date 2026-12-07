package com.facebook.ads.redexgen.X;

import android.util.AttributeSet;
import android.view.View;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0x, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C00210x extends C1i implements P9 {
    public static byte[] A07;
    public static String[] A08 = {"T7MK6mm4Fzbg8PTMnM4kcHpb21LLpIaw", "PTQtUxKdjysMmbj8hCZsGKEwd1IRWqqZ", "Zw8mt4VncD", "79VYCrnrWW", "2MnAMBnkkiKtyd2cP7mHhabJycDYuMiE", "jaMauIT7sdi", "OgIH7ZaBRtH9hoDgrnw", "xZmsCngT77DU5lblEiekqTVKPqNdsast"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public InterfaceC0507Lz A04;
    public boolean A05;
    public final C0234Ab A06;

    public static String A01(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 28);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A07 = new byte[]{-6, -7, -37, -20, -14, -16, -50, -13, -20, -7, -14, -16, -17};
    }

    static {
        A03();
    }

    public C00210x(YA ya) {
        super(ya);
        this.A03 = -1;
        this.A02 = -1;
        this.A01 = 0;
        this.A00 = 0;
        this.A05 = false;
        this.A06 = new C0234Ab(ya, new P6(), new P5());
        A02();
    }

    public C00210x(YA ya, AttributeSet attributeSet) {
        super(ya, attributeSet);
        this.A03 = -1;
        this.A02 = -1;
        this.A01 = 0;
        this.A00 = 0;
        this.A05 = false;
        this.A06 = new C0234Ab(ya, new P6(), new P5());
        A02();
    }

    public C00210x(YA ya, AttributeSet attributeSet, int r6) {
        super(ya, attributeSet, r6);
        this.A03 = -1;
        this.A02 = -1;
        this.A01 = 0;
        this.A00 = 0;
        this.A05 = false;
        this.A06 = new C0234Ab(ya, new P6(), new P5());
        A02();
    }

    private int A00(int r8) {
        int r6 = this.A00 * 2;
        int measuredWidth = getMeasuredWidth();
        int spacing = getPaddingLeft();
        int r5 = (measuredWidth - spacing) - r6;
        int itemSize = getAdapter().A0D();
        int numFullItems = 0;
        int spacing2 = Integer.MAX_VALUE;
        while (spacing2 > r8) {
            numFullItems++;
            if (numFullItems >= itemSize) {
                return r8;
            }
            int spacing3 = numFullItems * r6;
            spacing2 = (int) ((r5 - spacing3) / (numFullItems + 0.333f));
        }
        return spacing2;
    }

    private void A02() {
        this.A06.A2E(0);
        setLayoutManager(this.A06);
        setSaveEnabled(false);
        setSnapDelegate(this);
        LV.A0K(this);
    }

    private void A04(int r4, int r5) {
        if (r4 == this.A03 && r5 == this.A02) {
            return;
        }
        this.A03 = r4;
        if (A08[1].charAt(11) == 'q') {
            throw new RuntimeException();
        }
        A08[6] = "hNBaptvkpj";
        this.A02 = r5;
        if (this.A04 != null) {
            throw new NullPointerException(A01(0, 13, 111));
        }
    }

    @Override // com.facebook.ads.redexgen.X.C1i
    public final void A23(int r2, boolean z) {
        super.A23(r2, z);
        A04(r2, 0);
    }

    @Override // com.facebook.ads.redexgen.X.P9
    public final int A7b(int r4) {
        int r2 = Math.abs(r4);
        int scrollXAbs = ((C1i) this).A06;
        if (r2 <= scrollXAbs) {
            return 0;
        }
        int r1 = this.A01;
        if (r1 == 0) {
            return 1;
        }
        int scrollXAbs2 = 1 + (r2 / r1);
        return scrollXAbs2;
    }

    public int getChildSpacing() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.ED, android.view.View
    public final void onMeasure(int r5, int r6) {
        int height;
        int itemSize;
        super.onMeasure(r5, r6);
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.A05) {
            int r1 = (int) C0477Ku.A02;
            int verticalPadding = IP.A0E(getContext());
            height = (r1 * verticalPadding) + paddingTop;
        } else {
            int verticalPadding2 = getMeasuredWidth();
            height = Math.round(verticalPadding2 / 1.91f);
        }
        int verticalPadding3 = View.MeasureSpec.getMode(r6);
        switch (verticalPadding3) {
            case Integer.MIN_VALUE:
                int verticalPadding4 = View.MeasureSpec.getSize(r6);
                height = Math.min(verticalPadding4, height);
                break;
            case 1073741824:
                height = View.MeasureSpec.getSize(r6);
                break;
        }
        int height2 = height - paddingTop;
        if (this.A05) {
            int verticalPadding5 = C0503Lv.A09;
            itemSize = Math.min(verticalPadding5, height2);
        } else {
            itemSize = A00(height2);
        }
        int height3 = getMeasuredWidth();
        int verticalPadding6 = itemSize + paddingTop;
        setMeasuredDimension(height3, verticalPadding6);
        if (!this.A05) {
            int verticalPadding7 = this.A00;
            setChildWidth((verticalPadding7 * 2) + itemSize);
        }
    }

    @Override // com.facebook.ads.redexgen.X.ED
    public void setAdapter(C4Q c4q) {
        this.A06.A2L(c4q == null ? -1 : c4q.hashCode());
        super.setAdapter(c4q);
    }

    public void setChildSpacing(int r1) {
        this.A00 = r1;
    }

    public void setChildWidth(int r7) {
        this.A01 = r7;
        int measuredWidth = getMeasuredWidth();
        int pageWidth = getPaddingLeft();
        int r2 = measuredWidth - pageWidth;
        int pageWidth2 = getPaddingRight();
        int r3 = r2 - pageWidth2;
        C0234Ab c0234Ab = this.A06;
        int pageWidth3 = this.A01;
        c0234Ab.A2M((r3 - pageWidth3) / 2);
        C0234Ab c0234Ab2 = this.A06;
        int pageWidth4 = this.A01;
        c0234Ab2.A2K(((double) pageWidth4) / ((double) measuredWidth));
    }

    public void setCurrentPosition(int r2) {
        A23(r2, false);
    }

    public void setOnPageChangedListener(InterfaceC0507Lz interfaceC0507Lz) {
        this.A04 = interfaceC0507Lz;
    }

    public void setShowTextInCarousel(boolean z) {
        this.A05 = z;
    }
}
