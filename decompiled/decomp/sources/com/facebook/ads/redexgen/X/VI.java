package com.facebook.ads.redexgen.X;

import android.net.Uri;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class Vi implements FK {
    public InterfaceC0261Bd A02;
    public Object A03;
    public String A04;
    public boolean A05;
    public final InterfaceC0365Gb A06;
    public int A01 = -1;
    public int A00 = 1048576;

    public Vi(InterfaceC0365Gb interfaceC0365Gb) {
        this.A06 = interfaceC0365Gb;
    }

    public final Vi A00(String str) {
        HI.A04(!this.A05);
        this.A04 = str;
        return this;
    }

    public final BS A01(Uri uri) {
        this.A05 = true;
        if (this.A02 == null) {
            this.A02 = new X3();
        }
        return new BS(uri, this.A06, this.A02, this.A01, this.A04, this.A00, this.A03);
    }
}
