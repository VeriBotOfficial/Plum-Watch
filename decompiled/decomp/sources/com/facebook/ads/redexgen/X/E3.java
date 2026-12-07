package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class E3 {
    public final GZ A00;
    public final InterfaceC0365Gb A01;
    public final InterfaceC0365Gb A02;
    public final H2 A03;
    public final C0397Hl A04;

    public E3(H2 h2, InterfaceC0365Gb interfaceC0365Gb) {
        this(h2, interfaceC0365Gb, null, null, null);
    }

    public E3(H2 h2, InterfaceC0365Gb interfaceC0365Gb, InterfaceC0365Gb interfaceC0365Gb2, GZ gz, C0397Hl c0397Hl) {
        HI.A01(interfaceC0365Gb);
        this.A03 = h2;
        this.A02 = interfaceC0365Gb;
        this.A01 = interfaceC0365Gb2;
        this.A00 = gz;
        this.A04 = c0397Hl;
    }

    public final H2 A00() {
        return this.A03;
    }

    public final V0 A01(boolean z) {
        InterfaceC0366Gc vd;
        V1 v1;
        InterfaceC0365Gb interfaceC0365Gb = this.A01;
        if (interfaceC0365Gb != null) {
            vd = interfaceC0365Gb.A4U();
        } else {
            vd = new VD();
        }
        if (z) {
            return new V0(this.A03, VE.A02, vd, null, 1, null);
        }
        GZ gz = this.A00;
        if (gz != null) {
            v1 = gz.createDataSink();
        } else {
            v1 = new V1(this.A03, 2097152L);
        }
        InterfaceC0366Gc interfaceC0366GcA4U = this.A02.A4U();
        C0397Hl c0397Hl = this.A04;
        if (c0397Hl != null) {
            interfaceC0366GcA4U = new V5(interfaceC0366GcA4U, c0397Hl, -1000);
        }
        InterfaceC0366Gc upstream = vd;
        return new V0(this.A03, interfaceC0366GcA4U, upstream, v1, 1, null);
    }

    public final C0397Hl A02() {
        C0397Hl c0397Hl = this.A04;
        return c0397Hl != null ? c0397Hl : new C0397Hl();
    }
}
