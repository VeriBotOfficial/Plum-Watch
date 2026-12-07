package com.facebook.ads.redexgen.X;

import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class G3 implements RO {
    public final C0372Gl A00;
    public final RT A01;

    public G3(C0372Gl c0372Gl, RT rt) {
        this.A00 = c0372Gl;
        this.A01 = rt;
    }

    @Override // com.facebook.ads.redexgen.X.RO
    public void A3V(Map<R6, RT> map, Map<InterfaceC0369Gf, RG> map2) {
        map.put(this.A00, this.A01);
    }
}
