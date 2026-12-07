package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.be, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC0948be {
    public InterfaceC0949bf A00;

    public final void A00() {
        InterfaceC0949bf interfaceC0949bf = this.A00;
        if (interfaceC0949bf != null) {
            interfaceC0949bf.onStart();
        }
    }

    public final void A01() {
        InterfaceC0949bf interfaceC0949bf = this.A00;
        if (interfaceC0949bf != null) {
            interfaceC0949bf.onStop();
        }
    }

    public final void A02(InterfaceC0949bf interfaceC0949bf) {
        this.A00 = interfaceC0949bf;
    }
}
