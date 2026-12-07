package com.facebook.ads.redexgen.X;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class NR extends LinearLayout {
    public static byte[] A06;
    public static String[] A07 = {"cmzsI0MqV", "rmZj6bXGr2Mc3k6GGfUNTI8ab", "Oqa2BQOYUIgPEQnUKqUaSgjmS1hAy2aw", "VbR8t651F3u5xAC0yd", "KwIIB1PdAD0xOvkamO3Meu", "6KEr", "QBka00Gf2XeExLF7IYa6e3", ""};
    public static final LinearLayout.LayoutParams A08;
    public final int A00;
    public final View.OnClickListener A01;
    public final RelativeLayout A02;
    public final YA A03;
    public final T3 A04;
    public final Ni A05;

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 49);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        byte[] bArr = {9, 12, 12, 13, 28, 9, 17, 20, 27};
        if (A07[1].length() != 25) {
            throw new RuntimeException();
        }
        A07[2] = "W8PIFEgMaUlhByfzvyeLgAFdtcDk8ZOz";
        A06 = bArr;
    }

    public abstract void A0C(int r1);

    static {
        A01();
        A08 = new LinearLayout.LayoutParams(-2, -2);
    }

    public NR(YA ya, int r16, C1M c1m, boolean z, String str, InterfaceC0417If interfaceC0417If, InterfaceC0501Lt interfaceC0501Lt, C0609Qb c0609Qb, LN ln, C1R c1r) {
        super(ya);
        LV.A0K(this);
        this.A03 = ya;
        this.A00 = r16;
        Ni ni = new Ni(ya);
        this.A05 = ni;
        LV.A0M(ni, 0);
        LV.A0K(ni);
        T3 t3 = new T3(ya, str, c1m, z, interfaceC0417If, interfaceC0501Lt, c0609Qb, ln, c1r);
        this.A04 = t3;
        LV.A0G(1001, t3);
        this.A01 = C0551Nt.A03(t3, A00(0, 9, 119));
        RelativeLayout relativeLayout = new RelativeLayout(ya);
        this.A02 = relativeLayout;
        relativeLayout.setLayoutParams(A08);
        LV.A0K(relativeLayout);
    }

    public void A09() {
    }

    public void A0A() {
    }

    public void A0B() {
        this.A05.setOnClickListener(this.A01);
    }

    public final T3 getCTAButton() {
        return this.A04;
    }

    public View getExpandableLayout() {
        return null;
    }

    public final ImageView getIconView() {
        return this.A05;
    }

    public void setInfo(C1K c1k, C1N c1n, String str, String str2, NV nv) {
        this.A04.setCta(c1n, str, new HashMap(), nv);
        T8 t8 = new T8(this.A05, this.A03);
        int r0 = this.A00;
        t8.A05(r0, r0).A07(str2);
    }

    public void setTitleMaxLines(int r1) {
    }
}
