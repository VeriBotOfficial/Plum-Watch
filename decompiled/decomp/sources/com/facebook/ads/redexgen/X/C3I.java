package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.os.Bundle;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3i, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3i {
    public static final InterfaceC00803h A01;
    public final Object A00;

    static {
        if (Build.VERSION.SDK_INT >= 19) {
            A01 = new EH();
        } else if (Build.VERSION.SDK_INT >= 16) {
            A01 = new EI();
        } else {
            A01 = new ZG();
        }
    }

    public C3i() {
        this.A00 = A01.AAC(this);
    }

    public C3i(Object obj) {
        this.A00 = obj;
    }

    public final C00793g A00(int r2) {
        return null;
    }

    public final C00793g A01(int r2) {
        return null;
    }

    public final Object A02() {
        return this.A00;
    }

    public final List<C00793g> A03(String str, int r3) {
        return null;
    }

    public final boolean A04(int r2, int r3, Bundle bundle) {
        return false;
    }
}
