package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.text.NumberFormat;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class T7 extends C2S {
    public static byte[] A07;
    public static final int A08;
    public static final int A09;
    public static final int A0A;
    public static final int A0B;
    public static final int A0C;
    public final LinearLayout A00;
    public final RelativeLayout A01;
    public final AbstractC0881aS A02;
    public final YA A03;
    public final InterfaceC0417If A04;
    public final LN A05;
    public final InterfaceC0501Lt A06;

    public static String A03(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 50);
        }
        return new String(bArrCopyOfRange);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 20 out of bounds for length 17
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.restartVar(DebugInfoParser.java:193)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:141)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A05() {
        RelativeLayout relativeLayout = new RelativeLayout(this.A03);
        Ni ni = new Ni(this.A03);
        T8 t8 = new T8(ni, this.A03);
        int r3 = A0C;
        t8.A05(r3, r3).A07(this.A02.A0z().A01());
        ni.setFullCircleCorners(true);
        LV.A0M(ni, 0);
        LV.A0K(ni);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(r3, r3);
        int r4 = A0B;
        layoutParams.setMargins(r4, r4, r4, r4);
        layoutParams.addRule(14);
        relativeLayout.addView(ni, layoutParams);
        TextView textView = new TextView(this.A03);
        LV.A0K(textView);
        textView.setTextColor(this.A02.A0u().A01().A06(true));
        textView.setText(this.A02.A0v().A0E().A06());
        textView.setGravity(17);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(14);
        layoutParams2.addRule(3, ni.getId());
        relativeLayout.addView(textView, layoutParams2);
        LinearLayout linearLayout = new LinearLayout(this.A03);
        LV.A0K(linearLayout);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams3.setMargins(r4, 0, r4, r4);
        layoutParams3.addRule(14);
        layoutParams3.addRule(3, textView.getId());
        relativeLayout.addView(linearLayout, layoutParams3);
        C0542Nk c0542Nk = new C0542Nk(this.A03, A0A, 5, A09, -1);
        c0542Nk.setGravity(16);
        linearLayout.addView(c0542Nk, new LinearLayout.LayoutParams(-2, -1));
        TextView textView2 = new TextView(this.A03);
        textView2.setTextColor(this.A02.A0u().A01().A06(true));
        textView2.setGravity(16);
        textView2.setIncludeFontPadding(false);
        LV.A0X(textView2, false, 14);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -1);
        layoutParams4.leftMargin = A08;
        linearLayout.addView(textView2, layoutParams4);
        if (TextUtils.isEmpty(this.A02.A0v().A0E().A03())) {
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
            c0542Nk.setRating(Float.parseFloat(this.A02.A0v().A0E().A03()));
            if (this.A02.A0v().A0E().A02() != null) {
                textView2.setText(A03(0, 1, 20) + NumberFormat.getNumberInstance().format(Integer.parseInt(this.A02.A0v().A0E().A02())) + A03(1, 1, 41));
            }
        }
        TextView textView3 = new TextView(this.A03);
        textView3.setTextColor(this.A02.A0u().A01().A06(true));
        textView3.setText(this.A02.A0v().A0E().A01());
        textView3.setGravity(17);
        textView3.setPadding(r4, r4, r4, r4);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams5.addRule(14);
        layoutParams5.addRule(3, linearLayout.getId());
        relativeLayout.addView(textView3, layoutParams5);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -1);
        layoutParams6.gravity = 4;
        layoutParams6.weight = 0.8f;
        this.A00.addView(relativeLayout, layoutParams6);
    }

    public static void A06() {
        A07 = new byte[]{110, -124};
    }

    static {
        A06();
        A0B = (int) (C2S.A08 * 12.0f);
        A0C = (int) (C2S.A08 * 84.0f);
        A0A = (int) (C2S.A08 * 14.0f);
        A08 = (int) (C2S.A08 * 8.0f);
        A09 = C00522d.A01(-1, 77);
    }

    public T7(YA ya, AbstractC0881aS abstractC0881aS, InterfaceC0417If interfaceC0417If, InterfaceC0501Lt interfaceC0501Lt) {
        super(ya);
        LN ln = new LN();
        this.A05 = ln;
        this.A03 = ya;
        this.A02 = abstractC0881aS;
        this.A04 = interfaceC0417If;
        this.A06 = interfaceC0501Lt;
        ln.A05();
        setRadius(20.0f);
        setMaxCardElevation(75.0f);
        RelativeLayout relativeLayout = new RelativeLayout(ya);
        this.A01 = relativeLayout;
        C0547Np.A00(ya, relativeLayout, abstractC0881aS.A0v().A0D().A07());
        LinearLayout linearLayout = new LinearLayout(ya);
        this.A00 = linearLayout;
        linearLayout.setOrientation(1);
        A05();
        A04();
        relativeLayout.addView(linearLayout, new RelativeLayout.LayoutParams(-1, -1));
        addView(relativeLayout, new FrameLayout.LayoutParams(-1, -1));
    }

    private void A04() {
        T3 t3 = new T3(this.A03, EnumC0594Pm.A04.A02(), this.A02.A0u().A01(), this.A02.A0v().A0F().A06(), this.A04, this.A06, null, this.A05, this.A02.A0x());
        t3.setViewShowsOverMedia(true);
        LV.A0G(1001, t3);
        t3.setCta(this.A02.A0v().A0F(), this.A02.A11(), new HashMap(), null);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int r1 = A0B;
        t3.setPadding(r1, r1, r1, r1);
        layoutParams.setMargins(r1, r1, r1, r1 * 2);
        this.A00.addView(t3, layoutParams);
    }
}
