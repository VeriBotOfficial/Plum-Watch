package com.facebook.ads.redexgen.X;

import android.os.Parcel;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Db, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0294Db {
    public final int A00;
    public final long A01;

    public C0294Db(int r1, long j) {
        this.A00 = r1;
        this.A01 = j;
    }

    public /* synthetic */ C0294Db(int r1, long j, C0293Da c0293Da) {
        this(r1, j);
    }

    public static C0294Db A00(Parcel parcel) {
        return new C0294Db(parcel.readInt(), parcel.readLong());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A02(Parcel parcel) {
        parcel.writeInt(this.A00);
        parcel.writeLong(this.A01);
    }
}
