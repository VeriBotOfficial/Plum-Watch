package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.adapters.datamodels.AdInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7I, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7I extends AbstractC0686Td implements PH {
    public static byte[] A0N;
    public static String[] A0O = {"jpfQHsJU1lQWxp7CXlwdVdxcmzkEjD3g", "zEjz0M8mBGIlVid6uM60nN2wm9TWrUGD", "N1PpSZkKdQQSk7AxXPBdtL04F7CB9SRH", "NsCDsqdLjA318x1fHEY8u0Kcg9miAoAi", "WmIcjMDFfLwNDk", "", "Zb94j8IQkKLdVAKFmXIR3eGQpuAhW41l", "pxOHyfKHQ8aixQeNEjeruqZzDXsiYM9P"};
    public static final int A0P;
    public static final int A0Q;
    public static final int A0R;
    public static final int A0S;
    public int A00;
    public int A01;
    public int A02;
    public RelativeLayout A03;
    public F0 A04;
    public C6Q A05;
    public C2O A06;
    public NR A07;
    public C0540Nh A08;
    public S0 A09;
    public AbstractC0608Qa A0A;
    public C0609Qb A0B;
    public String A0C;
    public List<PC> A0D;
    public final int A0E;
    public final C1M A0F;
    public final YA A0G;
    public final LN A0H;
    public final InterfaceC0501Lt A0I;
    public final C0557Nz A0J;
    public final PI A0K;
    public final PI A0L;
    public final C0438Jb A0M;

    public static String A07(int r4, int r5, int r6) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0N, r4, r4 + r5);
        for (int r7 = 0; r7 < bArrCopyOfRange.length; r7++) {
            int r3 = (bArrCopyOfRange[r7] - r6) - 14;
            if (A0O[0].charAt(17) == 'P') {
                throw new RuntimeException();
            }
            A0O[5] = "";
            bArrCopyOfRange[r7] = (byte) r3;
        }
        return new String(bArrCopyOfRange);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private void A0B() {
        int r3;
        int r4;
        int r1;
        int r2 = getResources().getConfiguration().orientation;
        int r5 = C0477Ku.A03.widthPixels;
        int r6 = C0477Ku.A03.heightPixels;
        if (r2 == 1) {
            r3 = Math.min(r5 - (A0Q * 4), r6 / 2);
            r4 = (r5 - r3) / 8;
            r1 = r4 * 4;
            this.A0K.setVisibility(8);
            this.A0L.setVisibility(8);
        } else {
            r3 = Math.min(r6, r5);
            r4 = (r5 - r3) / 2;
            r1 = r4;
            A09();
        }
        C2O c2o = this.A06;
        if (c2o == null) {
            Log.e(A07(61, 17, 7), A07(0, 28, 11));
            onDestroy();
            return;
        }
        C0657Rz fullscreenCarouselRecyclerViewAdapter = c2o.getFullscreenCarouselRecyclerViewAdapter();
        if (fullscreenCarouselRecyclerViewAdapter != null) {
            fullscreenCarouselRecyclerViewAdapter.A0F(r3, r4, r1);
            fullscreenCarouselRecyclerViewAdapter.A06();
        }
    }

    public static void A0C() {
        byte[] bArr = {94, -117, -117, -120, -117, 57, 124, -117, 126, 122, -115, -126, -121, -128, 57, 124, 122, -117, -120, -114, -116, 126, -123, 57, -113, -126, 126, -112, 89, -122, -122, -125, -122, 52, -117, 124, 125, -128, 121, 52, 119, 117, -122, -125, -119, -121, 121, -128, 52, 119, 117, -122, 120, 52, 119, 124, 117, -126, 123, 121, 66, 91, 87, 86, -118, 121, 126, 122, -125, 120, 122, 99, 122, -119, -116, -124, -121, -128, -97, -94, -99, -94, -97, -78, -97, -99, -96, -77, -84, -94, -86, -93, -33, -21, -23, -86, -30, -35, -33, -31, -34, -21, -21, -25, -86, -35, -32, -17, -86, -27, -22, -16, -31, -18, -17, -16, -27, -16, -27, -35, -24, -86, -33, -24, -27, -33, -25, -31, -32};
        if (A0O[0].charAt(17) == 'P') {
            throw new RuntimeException();
        }
        A0O[0] = "0pXVmbGKHAzIVbBBK7Eyv6Mrdc2f0VIY";
        A0N = bArr;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private final void A0E(int r22, Bundle bundle) {
        boolean z = r22 == 1;
        this.A03 = new RelativeLayout(getContext());
        C0682Sz c0682Sz = new C0682Sz(this.A0G, 0, this.A0D.get(0).A03().A0E().A00() == C1I.A05, this.A0F, super.A0A.A0v().A0F().A06(), A07(92, 37, 110), getAdEventManager(), this.A0I, this.A0B, this.A0H, super.A0A.A0x());
        this.A07 = c0682Sz;
        c0682Sz.A0C(z ? 1 : 0);
        this.A03.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.A0A = new C0656Ry(this);
        C0609Qb c0609Qb = new C0609Qb(this, 1, new WeakReference(this.A0A), this.A0G);
        this.A0B = c0609Qb;
        c0609Qb.A0W(this.A01);
        this.A0B.A0X(this.A02);
        C2O c2o = new C2O(this.A0G);
        this.A06 = c2o;
        LV.A0K(c2o);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        this.A09 = new S0(this.A06, r22, this.A0D, this.A0B, bundle);
        if (this.A0C != null) {
            this.A06.setAdapter(new C0657Rz(this.A0G, this.A0D, this.A04, super.A0C, this.A05, this.A0B, this.A0H, getAudienceNetworkListener(), this.A0C, this.A09, this.A0M, super.A0E));
            A0B();
        } else {
            if (A0O[0].charAt(17) == 'P') {
                throw new RuntimeException();
            }
            A0O[5] = "";
            Log.e(A07(61, 17, 7), A07(0, 28, 11));
            onDestroy();
        }
        A0G(this.A09);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(12);
        if (IP.A1X(this.A0G)) {
            InterfaceC0428Ir interfaceC0428IrA0A = this.A0G.A0A();
            C2O c2o2 = this.A06;
            String strA11 = super.A0A.A11();
            if (A0O[4].length() == 17) {
                throw new RuntimeException();
            }
            A0O[5] = "";
            interfaceC0428IrA0A.AGA(c2o2, strA11, false);
        }
        this.A03.addView(this.A06, layoutParams);
        A0A();
        this.A03.addView(this.A08);
        this.A07.setTitleMaxLines(3);
        this.A07.A0A();
        this.A07.A09();
        this.A03.addView(this.A07, layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(9);
        layoutParams3.addRule(15);
        int r5 = A0P;
        layoutParams3.width = r5;
        layoutParams3.height = r5;
        int r4 = A0Q;
        layoutParams3.setMargins(r4, 0, 0, 0);
        layoutParams4.addRule(11);
        layoutParams4.addRule(15);
        layoutParams4.width = r5;
        layoutParams4.height = r5;
        layoutParams4.setMargins(0, 0, r4, 0);
        this.A03.addView(this.A0K, layoutParams3);
        this.A03.addView(this.A0L, layoutParams4);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams5.addRule(12);
        this.A03.addView(this.A0M, layoutParams5);
        A0W(this.A03, true, r22);
        removeView(findViewById(C0547Np.A00));
        if (IP.A2H(this.A0G)) {
            LV.A0M(this, -1);
        } else {
            C0547Np.A00(this.A0J.A05(), this, this.A04.A0v().A0D().A07());
        }
        if (this.A0C != null) {
            this.A07.setInfo(this.A04.A0v().A0E(), this.A04.A0v().A0F(), this.A0C, super.A0A.A0z().A01(), null);
        }
    }

    static {
        A0C();
        A0Q = (int) (C0477Ku.A02 * 8.0f);
        A0R = (int) (C0477Ku.A02 * 8.0f);
        A0S = (int) (C0477Ku.A02 * 12.0f);
        A0P = (int) (C0477Ku.A02 * 42.0f);
    }

    public C7I(YA ya, InterfaceC0417If interfaceC0417If, C6Q c6q, InterfaceC0501Lt interfaceC0501Lt, F0 f0) {
        super(ya, interfaceC0417If, interfaceC0501Lt, f0);
        LN ln = new LN();
        this.A0H = ln;
        this.A00 = -1;
        this.A05 = c6q;
        this.A0G = ya;
        this.A0I = interfaceC0501Lt;
        this.A0E = super.A0A.A13().size();
        this.A0M = new C0438Jb(ya);
        this.A0L = new PI(ya, PG.A04, this);
        this.A0K = new PI(ya, PG.A03, this);
        this.A0J = new C0556Ny(ya, interfaceC0417If, getAudienceNetworkListener(), this.A04, null, this.A0B, ln).A0H(super.A0E).A0K();
        this.A0F = f0.A0u().A01();
        if (IP.A1m(ya)) {
            super.A0E.setProgressSpinnerInvisible(true);
        }
    }

    private void A09() {
        if (this.A00 > 0) {
            this.A0K.setVisibility(0);
        } else {
            this.A0K.setVisibility(8);
        }
        if (this.A00 != this.A0E - 1) {
            PI r3 = this.A0L;
            String[] strArr = A0O;
            if (strArr[7].charAt(14) == strArr[1].charAt(14)) {
                throw new RuntimeException();
            }
            A0O[0] = "6a52QfyEa3IWfhbHGHqjZ8J10HxaoQoC";
            r3.setVisibility(0);
            return;
        }
        this.A0L.setVisibility(8);
    }

    private void A0A() {
        if (this.A08 != null && this.A06 != null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            if (getResources().getConfiguration().orientation == 1) {
                layoutParams.addRule(3, this.A06.getId());
                layoutParams.setMargins(0, A0Q, 0, 0);
            } else {
                layoutParams.addRule(12);
                layoutParams.setMargins(0, 0, 0, A0Q);
            }
            layoutParams.addRule(14);
            this.A08.setLayoutParams(layoutParams);
        }
    }

    private final void A0D() {
        C2O c2o = this.A06;
        if (c2o != null) {
            c2o.removeAllViews();
            this.A06 = null;
        }
        C0540Nh c0540Nh = this.A08;
        if (c0540Nh != null) {
            c0540Nh.removeAllViews();
            this.A08 = null;
        }
        RelativeLayout relativeLayout = this.A03;
        if (A0O[5].length() != 0) {
            throw new RuntimeException();
        }
        A0O[5] = "";
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
    }

    private void A0F(F0 f0) {
        this.A04 = f0;
        this.A0C = f0.A11();
        this.A01 = this.A04.A0C();
        this.A02 = this.A04.A0D();
        List<C1D> listA13 = this.A04.A13();
        List<AdInfo> adInfoList = new ArrayList<>(listA13.size());
        this.A0D = adInfoList;
        for (int r4 = 0; r4 < listA13.size(); r4++) {
            C1D c1d = listA13.get(r4);
            List<PC> list = this.A0D;
            int i = listA13.size();
            list.add(new PC(r4, i, c1d));
        }
    }

    private void A0G(S0 s0) {
        new EE().A0G(this.A06);
        s0.A0Z(new C0655Rx(this));
        C0540Nh c0540Nh = new C0540Nh(this.A0G, super.A05.A01(), this.A0D.size());
        this.A08 = c0540Nh;
        LV.A0K(c0540Nh);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, A0R);
        layoutParams.setMargins(0, A0S, 0, 0);
        this.A08.setLayoutParams(layoutParams);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0686Td
    public final boolean A0c() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0502Lu
    public final void A9C(Intent intent, Bundle bundle, C5J c5j) {
        F0 dataBundle = (F0) intent.getSerializableExtra(A07(78, 14, 48));
        A0X(c5j);
        if (dataBundle != null) {
            A0F(dataBundle);
        }
        A0E(c5j.A0J().getResources().getConfiguration().orientation, bundle);
        c5j.A0N(new C0654Rw(this, c5j));
        int r0 = super.A0A.A0v().A0D().A03();
        if (r0 > 0) {
            A0V(r0);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0686Td, com.facebook.ads.redexgen.X.InterfaceC0502Lu
    public final void ACJ(boolean z) {
        super.ACJ(z);
        S0 s0 = this.A09;
        if (s0 != null) {
            s0.A0Q();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0686Td, com.facebook.ads.redexgen.X.InterfaceC0502Lu
    public final void ACj(boolean z) {
        super.ACj(z);
        S0 s0 = this.A09;
        if (s0 != null) {
            s0.A0R();
        }
    }

    @Override // com.facebook.ads.redexgen.X.PH
    public final void AD6(PG pg) {
        int r2;
        C2O c2o = this.A06;
        if (c2o != null) {
            ZC layoutManager = c2o.getLayoutManager();
            if (pg == PG.A03) {
                int r0 = this.A00;
                r2 = r0 <= 0 ? 0 : r0 - 1;
                layoutManager.A21(this.A06, new C01124r(), r2);
            } else {
                int r3 = this.A00;
                int r1 = this.A0E;
                r2 = r3 >= r1 + (-1) ? r1 - 1 : r3 + 1;
                layoutManager.A21(this.A06, new C01124r(), r2);
            }
            setUpLayoutForCardAtIndex(r2);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0502Lu
    public final void AEt(Bundle bundle) {
        S0 s0 = this.A09;
        if (s0 != null) {
            s0.A0X(bundle);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0686Td
    public int getCloseButtonStyle() {
        return 0;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        Bundle savedInstanceState = new Bundle();
        AEt(savedInstanceState);
        super.onConfigurationChanged(configuration);
        A0B();
        C2O c2o = this.A06;
        if (c2o != null && this.A09 != null) {
            c2o.getLayoutManager().A1t(Math.max(this.A00, 0));
            this.A09.A0U(Math.max(this.A00, 0));
        }
        A0A();
        NR nr = this.A07;
        if (nr != null) {
            nr.A0C(configuration.orientation);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0686Td, com.facebook.ads.redexgen.X.InterfaceC0502Lu
    public final void onDestroy() {
        super.onDestroy();
        if (IP.A1X(this.A0G)) {
            InterfaceC0428Ir interfaceC0428IrA0A = this.A0G.A0A();
            if (A0O[0].charAt(17) == 'P') {
                throw new RuntimeException();
            }
            A0O[4] = "nCvA44nJ0TVVJ";
            interfaceC0428IrA0A.AFz(this.A06);
        }
        if (!TextUtils.isEmpty(this.A0C)) {
            super.A0C.A9J(this.A0C, new NL().A03(this.A0B).A02(this.A0H).A05());
        }
        A0D();
        this.A0B.A0V();
        this.A0B = null;
        this.A0A = null;
        this.A0D = null;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.A0H.A06(this.A0G, motionEvent, this, this);
        return super.onInterceptTouchEvent(motionEvent);
    }

    private void setAdDetailsToolBarClickListener(int r5) {
        InterfaceC0504Lw interfaceC0504Lw;
        if (this.A06 == null || !IP.A0z(this.A0J.A05()) || r5 < 0 || this.A06.getAdapter() == null) {
            return;
        }
        C2O c2o = this.A06;
        String[] strArr = A0O;
        if (strArr[3].charAt(28) == strArr[2].charAt(28)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0O;
        strArr2[7] = "L2Q99TOJcURMOBK7mibMWk3Gkyoj0cp8";
        strArr2[1] = "bh6RAua9XdYQzRZgXDnYUJ30pnvEuGys";
        if (r5 >= c2o.getAdapter().A0D() || (interfaceC0504Lw = (InterfaceC0504Lw) this.A06.A1F(r5)) == null) {
            return;
        }
        interfaceC0504Lw.AF7();
        interfaceC0504Lw.AF5(this.A07);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x0058  */
    public void setUpLayoutForCardAtIndex(int r12) {
        C0540Nh c0540Nh = this.A08;
        if (c0540Nh != null) {
            c0540Nh.A00(r12);
        }
        C1D c1dA0w = this.A04.A0w(r12);
        if (c1dA0w != null && this.A00 != r12) {
            this.A00 = r12;
            if (getResources().getConfiguration().orientation == 2) {
                A09();
            }
            removeView(findViewById(C0547Np.A00));
            if (IP.A2H(this.A0G)) {
                LV.A0M(this, -1);
            } else {
                C0547Np.A00(this.A0J.A05(), this, c1dA0w.A0D().A07());
            }
            if (this.A0C != null) {
                NR nr = this.A07;
                if (A0O[0].charAt(17) == 'P') {
                    throw new RuntimeException();
                }
                A0O[6] = "kFih28rpO37RepskuaJrvvoNb65qRIkh";
                if (nr == null) {
                    Log.e(A07(61, 17, 7), A07(28, 33, 6));
                } else {
                    nr.setInfo(c1dA0w.A0E(), c1dA0w.A0F(), this.A0C, super.A0A.A0z().A01(), null);
                    setAdDetailsToolBarClickListener(r12);
                }
            } else {
                Log.e(A07(61, 17, 7), A07(28, 33, 6));
            }
            if (!TextUtils.isEmpty(c1dA0w.A0D().A08())) {
                this.A0M.setVisibility(0);
            } else {
                this.A0M.setVisibility(8);
            }
        }
    }
}
