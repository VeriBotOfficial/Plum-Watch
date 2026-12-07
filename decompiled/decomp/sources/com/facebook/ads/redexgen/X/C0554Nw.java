package com.facebook.ads.redexgen.X;

import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0554Nw {
    public static byte[] A00;
    public static String[] A01 = {"zHQaRI8Z04iZfuq60cOZ3MtOUQtnyLXk", "Py81lTfXTPvOohagzwztlFMwKgIeaa04", "ZBx", "ff4Sljy7OS0rEQC0yVPpTgSrr8dBXGgO", "WJ7E7dTZMlxiqC9ofw7stZL7dYzOgEyn", "lEp0yqe8iFuZgqtiF5MEL7dQIxoaDf7o", "1LQBU", "K3MGC9Pem9CSlPJADsZARPOkTW1wXgVW"};

    public static String A01(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 71);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{8, 97, 91, 8, 97, 70, 91, 92, 73, 70, 92, 8, 79, 73, 69, 77, 91, 8, 73, 68, 68, 71, 95, 77, 76, 18, 8, 64, 41, 19, 64, 41, 14, 19, 20, 1, 14, 20, 64, 7, 1, 13, 5, 19, 90, 64, 77, 10, 2, 2, 10, 1, 8, 77, 11, 12, 1, 1, 15, 12, 14, 6, 77, 24, 31, 1, 77, 12, 27, 12, 4, 1, 12, 15, 1, 8, 87, 77, 119, 62, 36, 4, 35, 56, 37, 50, 109, 119, 124, 108, 58, 37, 40, 41, 35, 108, 57, 62, 32, 108, 37, 63, 108, 34, 57, 32, 32, 118, 108, 94, 82, 80, 19, 91, 92, 94, 88, 95, 82, 82, 86, 19, 86, 92, 73, 92, 83, 92, 74, 77, 86, 75, 92, 120, 127, 100, 121, 110, 84, 126, 121, 103, 84, 124, 110, 105, 84, 109, 106, 103, 103, 105, 106, 104, 96, 69, 90, 87, 86, 92, 108, 70, 65, 95};
    }

    static {
        A02();
    }

    public static AbstractC0553Nv A00(final C0557Nz c0557Nz, Bundle bundle, boolean z) {
        AbstractC0553Nv c0677Su;
        C1D c1dA0v = c0557Nz.A04().A0v();
        double dA00 = C0551Nt.A00(c1dA0v);
        boolean isWatchAndBrowse = c0557Nz.A04().A0v().A0N();
        final boolean zA06 = C0551Nt.A06(c0557Nz.A00(), c0557Nz.A01(), dA00);
        AbstractC00060g abstractC00060gA00 = C00070h.A00(c0557Nz.A05(), c0557Nz.A06(), A01(0, 0, 67), C0462Kc.A00(c0557Nz.A04().A0v().A0F().A05()), new HashMap(), c0557Nz.A04().A0x());
        boolean z2 = !TextUtils.isEmpty(c1dA0v.A0D().A08());
        if (IP.A1X(c0557Nz.A05())) {
            c0557Nz.A05().A0A().AGA(c0557Nz.A02(), c0557Nz.A04().A11(), z2);
        }
        boolean zA03 = A03(c0557Nz, z2);
        if ((isWatchAndBrowse && (abstractC00060gA00 instanceof FG)) || zA03) {
            c0677Su = new C0668Sl(c0557Nz, zA03);
        } else if (z2) {
            c0677Su = new C9D(c0557Nz);
        } else if (!z2 && IP.A26(c0557Nz.A05())) {
            c0677Su = new AbstractC0681Sy(c0557Nz, zA06) { // from class: com.facebook.ads.redexgen.X.9F
                public static final int A02 = Resources.getSystem().getDisplayMetrics().widthPixels;
                public final View A00;
                public final boolean A01;

                {
                    super(c0557Nz, true);
                    this.A01 = zA06;
                    View viewA02 = c0557Nz.A02();
                    this.A00 = viewA02;
                    A13();
                    if (zA06) {
                        addView(c0557Nz.A02(), new RelativeLayout.LayoutParams(-1, -1));
                    } else {
                        FrameLayout frameLayout = new FrameLayout(c0557Nz.A05());
                        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                        layoutParams.addRule(2, getAdDetailsView().getId());
                        frameLayout.setLayoutParams(layoutParams);
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
                        layoutParams2.gravity = 17;
                        layoutParams2.setMargins(AbstractC0553Nv.A07, 0, AbstractC0553Nv.A07, 0);
                        frameLayout.addView(viewA02, layoutParams2);
                        addView(frameLayout);
                    }
                    if (viewA02 != null && IP.A17(getAdContextWrapper())) {
                        NO.A00(viewA02, IP.A18(getAdContextWrapper()), new O0(this));
                    }
                    getAdDetailsView().bringToFront();
                }

                @Override // com.facebook.ads.redexgen.X.AbstractC0553Nv
                public final boolean A02() {
                    return this.A01 && super.A02();
                }

                @Override // com.facebook.ads.redexgen.X.AbstractC0553Nv
                public final boolean A0D() {
                    return this.A01 && super.A02();
                }

                @Override // com.facebook.ads.redexgen.X.AbstractC0681Sy, com.facebook.ads.redexgen.X.AbstractC0553Nv
                public final void A0z(C1D c1d, String str, double d, Bundle bundle2) {
                    super.A0z(c1d, str, d, bundle2);
                    if (!this.A01 && d > 0.0d) {
                        int mediaHeight = (int) (((double) (A02 - (AbstractC0553Nv.A07 * 2))) / d);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, mediaHeight);
                        layoutParams.gravity = 17;
                        int r2 = AbstractC0553Nv.A07;
                        int mediaHeight2 = AbstractC0553Nv.A07;
                        layoutParams.setMargins(r2, 0, mediaHeight2, 0);
                        this.A00.setLayoutParams(layoutParams);
                    }
                }

                @Override // com.facebook.ads.redexgen.X.AbstractC0553Nv
                public final boolean A10() {
                    return this.A01;
                }
            };
        } else if (!zA06) {
            c0677Su = new C0677Su(c0557Nz, C0551Nt.A04(dA00));
        } else {
            int r8 = c0557Nz.A00();
            if (A01[2].length() != 3) {
                throw new RuntimeException();
            }
            A01[6] = "JelR9";
            c0677Su = new C0680Sx(c0557Nz, r8 == 2);
        }
        if (z) {
            c0677Su.A0z(c1dA0v, c0557Nz.A04().A11(), dA00, bundle);
        }
        return c0677Su;
    }

    public static boolean A03(C0557Nz c0557Nz, boolean z) {
        boolean z2 = false;
        if (!c0557Nz.A04().A0n() || !z) {
            return false;
        }
        Uri uriA00 = C0462Kc.A00(c0557Nz.A04().A0v().A0F().A05());
        String authority = uriA00.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            c0557Nz.A05().A0E().A9v();
            return false;
        }
        boolean isInstantGamesEnabled = authority.equals(A01(128, 5, 126));
        boolean isInstantGames = uriA00.getQueryParameter(A01(155, 9, 116)) == null;
        String queryParameter = uriA00.getQueryParameter(A01(133, 22, 76));
        boolean isGoogleFallBackUrlAvailable = !TextUtils.isEmpty(queryParameter) && queryParameter.contains(c0557Nz.A04().A0P());
        boolean zEquals = c0557Nz.A05().getPackageName().equals(A01(109, 19, 122));
        boolean zA0o = c0557Nz.A04().A0o();
        if (isInstantGamesEnabled && isInstantGames && isGoogleFallBackUrlAvailable && (!zEquals || zA0o)) {
            z2 = true;
        }
        if (!z2) {
            int r3 = Build.VERSION.SDK_INT;
            if (A01[2].length() != 3) {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[4] = "ixVJz4LKAvkUhWpfUwnrm68OXA5reQsq";
            strArr[1] = "n4hyezKFC81nHjNiPwRfUtRp762j8aVq";
            if (r3 >= 24) {
                c0557Nz.A05().A0E().A9u(A01(78, 11, 16) + isInstantGamesEnabled + A01(89, 20, 11) + isInstantGames + A01(46, 32, 42) + isGoogleFallBackUrlAvailable + A01(27, 19, 39) + zEquals + A01(0, 27, 111) + zA0o);
            }
        }
        return z2;
    }
}
