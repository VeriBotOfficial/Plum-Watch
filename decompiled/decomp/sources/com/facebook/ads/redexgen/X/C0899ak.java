package com.facebook.ads.redexgen.X;

import android.content.res.Resources;
import android.widget.LinearLayout;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.facebook.ads.internal.settings.AdInternalSettings;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ak, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0899ak<NativeViewabilityLogger> implements InterfaceC00120o {
    public static byte[] A0G;
    public static String[] A0H = {"1VlIdrj3fRAASVh0IRQbA", "AKXoeI10d8PJONEXEmQHjWIEkAB2E", "HfXt1ktTFXNYFvURT1ePpe", "VNbNAjzqH3UXN3t9RrTP5z6I5Qa6gPQJ", "DeawL9PzUIlDumNdtXISYTaSpfy6P3Cj", "KNbO6MhxkLbBAZAqlm1H7U8Ouut8mEhI", "i536pd2CEb7n0lc", "TelURl5RBqiFivFSJRRvco6RCKborqoX"};
    public static final String A0I;
    public InterfaceC00200w A00;
    public C0887aY A01;
    public F6 A02;
    public C0313Dz A03;
    public InterfaceC0417If A04;
    public NE A06;
    public TA A07;
    public AnonymousClass95 A08;
    public AbstractC0608Qa A09;
    public C0609Qb A0A;
    public String A0C;
    public boolean A0D = false;
    public boolean A0E = false;
    public boolean A0F = false;
    public LN A05 = new LN();
    public Boolean A0B = false;

    public static String A08(int r3, int r4, int r5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0G, r3, r3 + r4);
        for (int r6 = 0; r6 < bArrCopyOfRange.length; r6++) {
            bArrCopyOfRange[r6] = (byte) ((bArrCopyOfRange[r6] - r5) - 19);
            if (A0H[2].length() == 29) {
                throw new RuntimeException();
            }
            String[] strArr = A0H;
            strArr[3] = "viF0h1063r6cbXDqGfnWrC6qPBVBGzAv";
            strArr[7] = "3ywSXssJKLxMazlfVUMLvW6ymO505mlb";
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0A() {
        A0G = new byte[]{-28, -16, -18, -81, -25, -30, -28, -26, -29, -16, -16, -20, -81, -30, -27, -12, -81, -29, -30, -17, -17, -26, -13, -81, -28, -19, -22, -28, -20, -26, -27, -24, -39, -20, -24, -93, -36, -24, -31, -32, -68, -69, -83, 116, 127};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private void A0E(C8G c8g, C00411s c00411s) {
        C0889aa c0889aaA00 = C0889aa.A00(this.A03, c00411s.A03());
        this.A0C = c0889aaA00.A6N();
        if (C00090k.A06(this.A03, c0889aaA00, this.A04)) {
            this.A03.A0E().A4H();
            this.A00.ABm(this, JG.A00(AdErrorType.NO_FILL));
            return;
        }
        this.A06 = new FE(this, c0889aaA00);
        TA ta = new TA(this.A03, (WeakReference<NE>) new WeakReference(this.A06), c8g.A04(), A6N());
        this.A07 = ta;
        ta.A0G(c8g.A07(), c8g.A08());
        C0900al c0900al = new C0900al(this);
        C0313Dz c0313Dz = this.A03;
        InterfaceC0417If interfaceC0417If = this.A04;
        TA ta2 = this.A07;
        C0887aY c0887aY = new C0887aY(c0313Dz, interfaceC0417If, ta2, ta2.getViewabilityChecker(), c0900al);
        this.A01 = c0887aY;
        c0887aY.A08(c0889aaA00);
        this.A07.loadDataWithBaseURL(NH.A01(AdInternalSettings.getUrlPrefix()), c0889aaA00.A04(), A08(31, 9, 97), A08(40, 5, 52), null);
        this.A0D = true;
        A09();
    }

    static {
        A0A();
        A0I = C0899ak.class.getSimpleName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ak != com.facebook.ads.internal.adapters.FacebookBannerAdapter<NativeViewabilityLogger> */
    public void A09() {
        F6 f6;
        if (this.A00 != null && this.A08 != null && (f6 = this.A02) != null && f6.A0k()) {
            this.A00.AAj(this, this.A08);
        }
        InterfaceC00200w interfaceC00200w = this.A00;
        if (interfaceC00200w != null && this.A0D) {
            boolean z = this.A0E;
            if (A0H[2].length() == 29) {
                throw new RuntimeException();
            }
            A0H[2] = "DQYu3GBVfiN4Ml";
            if (z || !this.A0F) {
                interfaceC00200w.AAj(this, this.A07);
            }
        }
        this.A03.A0E().A3e(this.A00 != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ak != com.facebook.ads.internal.adapters.FacebookBannerAdapter<NativeViewabilityLogger> */
    public void A0B(int r12, C8G c8g) {
        this.A08 = new AnonymousClass95(this.A03, this.A04, new C0902an(this), this.A02, A08(0, 31, 110), 2, this.A05);
        this.A09 = new C0901am(this);
        C0609Qb c0609Qb = new C0609Qb(this.A08, c8g.A04(), c8g.A09(), true, new WeakReference(this.A09), this.A03);
        this.A0A = c0609Qb;
        c0609Qb.A0W(this.A02.A0C());
        this.A0A.A0X(this.A02.A0D());
        this.A08.setVisibility(0);
        this.A03.getResources();
        this.A08.setLayoutParams(new LinearLayout.LayoutParams(-1, r12));
        this.A08.AFn();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ak != com.facebook.ads.internal.adapters.FacebookBannerAdapter<NativeViewabilityLogger> */
    private void A0F(JJ jj, C8G c8g) {
        if (this.A02 == null || this.A04 == null) {
            return;
        }
        int r2 = (int) (jj.A02() * Resources.getSystem().getDisplayMetrics().density);
        int bannerHeight = (IP.A1j(this.A03) && C01365q.A0A(this.A02.A0U())) ? 1 : 0;
        if (bannerHeight == 0) {
            A0B(r2, c8g);
        } else {
            new C01365q(new C6Q(this.A03), this.A02.A0U(), this.A02.A0O(), this.A02.A0R(), true, new C0904ap(this, r2, c8g, this)).A0B();
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ak != com.facebook.ads.internal.adapters.FacebookBannerAdapter<NativeViewabilityLogger> */
    public final void A0I(C0313Dz c0313Dz, InterfaceC0417If interfaceC0417If, JJ jj, InterfaceC00200w interfaceC00200w, C00411s c00411s) {
        c0313Dz.A0E().A3d();
        this.A03 = c0313Dz;
        this.A04 = interfaceC0417If;
        this.A00 = interfaceC00200w;
        this.A0F = IP.A1N(c0313Dz.getApplicationContext());
        C8G c8gA01 = c00411s.A01();
        F6 f6A02 = F6.A02(c00411s.A03(), this.A03);
        this.A02 = f6A02;
        if (f6A02.A0k()) {
            A0F(jj, c8gA01);
        } else {
            A0E(c8gA01, c00411s);
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ak != com.facebook.ads.internal.adapters.FacebookBannerAdapter<NativeViewabilityLogger> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC00120o
    public final String A6N() {
        return this.A0C;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ak != com.facebook.ads.internal.adapters.FacebookBannerAdapter<NativeViewabilityLogger> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC00120o
    public final AdPlacementType A7W() {
        return AdPlacementType.BANNER;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ak != com.facebook.ads.internal.adapters.FacebookBannerAdapter<NativeViewabilityLogger> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC00120o
    public final boolean AFs() {
        return false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ak != com.facebook.ads.internal.adapters.FacebookBannerAdapter<NativeViewabilityLogger> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC00120o
    public final void onDestroy() {
        this.A03.A0E().A3b(this.A07 != null);
        TA ta = this.A07;
        if (ta != null) {
            ta.destroy();
            this.A07 = null;
            this.A06 = null;
        }
    }
}
