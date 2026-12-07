package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4z, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C01204z {
    public C01174w A00 = new C01174w();
    public final InterfaceC01184x A01;

    public C01204z(InterfaceC01184x interfaceC01184x) {
        this.A01 = interfaceC01184x;
    }

    public final View A00(int r9, int r10, int r11, int r12) {
        int r3 = this.A01.A7T();
        int next = this.A01.A7S();
        int childEnd = r10 > r9 ? 1 : -1;
        View view = null;
        while (r9 != r10) {
            View viewA6H = this.A01.A6H(r9);
            int r5 = this.A01.A6K(viewA6H);
            int i = this.A01.A6J(viewA6H);
            this.A00.A03(r3, next, r5, i);
            if (r11 != 0) {
                this.A00.A01();
                this.A00.A02(r11);
                if (this.A00.A04()) {
                    return viewA6H;
                }
            }
            if (r12 != 0) {
                this.A00.A01();
                this.A00.A02(r12);
                if (this.A00.A04()) {
                    view = viewA6H;
                }
            }
            r9 += childEnd;
        }
        return view;
    }
}
