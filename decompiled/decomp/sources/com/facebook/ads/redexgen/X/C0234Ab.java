package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ab, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0234Ab extends ZC {
    public static String[] A08 = {"bHvO3zM", "7z8VpEP", "iw2Y0c", "LME8njBPiXs011hhslbtp", "9K0lNzbR5X2b0vS5", "Pt0EnZUFnGQLsNks8pQcEgn0FivkNzUh", "t6anbflpJj2CGicCnIMdWTRCydsD", "D9TL9YTSSd0lWzGeUvgWfvwaUF0YdAOx"};
    public float A00;
    public int A01;
    public int A02;
    public Ai A03;
    public int[] A04;
    public final YA A05;
    public final P5 A06;
    public final P6 A07;

    public C0234Ab(YA ya, P6 p6, P5 p5) {
        super(ya);
        this.A02 = 0;
        this.A00 = 50.0f;
        this.A05 = ya;
        this.A07 = p6;
        this.A06 = p5;
        this.A01 = -1;
        this.A03 = new Ai(this, ya);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00f7  */
    @Override // com.facebook.ads.redexgen.X.AbstractC00994c
    public final void A1J(C01054k c01054k, C01124r c01124r, int r19, int widthMode) {
        int[] r3;
        int mode = View.MeasureSpec.getMode(r19);
        int mode2 = View.MeasureSpec.getMode(widthMode);
        if ((mode == 1073741824 && A2A() == 1) || (mode2 == 1073741824 && A2A() == 0)) {
            super.A1J(c01054k, c01124r, r19, widthMode);
            return;
        }
        int size = View.MeasureSpec.getSize(r19);
        int size2 = View.MeasureSpec.getSize(widthMode);
        if (this.A06.A01(this.A01)) {
            r3 = this.A06.A02(this.A01);
        } else {
            r3 = new int[]{0, 0};
            if (c01124r.A03() >= 1) {
                int r11 = A0W() > 0 ? 1 : A0W();
                for (int i = 0; i < r11; i++) {
                    View viewA1q = A1q(i);
                    if (A08[5].length() != 32) {
                        throw new RuntimeException();
                    }
                    A08[4] = "FajaHWp";
                    if (viewA1q == null) {
                        break;
                    }
                    this.A04 = this.A07.A00(viewA1q, View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                    if (A2A() == 0) {
                        int heightMode = r3[0];
                        int[] r1 = this.A04;
                        r3[0] = heightMode + r1[0];
                        if (i == 0) {
                            int r12 = r1[1] + A0g();
                            if (A08[6].length() != 1) {
                                A08[6] = "o1L5u";
                                r3[1] = r12 + A0d();
                            } else {
                                throw new RuntimeException();
                            }
                        } else {
                            continue;
                        }
                    } else {
                        int r13 = r3[1];
                        int[] r14 = this.A04;
                        if (A08[6].length() != 1) {
                            A08[5] = "6nCDHSOFLCCkeDdRDThHGlolS6KLs45E";
                            r3[1] = r13 + r14[1];
                            if (i == 0) {
                                r3[0] = r14[0] + A0e() + A0f();
                            }
                        } else {
                            A08[3] = "KFvpvLkhCjqU9hzA1pvFB";
                            r3[1] = r13 + r14[1];
                            if (i == 0) {
                                r3[0] = r14[0] + A0e() + A0f();
                            }
                        }
                    }
                }
                int widthMode2 = this.A01;
                if (widthMode2 != -1) {
                    this.A06.A00(widthMode2, r3);
                }
            }
        }
        if (mode == 1073741824) {
            r3[0] = size;
        }
        if (mode2 == 1073741824) {
            r3[1] = size2;
        }
        A13(r3[0], r3[1]);
    }

    @Override // com.facebook.ads.redexgen.X.ZC, com.facebook.ads.redexgen.X.AbstractC00994c
    public final void A1t(int r2) {
        A2F(r2, this.A02);
    }

    @Override // com.facebook.ads.redexgen.X.ZC, com.facebook.ads.redexgen.X.AbstractC00994c
    public final void A21(ED ed, C01124r c01124r, int r4) {
        this.A03.A0A(r4);
        A1L(this.A03);
    }

    public final void A2K(double d) {
        if (d <= 0.0d) {
            d = 1.0d;
        }
        this.A00 = (float) (50.0d / d);
        this.A03 = new Ai(this, this.A05);
    }

    public final void A2L(int r1) {
        this.A01 = r1;
    }

    public final void A2M(int r1) {
        this.A02 = r1;
    }
}
