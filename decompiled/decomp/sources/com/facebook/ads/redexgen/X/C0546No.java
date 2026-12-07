package com.facebook.ads.redexgen.X;

import android.content.res.Resources;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.No, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0546No extends LinearLayout {
    public static byte[] A04;
    public static String[] A05 = {"lF8IVPZcS3mZAefsIaNZ6E9xMmjOqdH7", "idkW2", "HbWJiF6R60B06srsOI5ot4Pv3KsUxfPN", "7f3O1w3Qg3dv0DYXPvEPDd2nNc", "nnNATfNTHr6hSEkqMWy2MP3i9vksRg0T", "pai30RxYeYeDatKriEp6xPPXjxDmZE6E", "MhBAxeK5XElhMNsb", "N4hTYih9SgQSzhMEA04rsaAJRIerHLwS"};
    public static final float A06;
    public static final int A07;
    public static final int A08;
    public final TextView A00;
    public final TextView A01;
    public final TextView A02;
    public final boolean A03;

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 69);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        if (A05[4].charAt(18) != 'y') {
            throw new RuntimeException();
        }
        String[] strArr = A05;
        strArr[7] = "1IRXFHeJ8iEaedLhZkECOAxJLr3083z4";
        strArr[2] = "dqFSPFlearJtxV8PFi6iCQhpIdVpxh77";
        A04 = new byte[]{-33, -30, -30, -29, -14, -33, -25, -22, -15};
    }

    static {
        A01();
        float f = Resources.getSystem().getDisplayMetrics().density;
        A06 = f;
        A08 = (int) (6.0f * f);
        A07 = (int) (f * 8.0f);
    }

    public C0546No(YA ya, C1M c1m, boolean z, int r11, int r12, int r13) {
        super(ya);
        setOrientation(1);
        TextView textView = new TextView(ya);
        this.A02 = textView;
        LV.A0X(textView, true, r11);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        int r2 = A08;
        textView.setLineSpacing(r2, 1.0f);
        TextView textView2 = new TextView(ya);
        this.A01 = textView2;
        TextView textView3 = new TextView(ya);
        this.A00 = textView3;
        LV.A0X(textView3, false, r12);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setLineSpacing(r2, 1.0f);
        boolean zA0z = IP.A0z(ya);
        this.A03 = zA0z;
        int r3 = zA0z ? -2 : -1;
        ViewGroup.LayoutParams titleParams = new LinearLayout.LayoutParams(r3, -2);
        addView(textView, titleParams);
        ViewGroup.LayoutParams titleParams2 = new LinearLayout.LayoutParams(r3, -2);
        addView(textView2, titleParams2);
        textView2.setVisibility(8);
        A02(c1m, z);
        LinearLayout.LayoutParams titleParams3 = new LinearLayout.LayoutParams(r3, -2);
        titleParams3.setMargins(0, r13, 0, 0);
        addView(textView3, titleParams3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0546No(YA ya, C1M c1m, boolean z, boolean z2, boolean z3) {
        int r4 = z2 ? 18 : 22;
        int r5 = z2 ? 14 : 16;
        int r6 = A07;
        this(ya, c1m, z, r4, r5, z3 ? r6 / 2 : r6);
    }

    public final void A02(C1M c1m, boolean z) {
        this.A02.setTextColor(c1m.A06(z));
        this.A01.setTextColor(c1m.A04(z));
        this.A00.setTextColor(c1m.A05(z));
    }

    public final void A03(String str, String str2, String str3, boolean z, boolean z2) {
        int r3 = 1;
        boolean z3 = !TextUtils.isEmpty(str);
        boolean z4 = !TextUtils.isEmpty(str2);
        TextView textView = this.A02;
        if (!z3) {
            str = str2;
        }
        textView.setText(str);
        if (str3 != null) {
            this.A01.setText(str3);
        }
        TextView textView2 = this.A00;
        if (!z3) {
            str2 = A00(0, 0, 28);
        }
        textView2.setText(str2);
        if (A05[4].charAt(18) != 'y') {
            throw new RuntimeException();
        }
        A05[4] = "cGsHRNQKRzUTXMDBZCyzngEN4Bg1pclE";
        int r1 = 3;
        if (!z3 || !z4) {
            TextView textView3 = this.A02;
            if (z) {
                r1 = 2;
            } else if (z2) {
                r1 = 4;
            }
            textView3.setMaxLines(r1);
            return;
        }
        this.A02.setMaxLines(z ? 1 : 2);
        TextView textView4 = this.A00;
        if (!z) {
            r3 = z2 ? 3 : 2;
        }
        textView4.setMaxLines(r3);
    }

    public TextView getDescriptionTextView() {
        return this.A00;
    }

    public TextView getTitleTextView() {
        return this.A02;
    }

    public void setAlignment(int r2) {
        if (this.A03) {
            setGravity(r2);
        }
        this.A02.setGravity(r2);
        this.A00.setGravity(r2);
    }

    public void setCTAClickListener(T3 t3) {
        ViewOnClickListenerC0550Ns viewOnClickListenerC0550NsA03 = C0551Nt.A03(t3, A00(0, 9, 57));
        this.A02.setOnClickListener(viewOnClickListenerC0550NsA03);
        this.A00.setOnClickListener(viewOnClickListenerC0550NsA03);
        this.A01.setOnClickListener(viewOnClickListenerC0550NsA03);
    }

    public void setDescriptionVisibility(int r2) {
        this.A00.setVisibility(r2);
    }
}
