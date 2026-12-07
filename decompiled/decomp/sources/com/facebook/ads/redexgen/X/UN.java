package com.facebook.ads.redexgen.X;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.facebook.ads.internal.api.AdNativeComponentView;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class UN extends AbstractC0608Qa {
    public static String[] A04 = {"oSoBkaWeyKsp", "KBeBF", "kSDces9j50gwfjS4QfNYnWgLw2iPkymV", "EJmszBWYtRUz1Vdq", "qn5qycmxyPd80aqzWiKeSrAoNfum3VnE", "21Cce2q6wYIDkABj", "e4Lw2G3U", "jRNkDTlKn5mABl6KQSYrYYCrXHx6B19g"};
    public final /* synthetic */ View A00;
    public final /* synthetic */ C0896ah A01;
    public final /* synthetic */ UJ A02;
    public final /* synthetic */ boolean A03;

    public UN(UJ uj, View view, boolean z, C0896ah c0896ah) {
        this.A02 = uj;
        this.A00 = view;
        this.A03 = z;
        this.A01 = c0896ah;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0608Qa
    public final void A00() {
        this.A02.A0e.A06();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0608Qa
    public final void A02() {
        this.A02.A0e.A0A();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0608Qa
    public final void A03() {
        this.A02.A0e.A0B();
        if (IP.A1k(this.A02.A11())) {
            AdNativeComponentView adNativeComponentView = this.A00;
            if (adNativeComponentView instanceof AdNativeComponentView) {
                View adContentsView = adNativeComponentView.getAdContentsView();
                if ((adContentsView instanceof C0589Pg) && !((C0589Pg) adContentsView).A02()) {
                    this.A02.A0R.A0T();
                    this.A02.A0e.A08();
                    return;
                }
            }
        }
        if (this.A03) {
            ImageView imageView = (ImageView) this.A00;
            if (A04[6].length() != 8) {
                throw new RuntimeException();
            }
            A04[4] = "kV1RqodiW8kqR1rQOQ4NCiAB35VpASKe";
            Drawable drawable = this.A02.A01;
            if (drawable == null) {
                this.A02.A0R.A0T();
                this.A02.A0e.A07();
                return;
            }
            UJ.A0e(drawable, imageView);
        }
        this.A02.A0e.A0C(this.A02.A0c, this.A01.A0G());
        if (this.A02.A0R != null) {
            this.A02.A0R.A0V();
        }
        if (this.A02.A0V != null && this.A02.A0V.get() != null) {
            ((AbstractC0608Qa) this.A02.A0V.get()).A03();
        }
        if (this.A02.A0f.A07()) {
            this.A02.A0e.A04();
            return;
        }
        this.A02.A0b();
        if (this.A02.A09 != null && this.A02.A04 != null && this.A02.A06 != null) {
            this.A02.A09.A08(this.A02.A04);
            this.A02.A09.A07(this.A02.A06);
            this.A02.A09.A0B(this.A02.A0I);
            this.A02.A09.A0E(this.A02.A0W);
            this.A02.A09.A0I(this.A02.A0Z);
            this.A02.A09.A0H(this.A02.A0Y);
            this.A02.A09.A0F(this.A02.A0p());
            this.A02.A09.A09(this.A02.A08);
            this.A02.A09.A0G(this.A02.A0X);
            this.A02.A09.A0A(MS.A00(this.A02.A07));
            this.A02.A09.A0C(this.A02.A0S);
            this.A02.A09.A0J(this.A03);
            this.A02.A09.A02();
        }
    }
}
