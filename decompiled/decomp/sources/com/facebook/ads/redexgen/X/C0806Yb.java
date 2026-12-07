package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0806Yb extends C3V {
    public static String[] A01 = {"OZnJYNnF6iNpWafuL0M1gR4fftLtNKLH", "jp3I09eVvza8VUO8I2V9bgD0uqoo2eoT", "o0dN6TNbDPM1OFHwgByg4fes3ij5f0X", "koNydS70AznyGH22QswPXmmCOWqgW7Lp", "FfQJA5dgq067zFURnAgi95yx0TDwU15M", "ldbJEvhnHaVxGyPD7qN3mcBmJCgMtAqs", "ixVhzklDdFphFwHpdcaKVfByjOKIZSaQ", "Bo7wQ6HJBqNsqngGB"};
    public int A00;

    public C0806Yb(Context context) {
        super(context);
        this.A00 = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A00(int r1) {
        this.A00 = r1;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0049 A[PHI: r0
  0x0049: PHI (r0v15 'height' int) = (r0v14 'height' int), (r0v16 'height' int) binds: [B:16:0x0058, B:12:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.facebook.ads.redexgen.X.C3V, android.view.View
    public final void onMeasure(int r7, int r8) {
        int height;
        int h = this.A00;
        int r4 = 0;
        while (true) {
            int childCount = getChildCount();
            String[] strArr = A01;
            String str = strArr[4];
            String str2 = strArr[0];
            int i = str.charAt(3);
            int height2 = str2.charAt(3);
            if (i != height2) {
                throw new RuntimeException();
            }
            A01[2] = "oQM5as2Hx349sp";
            if (r4 < childCount) {
                View childAt = getChildAt(r4);
                int height3 = View.MeasureSpec.makeMeasureSpec(0, 0);
                childAt.measure(r7, height3);
                int i2 = A01[3].charAt(2);
                if (i2 != 78) {
                    height = childAt.getMeasuredHeight();
                    if (height > h) {
                        h = height;
                    }
                } else {
                    A01[7] = "8uJesuWryF1bocGxs";
                    height = childAt.getMeasuredHeight();
                    if (height > h) {
                        h = height;
                    }
                }
                r4++;
            } else {
                int height4 = View.MeasureSpec.makeMeasureSpec(h, 1073741824);
                super.onMeasure(r7, height4);
                return;
            }
        }
    }
}
