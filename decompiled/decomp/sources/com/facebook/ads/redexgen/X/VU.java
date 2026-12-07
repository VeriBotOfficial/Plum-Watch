package com.facebook.ads.redexgen.X;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class VU implements FW {
    public final C0357Ft A00;
    public final Map<String, C0363Fz> A01;
    public final Map<String, C0358Fu> A02;
    public final long[] A03;

    public VU(C0357Ft c0357Ft, Map<String, C0363Fz> map, Map<String, C0358Fu> map2) {
        Map<String, C0363Fz> mapEmptyMap;
        this.A00 = c0357Ft;
        this.A02 = map2;
        if (map != null) {
            mapEmptyMap = Collections.unmodifiableMap(map);
        } else {
            mapEmptyMap = Collections.emptyMap();
        }
        this.A01 = mapEmptyMap;
        this.A03 = c0357Ft.A0F();
    }

    @Override // com.facebook.ads.redexgen.X.FW
    public final List<FV> A6T(long j) {
        return this.A00.A0D(j, this.A01, this.A02);
    }

    @Override // com.facebook.ads.redexgen.X.FW
    public final long A6t(int r3) {
        return this.A03[r3];
    }

    @Override // com.facebook.ads.redexgen.X.FW
    public final int A6u() {
        return this.A03.length;
    }

    @Override // com.facebook.ads.redexgen.X.FW
    public final int A7L(long j) {
        int r1 = C0409Hx.A0A(this.A03, j, false, false);
        int index = this.A03.length;
        if (r1 < index) {
            return r1;
        }
        return -1;
    }
}
