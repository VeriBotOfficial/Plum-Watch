package com.facebook.ads.internal.view;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.redexgen.X.AbstractC0500Ls;
import com.facebook.ads.redexgen.X.C00271d;
import com.facebook.ads.redexgen.X.C0424In;
import com.facebook.ads.redexgen.X.C0477Ku;
import com.facebook.ads.redexgen.X.C0498Lq;
import com.facebook.ads.redexgen.X.C0551Nt;
import com.facebook.ads.redexgen.X.C1M;
import com.facebook.ads.redexgen.X.C1X;
import com.facebook.ads.redexgen.X.EnumC0486Ld;
import com.facebook.ads.redexgen.X.InterfaceC0499Lr;
import com.facebook.ads.redexgen.X.InterfaceC0501Lt;
import com.facebook.ads.redexgen.X.LV;
import com.facebook.ads.redexgen.X.ME;
import com.facebook.ads.redexgen.X.PB;
import com.facebook.ads.redexgen.X.T3;
import com.facebook.ads.redexgen.X.ViewOnClickListenerC0506Ly;
import com.facebook.ads.redexgen.X.YA;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class FullScreenAdToolbar extends AbstractC0500Ls {
    public static byte[] A09;
    public static String[] A0A = {"elaUgpg", "xyZ5KhWZZkOCw26QnbyRE89VYXYHkT38", "j2Hg99bd5kkvFLrtwtqoGvtE7T", "FtK0h2Y990QReQxCoMrwn7Y", "09p430KvfvIa5D7TMMbG57be7BWhVuc0", "4K9Dg6G4rdQDm1ubILJxRl9GbBVTjarc", "MQsbPX4", "ODYsITK"};
    public static final int A0B;
    public static final int A0C;
    public static final int A0D;
    public static final int A0E;
    public static final int A0F;
    public C0498Lq A00;
    public InterfaceC0499Lr A01;
    public InterfaceC0499Lr A02;
    public boolean A03;
    public final RelativeLayout A04;
    public final C0424In A05;
    public final InterfaceC0501Lt A06;
    public final ME A07;
    public final PB A08;

    public static String A02(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A09, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 113);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A09 = new byte[]{-26, 15, 18, 22, 8, -61, -28, 7, 56, 75, 86, 85, 88, 90, 6, 39, 74, 77, 72, 72, 69, 59, 58, 75};
    }

    static {
        A03();
        int r2 = (int) (C0477Ku.A02 * 10.0f);
        A0B = r2;
        int r1 = (int) (C0477Ku.A02 * 16.0f);
        A0F = r1;
        A0D = r1 - r2;
        A0E = (r1 * 2) - r2;
        A0C = (int) (C0477Ku.A02 * 4.0f);
    }

    public FullScreenAdToolbar(YA ya, InterfaceC0501Lt interfaceC0501Lt, C0424In c0424In, int r10) {
        super(ya);
        this.A01 = null;
        this.A03 = true;
        this.A06 = interfaceC0501Lt;
        this.A05 = c0424In;
        setGravity(16);
        ME me = new ME(ya, r10);
        this.A07 = me;
        me.setContentDescription(A02(0, 8, 50));
        me.setActionClickListener(new ViewOnClickListenerC0506Ly(this));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int r1 = A0D;
        layoutParams.setMargins(r1, r1, A0E, r1);
        addView(me, layoutParams);
        RelativeLayout relativeLayout = new RelativeLayout(ya);
        this.A04 = relativeLayout;
        LinearLayout.LayoutParams containerParams = new LinearLayout.LayoutParams(0, -2);
        containerParams.weight = 1.0f;
        PB pb = new PB(ya);
        this.A08 = pb;
        LV.A0G(1006, pb);
        LinearLayout.LayoutParams toolbarActionViewParams = new LinearLayout.LayoutParams(-2, -2);
        toolbarActionViewParams.gravity = 17;
        pb.setLayoutParams(toolbarActionViewParams);
        relativeLayout.addView(pb);
        addView(relativeLayout, containerParams);
    }

    public FullScreenAdToolbar(YA ya, InterfaceC0501Lt interfaceC0501Lt, C0424In c0424In, int r4, int r5) {
        this(ya, interfaceC0501Lt, c0424In, r4);
        A09(ya, r5);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0500Ls
    public final void A04() {
        InterfaceC0499Lr interfaceC0499Lr = this.A01;
        if (interfaceC0499Lr != null) {
            this.A02 = interfaceC0499Lr;
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0500Ls
    public final void A05() {
        this.A01 = getToolbarListener();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0500Ls
    public final void A06(C1M c1m, boolean z) {
        boolean z2 = this.A03;
        int r2 = c1m.A04(z2);
        this.A08.A02(c1m.A0A(z2), r2);
        this.A00.setIconColors(r2);
        this.A00.setContentDescription(A02(8, 9, 117));
        this.A07.A02(c1m, z2, z);
        if (z2) {
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-1778384896, 0});
            gradientDrawable.setCornerRadius(0.0f);
            LV.A0S(this, gradientDrawable);
            LV.A0Q(this.A00, 0, -16777216, A0C);
            return;
        }
        LV.A0M(this, 0);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0500Ls
    public final boolean A07() {
        return this.A07.A03();
    }

    public final void A08(C1X c1x, String str, int r6) {
        this.A07.setInitialUnskippableSeconds(r6);
        C0498Lq c0498Lq = this.A00;
        if (c0498Lq != null) {
            c0498Lq.setAdDetails(c1x, str, this.A05, this.A06);
        }
    }

    public final void A09(YA ya, int r7) {
        C0498Lq c0498Lq = this.A00;
        if (c0498Lq != null) {
            LV.A0J(c0498Lq);
            this.A00.removeAllViews();
        }
        this.A00 = new C0498Lq(ya, r7);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        int r0 = A0F;
        layoutParams.setMargins(0, r0 / 2, r0 / 2, r0 / 2);
        addView(this.A00, layoutParams);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0500Ls
    public View getDetailsContainer() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0500Ls
    public int getToolbarActionMode() {
        return this.A07.getToolbarActionMode();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0500Ls
    public int getToolbarHeight() {
        return AbstractC0500Ls.A00;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0500Ls
    public InterfaceC0499Lr getToolbarListener() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0500Ls
    public void setAdReportingVisible(boolean z) {
        this.A00.setVisibility(z ? 0 : 8);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0500Ls
    public void setCTAClickListener(View.OnClickListener onClickListener) {
        this.A08.setOnClickListener(onClickListener);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0500Ls
    public void setCTAClickListener(T3 t3) {
        this.A08.setOnClickListener(C0551Nt.A03(t3, A02(17, 7, 104)));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0500Ls
    public void setFullscreen(boolean z) {
        this.A03 = z;
    }

    public void setOnlyPageDetails(C1X c1x) {
        if (c1x != null) {
            this.A08.setPageDetails(c1x);
        } else {
            this.A08.A01();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0500Ls
    public void setPageDetails(C1X c1x, String str, int r6, C00271d c00271d) {
        this.A07.setInitialUnskippableSeconds(r6);
        this.A08.setPageDetails(c1x);
        C0498Lq c0498Lq = this.A00;
        if (c0498Lq != null) {
            c0498Lq.setAdDetails(c1x, str, this.A05, this.A06);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0500Ls
    public void setPageDetailsVisible(boolean z) {
        this.A04.removeAllViews();
        if (z) {
            RelativeLayout relativeLayout = this.A04;
            PB pb = this.A08;
            if (A0A[4].charAt(4) != '3') {
                throw new RuntimeException();
            }
            String[] strArr = A0A;
            strArr[2] = "uYrc95dj4mq6YR3RipRhNZPjST";
            strArr[3] = "ufyXPPKrvmASdIniU0CJIS9";
            relativeLayout.addView(pb);
        }
        ME me = this.A07;
        String[] strArr2 = A0A;
        if (strArr2[2].length() == strArr2[3].length()) {
            me.setToolbarMessageEnabled(!z);
        } else {
            A0A[1] = "RoBBOPMqmB8G6B1FErbRchWOJuWn3pgq";
            me.setToolbarMessageEnabled(!z);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0500Ls
    public void setProgress(float f) {
        this.A07.setProgress(f);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0500Ls
    public void setProgressClickListener(View.OnClickListener onClickListener) {
        this.A07.setProgressClickListener(onClickListener);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0500Ls
    public void setProgressImage(EnumC0486Ld enumC0486Ld) {
        this.A07.setProgressImage(enumC0486Ld);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0500Ls
    public void setProgressImmediate(float f) {
        this.A07.setProgressImmediate(f);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0500Ls
    public void setProgressSpinnerInvisible(boolean z) {
        this.A07.setProgressSpinnerInvisible(z);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0500Ls
    public void setToolbarActionMessage(String str) {
        this.A07.setToolbarMessage(str);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0500Ls
    public void setToolbarActionMode(int r2) {
        this.A07.setToolbarActionMode(r2);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0500Ls
    public void setToolbarListener(InterfaceC0499Lr interfaceC0499Lr) {
        this.A02 = interfaceC0499Lr;
    }
}
