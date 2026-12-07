package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.ads.NativeAdLayout;
import com.facebook.ads.internal.api.AdComponentViewApi;
import com.facebook.ads.internal.api.NativeAdLayoutApi;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0808Yd extends C5O implements NativeAdLayoutApi {
    public View A02;
    public NativeAdLayout A03;
    public int A01 = 0;
    public int A00 = 0;

    public final void A02() {
        LV.A0T(this.A03);
        this.A03.removeView(this.A02);
        this.A02 = null;
    }

    public final void A03(MR mr) {
        this.A02 = mr;
        mr.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        LV.A0T(this.A03);
        this.A03.addView(this.A02);
    }

    public final AdComponentViewApi getAdComponentViewApi() {
        return this;
    }

    public final void initialize(NativeAdLayout nativeAdLayout) {
        this.A03 = nativeAdLayout;
    }

    @Override // com.facebook.ads.redexgen.X.C5O
    public final void onMeasure(int r3, int r4) {
        super.onMeasure(r3, r4);
        if (this.A00 > 0) {
            int measuredWidth = this.A03.getMeasuredWidth();
            int r1 = this.A00;
            if (measuredWidth > r1) {
                setMeasuredDimension(r1, this.A03.getMeasuredHeight());
                return;
            }
        }
        int measuredWidth2 = this.A03.getMeasuredWidth();
        int r2 = this.A01;
        if (measuredWidth2 >= r2) {
            return;
        }
        setMeasuredDimension(r2, this.A03.getMeasuredHeight());
    }

    public final void setMaxWidth(int r1) {
        this.A00 = r1;
    }

    public final void setMinWidth(int r1) {
        this.A01 = r1;
    }
}
