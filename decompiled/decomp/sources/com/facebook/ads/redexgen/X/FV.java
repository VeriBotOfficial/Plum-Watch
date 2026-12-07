package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.text.Layout;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class FV {
    public final float A00;
    public final float A01;
    public final float A02;
    public final float A03;
    public final float A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final int A09;
    public final Bitmap A0A;
    public final Layout.Alignment A0B;
    public final CharSequence A0C;
    public final boolean A0D;

    public FV(Bitmap bitmap, float f, int r18, float f2, int r20, float f3, float f4) {
        this(null, null, bitmap, f2, 0, r20, f, r18, Integer.MIN_VALUE, Float.MIN_VALUE, f3, f4, false, -16777216);
    }

    public FV(CharSequence charSequence) {
        this(charSequence, null, Float.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE);
    }

    public FV(CharSequence charSequence, Layout.Alignment alignment, float f, int r15, int r16, float f2, int r18, float f3) {
        this(charSequence, alignment, f, r15, r16, f2, r18, f3, false, -16777216);
    }

    public FV(CharSequence charSequence, Layout.Alignment alignment, float f, int r19, int r20, float f2, int r22, float f3, int r24, float f4) {
        this(charSequence, alignment, null, f, r19, r20, f2, r22, r24, f4, f3, Float.MIN_VALUE, false, -16777216);
    }

    public FV(CharSequence charSequence, Layout.Alignment alignment, float f, int r19, int r20, float f2, int r22, float f3, boolean z, int r25) {
        this(charSequence, alignment, null, f, r19, r20, f2, r22, Integer.MIN_VALUE, Float.MIN_VALUE, f3, Float.MIN_VALUE, z, r25);
    }

    public FV(CharSequence charSequence, Layout.Alignment alignment, Bitmap bitmap, float f, int r5, int r6, float f2, int r8, int r9, float f3, float f4, float f5, boolean z, int r14) {
        this.A0C = charSequence;
        this.A0B = alignment;
        this.A0A = bitmap;
        this.A01 = f;
        this.A06 = r5;
        this.A05 = r6;
        this.A02 = f2;
        this.A07 = r8;
        this.A03 = f4;
        this.A00 = f5;
        this.A0D = z;
        this.A09 = r14;
        this.A08 = r9;
        this.A04 = f3;
    }
}
