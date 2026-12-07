package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Uz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0732Uz implements InterfaceC0365Gb {
    public final int A00;
    public final GZ A01;
    public final InterfaceC0365Gb A02;
    public final InterfaceC0365Gb A03;
    public final H2 A04;
    public final H4 A05;

    public C0732Uz(H2 h2, InterfaceC0365Gb interfaceC0365Gb, InterfaceC0365Gb interfaceC0365Gb2, GZ gz, int r5, H4 h4) {
        this.A04 = h2;
        this.A03 = interfaceC0365Gb;
        this.A02 = interfaceC0365Gb2;
        this.A01 = gz;
        this.A00 = r5;
        this.A05 = h4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0365Gb
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final V0 A4U() {
        H2 h2 = this.A04;
        InterfaceC0366Gc interfaceC0366GcA4U = this.A03.A4U();
        InterfaceC0366Gc interfaceC0366GcA4U2 = this.A02.A4U();
        GZ gz = this.A01;
        return new V0(h2, interfaceC0366GcA4U, interfaceC0366GcA4U2, gz != null ? gz.createDataSink() : null, this.A00, this.A05);
    }
}
