package com.facebook.ads.redexgen.X;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class VV implements FW {
    public final long[] A00;
    public final FV[] A01;

    public VV(FV[] fvArr, long[] jArr) {
        this.A01 = fvArr;
        this.A00 = jArr;
    }

    @Override // com.facebook.ads.redexgen.X.FW
    public final List<FV> A6T(long j) {
        FV fv;
        int r1 = C0409Hx.A0B(this.A00, j, true, false);
        if (r1 == -1 || (fv = this.A01[r1]) == null) {
            return Collections.emptyList();
        }
        return Collections.singletonList(fv);
    }

    @Override // com.facebook.ads.redexgen.X.FW
    public final long A6t(int r3) {
        boolean z = true;
        HI.A03(r3 >= 0);
        if (r3 >= this.A00.length) {
            z = false;
        }
        HI.A03(z);
        return this.A00[r3];
    }

    @Override // com.facebook.ads.redexgen.X.FW
    public final int A6u() {
        return this.A00.length;
    }

    @Override // com.facebook.ads.redexgen.X.FW
    public final int A7L(long j) {
        int r1 = C0409Hx.A0A(this.A00, j, false, false);
        int index = this.A00.length;
        if (r1 < index) {
            return r1;
        }
        return -1;
    }
}
