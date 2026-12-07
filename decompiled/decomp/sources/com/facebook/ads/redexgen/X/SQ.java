package com.facebook.ads.redexgen.X;

import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.view.FullScreenAdToolbar;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class SQ extends AbstractC0579Ow {
    public static String[] A07 = {"itiy11Wl5lP7QtpB3", "v6A5WW2CB", "SYp5FzxPKMl", "MKN0lN1Uug", "IQIXhYysWoH9a5YMZx5hFMUL6lEdxT5q", "FECz3BMfLn4pJfwLFVrIm2wrzlNMsWJ3", "RmVgcuWcoU56A5AXkQhrmgSRFj76ryom", "F5uv5dts8QHAu8Ovw"};
    public static final RelativeLayout.LayoutParams A08 = new RelativeLayout.LayoutParams(-1, -1);
    public C0472Kn A00;
    public AbstractC0553Nv A01;
    public final int A02;
    public final ImageView A03;
    public final AbstractC0500Ls A04;
    public final P0 A05;
    public final AtomicBoolean A06;

    public SQ(YA ya, MM mm, int r15, InterfaceC0417If interfaceC0417If, AbstractC0881aS abstractC0881aS, InterfaceC0501Lt interfaceC0501Lt, FullScreenAdToolbar fullScreenAdToolbar, boolean z, boolean z2, P0 p0, int r23) {
        super(ya, mm, interfaceC0417If, abstractC0881aS, r15, z, z2, interfaceC0501Lt);
        this.A06 = new AtomicBoolean(false);
        this.A02 = r23;
        this.A05 = p0;
        ImageView imageView = new ImageView(getContext());
        this.A03 = imageView;
        this.A04 = fullScreenAdToolbar;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAdjustViewBounds(true);
        new T8(imageView, ya).A05(abstractC0881aS.A0v().A0D().A00(), abstractC0881aS.A0v().A0D().A01()).A06(new SS(this)).A07(abstractC0881aS.A0v().A0D().A07());
        A08(ya.getResources().getConfiguration().orientation);
    }

    private AbstractC0553Nv A04(int r13) {
        if (this.A03.getParent() != null) {
            ImageView imageView = this.A03;
            if (A07[4].charAt(16) != 'Z') {
                throw new RuntimeException();
            }
            String[] strArr = A07;
            strArr[3] = "PnJcnL34IR";
            strArr[1] = "4gIzhBkuZ";
            LV.A0J(imageView);
        }
        if (A07[4].charAt(16) != 'Z') {
            throw new RuntimeException();
        }
        A07[4] = "hUws06ULbo6w3OlBZNW9WYMgHjAED42u";
        return C0554Nw.A00(new C0556Ny(super.A06, this.A07, this.A09, super.A05, this.A03, this.A0B, this.A08).A0E(this.A04.getToolbarHeight()).A0H(this.A04).A0D(r13).A0J(r13 != 2).A0K(), null, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A07() {
        if (this.A06.get()) {
            A03();
        }
    }

    private void A08(int r4) {
        LV.A0J(this.A01);
        AbstractC0553Nv abstractC0553NvA04 = A04(r4);
        this.A01 = abstractC0553NvA04;
        addView(abstractC0553NvA04, 0, A08);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0579Ow
    public final void A0K() {
        if (IP.A1X(super.A06)) {
            super.A06.A0A().AFz(this.A03);
        }
        AbstractC0553Nv abstractC0553Nv = this.A01;
        if (abstractC0553Nv != null) {
            abstractC0553Nv.A0u();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0579Ow
    public final void A0L() {
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0579Ow
    public final void A0M() {
        int r2 = this.A02;
        if (r2 > 0) {
            C0472Kn c0472Kn = new C0472Kn(r2, 100.0f, 100L, new Handler(Looper.getMainLooper()), new SR(this));
            this.A00 = c0472Kn;
            c0472Kn.A08();
            return;
        }
        this.A05.ACw(false);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0579Ow
    public final void A0N(boolean z) {
        C0472Kn c0472Kn = this.A00;
        if (c0472Kn != null && c0472Kn.A06()) {
            this.A00.A07();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0579Ow
    public final void A0O(boolean z) {
        C0472Kn c0472Kn = this.A00;
        if (c0472Kn != null && !c0472Kn.A05()) {
            this.A00.A08();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0579Ow
    public final boolean A0P() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0579Ow
    public final boolean A0Q() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0579Ow
    public C0582Oz getFullScreenAdStyle() {
        C1M colors = this.A01.getColors();
        return new C0582Oz(this.A01.A10(), C0582Oz.A07, colors, T3.A08(super.A05), colors.A07(this.A01.A10() || (this.A01 instanceof AbstractC0681Sy)), null);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0579Ow, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!super.A05.A0v().A0N()) {
            A08(configuration.orientation);
        }
    }
}
