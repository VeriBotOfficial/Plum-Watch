package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.view.Surface;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class IK {
    public final Handler A00;
    public final IL A01;

    public IK(Handler handler, IL r3) {
        this.A00 = r3 != null ? (Handler) HI.A01(handler) : null;
        this.A01 = r3;
    }

    public final void A01(int r8, int r9, int r10, float f) {
        if (this.A01 != null) {
            this.A00.post(new IH(this, r8, r9, r10, f));
        }
    }

    public final void A02(int r3, long j) {
        if (this.A01 != null) {
            this.A00.post(new IG(this, r3, j));
        }
    }

    public final void A03(Surface surface) {
        if (this.A01 != null) {
            this.A00.post(new II(this, surface));
        }
    }

    public final void A04(Format format) {
        if (this.A01 != null) {
            this.A00.post(new IF(this, format));
        }
    }

    public final void A05(C0252Au c0252Au) {
        if (this.A01 != null) {
            this.A00.post(new IJ(this, c0252Au));
        }
    }

    public final void A06(C0252Au c0252Au) {
        if (this.A01 != null) {
            this.A00.post(new ID(this, c0252Au));
        }
    }

    public final void A07(String str, long j, long j2) {
        if (this.A01 != null) {
            this.A00.post(new IE(this, str, j, j2));
        }
    }
}
