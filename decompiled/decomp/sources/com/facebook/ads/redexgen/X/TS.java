package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class TS implements InterfaceC0502Lu {
    public static byte[] A0D;
    public int A00;
    public C0583Pa A01;
    public AnonymousClass76 A02;
    public String A03;
    public final YA A04;
    public final InterfaceC0417If A05;
    public final InterfaceC0501Lt A06;
    public final MH A07;
    public final RX A08;
    public final AbstractC0559Ob A09;
    public final AbstractC0545Nn A0A;
    public final MU A0B;
    public final MI A0C;

    static {
        A03();
    }

    public static String A02(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0D, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 38);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A0D = new byte[]{-49, -29, -30, -35, -34, -38, -49, -25, -17, -8, -11, -15, -6, 0, -32, -5, -9, -15, -6, -68, -70, -84, -107, -88, -69, -80, -67, -84, -118, -69, -88, -119, -68, -69, -69, -74, -75, -73, -86, -91, -90, -80, -118, -81, -75, -90, -77, -76, -75, -86, -75, -94, -83, -122, -73, -90, -81, -75, -99, -112, -117, -116, -106, 115, -106, -114, -114, -116, -103, -2, -15, -20, -19, -9, -43, -40, -52, 24, 11, 6, 7, 17, -11, 7, 7, 13, -10, 11, 15, 7, -66, -79, -84, -83, -73, -99, -102, -108};
    }

    public TS(YA ya, MH mh, InterfaceC0417If interfaceC0417If, InterfaceC0501Lt interfaceC0501Lt) {
        AD ad = new AD(this);
        this.A0C = ad;
        A6 a6 = new A6(this);
        this.A0B = a6;
        AbstractC0559Ob abstractC0559Ob = new AbstractC0559Ob() { // from class: com.facebook.ads.redexgen.X.9r
            public static byte[] A01;
            public static String[] A02 = {"OtZHHid0c6Ryk9CDDBq47ngXcNldIUWH", "JwrlVwQ54E2WwwQvkywQUOYHwL6g1bho", "WFiM5IPZvaQ4xMZm5xgvQ3FNROoMY2Kr", "al6ZIECO6LO12zMiuvYELaWNpYKDhozx", "wYAPbQwhGVteNN6MGdL8gA6824n9AnKf", "jTihIhEYsz4XSFMEjn7OlZEBUOzI3KNS", "mXaQIkSzTCVxPQuz9HLogqhmhIjgMyMR", "pEgzTi4rZbqmTwficQat67UuNHBZNbaD"};

            public static String A00(int r2, int r3, int r4) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, r2, r2 + r3);
                for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
                    bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 86);
                }
                return new String(bArrCopyOfRange);
            }

            public static void A01() {
                byte[] bArr = {17, 4, -1, 0, 10, -28, 9, 15, 0, 13, 14, 15, 4, 15, -4, 7, -32, 17, 0, 9, 15};
                String[] strArr = A02;
                if (strArr[6].charAt(4) != strArr[3].charAt(4)) {
                    throw new RuntimeException();
                }
                A02[2] = "e0kN46odqljBIthjpUkTXG9hdDsWHsKW";
                A01 = bArr;
            }

            static {
                A01();
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.AbstractC01858a
            /* JADX INFO: renamed from: A02, reason: merged with bridge method [inline-methods] */
            public final void A03(AnonymousClass75 anonymousClass75) {
                this.A00.A06.A40(A00(0, 21, 69), anonymousClass75);
            }
        };
        this.A09 = abstractC0559Ob;
        AbstractC0545Nn abstractC0545Nn = new AbstractC0545Nn() { // from class: com.facebook.ads.redexgen.X.9l
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.AbstractC01858a
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(OK ok) {
                this.A00.A07.ABN();
            }
        };
        this.A0A = abstractC0545Nn;
        this.A04 = ya;
        this.A05 = interfaceC0417If;
        this.A07 = mh;
        RX rx = new RX(ya);
        this.A08 = rx;
        rx.A0c(new C01566r(ya));
        rx.getEventBus().A03(ad, a6, abstractC0559Ob, abstractC0545Nn);
        this.A06 = interfaceC0501Lt;
        rx.setIsFullScreen(true);
        rx.setVolume(1.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(15);
        interfaceC0501Lt.A3Q(rx, layoutParams);
        C0505Lx closeButton = new C0505Lx(ya);
        closeButton.setOnClickListener(new MF(this));
        RelativeLayout.LayoutParams params = closeButton.getDefaultLayoutParams();
        interfaceC0501Lt.A3Q(closeButton, params);
    }

    public final void A04(int r2) {
        this.A08.setVideoProgressReportIntervalMs(r2);
    }

    public final void A05(View view) {
        this.A08.setControlsAnchorView(view);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0502Lu
    public final void A9C(Intent intent, Bundle bundle, C5J c5j) {
        String ctaText = A02(8, 11, 102);
        if (bundle == null) {
            this.A03 = intent.getStringExtra(ctaText);
        } else {
            this.A03 = bundle.getString(ctaText);
        }
        String stringExtra = intent.getStringExtra(A02(19, 18, 33));
        if (stringExtra != null && !stringExtra.isEmpty()) {
            PA pa = new PA(this.A04, stringExtra);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            int r0 = (int) (16.0f * C0477Ku.A02);
            layoutParams.setMargins(r0, r0, r0, r0);
            layoutParams.addRule(10);
            layoutParams.addRule(9);
            pa.setOnClickListener(new MG(this));
            this.A06.A3Q(pa, layoutParams);
        }
        this.A00 = intent.getIntExtra(A02(77, 13, 124), 0);
        this.A02 = new AnonymousClass76(this.A04, this.A05, this.A08, this.A03, intent.getBundleExtra(A02(58, 11, 1)));
        if (IP.A1Y(this.A04)) {
            this.A01 = new C0583Pa(this.A04, this.A05, this.A08, this.A03, null);
        } else {
            this.A01 = null;
        }
        this.A08.setVideoMPD(intent.getStringExtra(A02(69, 8, 98)));
        this.A08.setVideoURI(intent.getStringExtra(A02(90, 8, 34)));
        int r2 = this.A00;
        if (r2 > 0) {
            this.A08.A0Y(r2);
        }
        if (intent.getBooleanExtra(A02(0, 8, 72), false)) {
            this.A08.A0b(EnumC0591Pj.A04, 17);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0502Lu
    public final void ACJ(boolean z) {
        this.A06.A40(A02(37, 21, 27), new NQ());
        this.A08.A0W();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0502Lu
    public final void ACj(boolean z) {
        this.A06.A40(A02(37, 21, 27), new N3());
        if (!this.A08.A0j()) {
            this.A08.A0b(EnumC0591Pj.A04, 18);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0502Lu
    public final void AEt(Bundle bundle) {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0502Lu
    public final String getCurrentClientToken() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0502Lu
    public final boolean onActivityResult(int r2, int r3, Intent intent) {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0502Lu
    public final void onDestroy() {
        this.A06.A40(A02(37, 21, 27), new M8(this.A00, this.A08.getCurrentPositionInMillis()));
        this.A02.A0d(this.A08.getCurrentPositionInMillis());
        C0583Pa c0583Pa = this.A01;
        if (c0583Pa != null) {
            c0583Pa.A09();
        }
        this.A08.A0Z(1);
        this.A08.A0V();
    }
}
