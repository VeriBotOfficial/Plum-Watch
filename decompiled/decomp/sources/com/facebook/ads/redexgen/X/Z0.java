package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class Z0 extends C00682v {
    public static String[] A01 = {"Aypyv0FACfsPQTq8B8UFxLSJIGYFzsCC", "O7nTze5knL3NcSr2rovnk7vqxWhLtUKF", "w8KDuB7m9FBYOy6hiJzio9ilRX5MSLSp", "Kqe5H6YPSeJrA9PRZ2BXFN4qonyjjTB9", "VPpNE9vsyh3HxU94PoFE47DnBqUfoC5Y", "VSW3ZMLcugYKNhiURlJ0g5uJ7Smp29SS", "AB", "JpT6Sbfy0irMNtnKFHDBnJ8tZotKHb"};
    public final C0829Yz A00;

    public Z0(C0829Yz c0829Yz) {
        this.A00 = c0829Yz;
    }

    @Override // com.facebook.ads.redexgen.X.C00682v
    public final void A08(View view, C00793g c00793g) {
        super.A08(view, c00793g);
        if (!this.A00.A0B() && this.A00.A01.getLayoutManager() != null) {
            this.A00.A01.getLayoutManager().A1C(view, c00793g);
        }
    }

    @Override // com.facebook.ads.redexgen.X.C00682v
    public final boolean A09(View view, int r6, Bundle bundle) {
        if (super.A09(view, r6, bundle)) {
            if (A01[2].charAt(3) == 'j') {
                throw new RuntimeException();
            }
            A01[6] = "SRS22nAnXgHfwC2qheyHP9Kgc2YZ";
            return true;
        }
        if (!this.A00.A0B() && this.A00.A01.getLayoutManager() != null) {
            return this.A00.A01.getLayoutManager().A1b(view, r6, bundle);
        }
        return false;
    }
}
