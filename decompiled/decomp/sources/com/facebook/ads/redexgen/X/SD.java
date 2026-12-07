package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.view.FullScreenAdToolbar;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class SD extends FrameLayout implements InterfaceC0502Lu {
    public static byte[] A0L;
    public static String[] A0M = {"n8b1XAz0kHAkpiWEmzC3t1pF5U", "eWK394xXCAUBfgpESuKIG56NqbrNFWJq", "5CdOn8t3diym6HDjOq5Y6uNvOx4lt5g3", "HN0pIlpAYl374dQUYji0gU", "nPJn2NzIeBIJ0ob92wkGV5", "7vv965TmOe", "OL6PAd", "N5PSCRASy1"};
    public static final RelativeLayout.LayoutParams A0N;
    public int A00;
    public int A01;
    public int A02;
    public NZ A03;
    public AbstractC0579Ow A04;
    public PU A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public final C0879aQ A0A;
    public final C5H A0B;
    public final C6Q A0C;
    public final YA A0D;
    public final InterfaceC0417If A0E;
    public final C0424In A0F;
    public final LI A0G;
    public final InterfaceC0501Lt A0H;
    public final FullScreenAdToolbar A0I;
    public final MM A0J;
    public final ArrayList<C0582Oz> A0K;

    /* JADX WARN: Code duplicated, block: B:11:0x0040  */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private AbstractC0579Ow A07(boolean z, int r24) {
        boolean z2;
        SF sf = new SF(this, r24);
        AbstractC0881aS abstractC0881aSA0t = this.A0A.A0t(this.A00);
        if (this.A0A.A10()) {
            int r6 = this.A00;
            String[] strArr = A0M;
            if (strArr[3].length() != strArr[4].length()) {
                throw new RuntimeException();
            }
            A0M[2] = "bDB0WKM3tjeRkIfEXbhmbXqmjWoJ3lp1";
            if (r6 > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        boolean z3 = this.A0A.A0z() && this.A00 > 0;
        if (!A0V(abstractC0881aSA0t)) {
            this.A0D.A0E().AFV(EnumC00030d.A06);
            this.A0D.A0E().AFB(this.A00);
            this.A0D.A0E().A4A();
            return new SM(this.A0D, this.A0E, abstractC0881aSA0t, this.A0C, this.A0J, this.A00, this.A0H, this.A0F, this.A0A.A0G(), r24, this.A0A.A0p(), z, this.A0A.A0r(), this.A0A.A11(), z2, z3, sf);
        }
        int r21 = A00(this.A00);
        if (r21 == 0) {
            this.A09 = true;
        }
        this.A0D.A0E().AFV(EnumC00030d.A05);
        this.A0D.A0E().AFB(this.A00);
        this.A0D.A0E().A4A();
        return new SQ(this.A0D, this.A0J, this.A00, this.A0E, abstractC0881aSA0t, this.A0H, this.A0I, z2, z3, sf, r21);
    }

    public static String A08(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0L, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 39);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0C() {
        A0L = new byte[]{113, -64, -73, 113, -62, -27, -95};
        String[] strArr = A0M;
        if (strArr[3].length() != strArr[4].length()) {
            throw new RuntimeException();
        }
        A0M[2] = "BvaU1dA3vF4hXYIjQV5InfWnSlZ4OmYy";
    }

    static {
        A0C();
        A0N = new RelativeLayout.LayoutParams(-1, -1);
    }

    public SD(YA ya, MM mm, InterfaceC0417If interfaceC0417If, C0879aQ c0879aQ, C6Q c6q, InterfaceC0501Lt interfaceC0501Lt) {
        super(ya);
        this.A0K = new ArrayList<>();
        this.A09 = false;
        this.A07 = false;
        this.A08 = false;
        this.A06 = true;
        this.A02 = 1;
        this.A00 = 0;
        this.A01 = 0;
        this.A0B = new SG(this);
        this.A0D = ya;
        this.A0J = mm;
        this.A0E = interfaceC0417If;
        this.A0A = c0879aQ;
        this.A0C = c6q;
        this.A0H = interfaceC0501Lt;
        this.A0F = new C0424In(c0879aQ.A0t(0).A11(), interfaceC0417If);
        LI r1 = new LI(this);
        this.A0G = r1;
        r1.A05(LH.A03);
        this.A05 = new PU(ya, mm, c0879aQ.A0S(), interfaceC0501Lt);
        FullScreenAdToolbar fullScreenAdToolbarA04 = A04();
        this.A0I = fullScreenAdToolbarA04;
        addView(fullScreenAdToolbarA04, new FrameLayout.LayoutParams(-1, fullScreenAdToolbarA04.getToolbarHeight()));
    }

    private int A00(int r2) {
        if (this.A0A.A11() && r2 < this.A0A.A0w().size() && r2 >= 0) {
            return this.A0A.A0w().get(r2).intValue();
        }
        return this.A0A.A0G();
    }

    public static /* synthetic */ int A01(SD sd, int r2) {
        int r0 = sd.A01 + r2;
        sd.A01 = r0;
        return r0;
    }

    private FullScreenAdToolbar A04() {
        FullScreenAdToolbar fullScreenAdToolbar = new FullScreenAdToolbar(this.A0D, this.A0H, this.A0F, 2);
        fullScreenAdToolbar.setFullscreen(true);
        fullScreenAdToolbar.setToolbarListener(new SE(this));
        return fullScreenAdToolbar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A09() {
        boolean acted = A0R();
        if (acted) {
            this.A0D.A0E().A4D();
        }
    }

    private void A0A() {
        int r0 = this.A00;
        if (r0 > 0 && !TextUtils.isEmpty(this.A0A.A0t(r0 - 1).A11())) {
            InterfaceC0417If interfaceC0417If = this.A0E;
            String strA11 = this.A0A.A0t(this.A00 - 1).A11();
            NL nl = new NL();
            AbstractC0579Ow abstractC0579Ow = this.A04;
            NL nlA03 = nl.A03(abstractC0579Ow != null ? abstractC0579Ow.getAdViewabilityChecker() : null);
            AbstractC0579Ow abstractC0579Ow2 = this.A04;
            interfaceC0417If.A9J(strA11, nlA03.A02(abstractC0579Ow2 != null ? abstractC0579Ow2.getTouchDataRecorder() : null).A05());
        }
    }

    private void A0B() {
        this.A0D.A0E().A4B();
        this.A07 = true;
        this.A03 = new NZ(this.A0D, this.A0A, this.A0E, this.A0H, this.A0I.getToolbarHeight(), this.A02);
        C0582Oz c0582Oz = null;
        Iterator<C0582Oz> it = this.A0K.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            if (A0M[1].charAt(22) == '6') {
                String[] strArr = A0M;
                strArr[7] = "ZPnrdglx3i";
                strArr[5] = "Z92DtyKnO3";
                if (!zHasNext) {
                    break;
                }
                C0582Oz s = it.next();
                if (s.A00 == C0582Oz.A06) {
                    c0582Oz = s;
                    break;
                }
            } else {
                throw new RuntimeException();
            }
        }
        if (c0582Oz != null) {
            A0H(this.A03, c0582Oz);
        } else if (!this.A0K.isEmpty()) {
            A0H(this.A03, this.A0K.get(0));
        }
        A0P(true);
        this.A0I.setOnlyPageDetails(null);
        AbstractC0579Ow abstractC0579Ow = this.A04;
        if (abstractC0579Ow != null) {
            LV.A0J(abstractC0579Ow);
            this.A04.A0K();
            this.A04 = null;
        }
        LV.A0J(this.A03);
        LV.A0G(1102, this.A03);
        addView(this.A03, 0, new FrameLayout.LayoutParams(-1, -1));
    }

    private final void A0D() {
        if (Build.VERSION.SDK_INT < 19) {
            return;
        }
        this.A0G.A05(LH.A04);
    }

    private synchronized void A0E() {
        this.A0H.A3z(this.A0J.A5o());
        this.A05.A05();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0F(float f) {
        float seenCurrentPosMS;
        float fA00 = A00(this.A00 - 1);
        float seenCurrentPosMS2 = (this.A0A.A11() ? 0 : this.A01) + f;
        if (fA00 > 0.0f) {
            seenCurrentPosMS = seenCurrentPosMS2 / fA00;
        } else {
            seenCurrentPosMS = 1.0f;
        }
        if (this.A06 && this.A0A.A11()) {
            this.A06 = false;
            this.A0I.setProgressImmediate(0.0f);
        }
        float unskippableSeconds = 100.0f * seenCurrentPosMS;
        this.A0I.setProgress(unskippableSeconds);
        if (seenCurrentPosMS >= 1.0f && !this.A09) {
            this.A09 = true;
            this.A0I.setToolbarActionMode(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0G(int r3) {
        this.A0D.A0E().A48(r3);
        this.A09 = true;
        A0E();
        A0A();
        this.A0H.A3z(this.A0J.A6n());
    }

    private void A0H(ViewGroup viewGroup, C0582Oz c0582Oz) {
        if (c0582Oz.A00 == C0582Oz.A06 && c0582Oz.A03 != null) {
            C0547Np.A00(this.A0D, viewGroup, c0582Oz.A03);
        } else {
            LV.A0M(viewGroup, c0582Oz.A01);
        }
        this.A0I.setFullscreen(c0582Oz.A05);
        this.A0I.A06(c0582Oz.A02, c0582Oz.A04);
    }

    private void A0I(AbstractC0881aS abstractC0881aS) {
        if (A0V(abstractC0881aS)) {
            int r3 = this.A02;
            if (A0M[2].charAt(7) != '3') {
                throw new RuntimeException();
            }
            A0M[2] = "vyv5r133RkdgG8M1gH7WIgZDBjsgq9Je";
            if (r3 == 2) {
                this.A0I.setOnlyPageDetails(abstractC0881aS.A0z());
                return;
            }
        }
        this.A0I.setOnlyPageDetails(null);
    }

    private final void A0J(C5J c5j) {
        c5j.A0N(this.A0B);
        int r1 = c5j.A0J().getResources().getConfiguration().orientation;
        this.A02 = r1;
        A0Q(this.A0A.A0y(), r1);
        A0D();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0P(boolean z) {
        boolean z2 = (!A0T() || A0S() || A0U()) ? false : true;
        boolean zA0S = A0S();
        if (A0M[1].charAt(22) != '6') {
            throw new RuntimeException();
        }
        String[] strArr = A0M;
        strArr[7] = "fhNsXNJVUA";
        strArr[5] = "wXa0tVX5fv";
        if (!zA0S && !z2) {
            this.A09 = true;
            if (z) {
                this.A0I.setToolbarActionMessage(A08(0, 0, 66));
            }
            this.A0I.setToolbarActionMode(0);
            return;
        }
        this.A0I.setToolbarActionMode(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0Q(boolean z, int r7) {
        AbstractC0579Ow abstractC0579Ow = this.A04;
        if (abstractC0579Ow != null) {
            abstractC0579Ow.A0K();
            AbstractC0579Ow abstractC0579Ow2 = this.A04;
            if (A0M[1].charAt(22) != '6') {
                throw new RuntimeException();
            }
            A0M[2] = "W3TlfOl3oEXDpQnuuCTH10eCcUmU4b3A";
            abstractC0579Ow2.removeAllViews();
            LV.A0J(this.A04);
        }
        if (!A0S()) {
            this.A09 = true;
            if (A0T()) {
                A0B();
                return;
            } else {
                A0G(1);
                return;
            }
        }
        if (this.A0A.A11()) {
            this.A09 = false;
            this.A0I.setProgressImmediate(0.0f);
        }
        boolean isLoaded = this.A0D.A00().A8m(this.A0A.A0t(this.A00).A11(), this.A0A.A0u());
        if (!isLoaded) {
            this.A0D.A0E().A49();
            A0G(2);
            return;
        }
        AbstractC0579Ow abstractC0579OwA07 = A07(z, r7);
        this.A04 = abstractC0579OwA07;
        setupToolbarForAd(abstractC0579OwA07);
        addView(this.A04, 0, A0N);
        this.A00++;
        this.A04.A0M();
    }

    private boolean A0R() {
        AbstractC0579Ow abstractC0579Ow;
        if (!this.A09) {
            AbstractC0579Ow abstractC0579Ow2 = this.A04;
            if (abstractC0579Ow2 == null || !abstractC0579Ow2.A0Q() || this.A0A.A0p() != 1) {
                return false;
            }
            A0Q(false, this.A02);
            return true;
        }
        if (A0S() && (abstractC0579Ow = this.A04) != null && (abstractC0579Ow.A0Q() || this.A0A.A0p() == 2)) {
            if (!this.A0A.A11()) {
                this.A08 = true;
            }
            A0Q(false, this.A02);
            return true;
        }
        AbstractC0579Ow abstractC0579Ow3 = this.A04;
        if (abstractC0579Ow3 != null && abstractC0579Ow3.A0P()) {
            this.A0I.setToolbarActionMode(0);
            this.A0D.A0E().A4C();
            this.A04.A0L();
            return true;
        }
        if (A0T() && !A0U()) {
            A0B();
            return true;
        }
        if ((this.A04 instanceof SQ) && A0S()) {
            A0Q(false, this.A02);
            return true;
        }
        this.A0F.A04(EnumC0423Im.A07, null);
        A0G(4);
        return true;
    }

    private boolean A0S() {
        return this.A00 < this.A0A.A0q();
    }

    private boolean A0T() {
        return this.A0A.A0p() == 2;
    }

    private final boolean A0U() {
        return this.A07;
    }

    public static boolean A0V(AbstractC0881aS abstractC0881aS) {
        return TextUtils.isEmpty(abstractC0881aS.A0v().A0D().A08());
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0502Lu
    public final void A9C(Intent intent, Bundle bundle, C5J c5j) {
        this.A0H.A3Q(this, A0N);
        A0J(c5j);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0502Lu
    public final void ACJ(boolean z) {
        AbstractC0579Ow abstractC0579Ow = this.A04;
        if (abstractC0579Ow != null) {
            abstractC0579Ow.A0N(z);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0502Lu
    public final void ACj(boolean z) {
        AbstractC0579Ow abstractC0579Ow = this.A04;
        if (abstractC0579Ow != null) {
            abstractC0579Ow.A0O(z);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0502Lu
    public final void AEt(Bundle bundle) {
    }

    public AbstractC0579Ow getContentView() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0502Lu
    public String getCurrentClientToken() {
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0502Lu
    public final boolean onActivityResult(int r2, int r3, Intent intent) {
        return false;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.A02 = configuration.orientation;
        AbstractC0579Ow abstractC0579Ow = this.A04;
        if (abstractC0579Ow != null) {
            abstractC0579Ow.onConfigurationChanged(configuration);
        }
        AbstractC0579Ow abstractC0579Ow2 = this.A04;
        if (abstractC0579Ow2 instanceof SQ) {
            A0H(abstractC0579Ow2, abstractC0579Ow2.getFullScreenAdStyle());
            A0I(this.A04.getAdDataBundle());
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0502Lu
    public final void onDestroy() {
        AbstractC0579Ow abstractC0579Ow = this.A04;
        if (abstractC0579Ow != null) {
            abstractC0579Ow.A0K();
            this.A04 = null;
        }
        this.A0D.A00().A4E(this.A0A.A0u());
        this.A0G.A03();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void setListener(InterfaceC0501Lt interfaceC0501Lt) {
    }

    public void setServerSideRewardHandler(PU pu) {
        this.A05 = pu;
    }

    private void setupToolbarForAd(AbstractC0579Ow abstractC0579Ow) {
        if (this.A0I == null) {
            return;
        }
        this.A06 = true;
        AbstractC0881aS abstractC0881aSA0t = this.A0A.A0t(this.A00);
        this.A0I.A09(this.A0D, abstractC0881aSA0t.A0p());
        this.A0I.A08(abstractC0881aSA0t.A0z(), abstractC0881aSA0t.A11(), A00(this.A00));
        C0582Oz fullScreenAdStyle = abstractC0579Ow.getFullScreenAdStyle();
        A0H(abstractC0579Ow, fullScreenAdStyle);
        this.A0K.add(fullScreenAdStyle);
        this.A0I.setToolbarActionMessage(A08(4, 3, 90) + (this.A00 + 1) + A08(0, 4, 42) + this.A0A.A0q());
        if (this.A08) {
            this.A0I.setToolbarActionMode(1);
        }
        A0I(abstractC0881aSA0t);
    }
}
