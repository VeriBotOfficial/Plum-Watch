package com.facebook.ads.redexgen.X;

import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC0882aT extends C4Q<C0691Tj> {
    public static final int A05 = (int) (C0477Ku.A02 * 4.0f);
    public AnonymousClass18 A00;
    public final List<UJ> A01;
    public final int A02;
    public final YA A03;
    public final AbstractC0608Qa A04 = new C0884aV(this);

    public AbstractC0882aT(C00210x c00210x, List<UJ> list, YA ya) {
        this.A03 = ya;
        this.A02 = c00210x.getChildSpacing();
        this.A01 = list;
    }

    private ViewGroup.MarginLayoutParams A02(int r5) {
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -1);
        int r2 = this.A02;
        if (r5 == 0) {
            r2 *= 2;
        }
        marginLayoutParams.setMargins(r2, 0, r5 >= this.A01.size() + (-1) ? this.A02 * 2 : this.A02, 0);
        return marginLayoutParams;
    }

    @Override // com.facebook.ads.redexgen.X.C4Q
    public final int A0D() {
        return this.A01.size();
    }

    public final void A0F(ImageView imageView, int r6) {
        UJ uj = this.A01.get(r6);
        J4 adCoverImage = uj.getAdCoverImage();
        if (adCoverImage != null) {
            T8 t8A04 = new T8(imageView, this.A03).A04();
            t8A04.A06(new C0883aU(this, r6, uj));
            t8A04.A07(adCoverImage.getUrl());
        }
    }

    public final void A0G(AnonymousClass18 anonymousClass18) {
        this.A00 = anonymousClass18;
    }

    @Override // com.facebook.ads.redexgen.X.C4Q
    /* JADX INFO: renamed from: A0H, reason: merged with bridge method [inline-methods] */
    public void A0E(C0691Tj c0691Tj, int r4) {
        c0691Tj.A0l().setLayoutParams(A02(r4));
    }
}
