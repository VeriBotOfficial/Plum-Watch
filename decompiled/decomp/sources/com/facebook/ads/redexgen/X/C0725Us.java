package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Us, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0725Us implements HV {
    public final Handler A00;

    public C0725Us(Handler handler) {
        this.A00 = handler;
    }

    @Override // com.facebook.ads.redexgen.X.HV
    public final Looper A7D() {
        return this.A00.getLooper();
    }

    @Override // com.facebook.ads.redexgen.X.HV
    public final Message AAF(int r2, int r3, int r4) {
        return this.A00.obtainMessage(r2, r3, r4);
    }

    @Override // com.facebook.ads.redexgen.X.HV
    public final Message AAG(int r2, int r3, int r4, Object obj) {
        return this.A00.obtainMessage(r2, r3, r4, obj);
    }

    @Override // com.facebook.ads.redexgen.X.HV
    public final Message AAH(int r2, Object obj) {
        return this.A00.obtainMessage(r2, obj);
    }

    @Override // com.facebook.ads.redexgen.X.HV
    public final void AEY(int r2) {
        this.A00.removeMessages(r2);
    }

    @Override // com.facebook.ads.redexgen.X.HV
    public final boolean AF2(int r2) {
        return this.A00.sendEmptyMessage(r2);
    }

    @Override // com.facebook.ads.redexgen.X.HV
    public final boolean AF3(int r2, long j) {
        return this.A00.sendEmptyMessageAtTime(r2, j);
    }
}
