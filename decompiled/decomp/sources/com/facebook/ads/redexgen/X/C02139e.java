package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9e, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C02139e {
    public final int A00;
    public final long A01;
    public final long A02;
    public final AbstractC02329z A03;
    public final EW A04;
    public final TrackGroupArray A05;
    public final GS A06;
    public final Object A07;
    public final boolean A08;
    public volatile long A09;
    public volatile long A0A;

    public C02139e(AbstractC02329z abstractC02329z, long j, TrackGroupArray trackGroupArray, GS gs) {
        this(abstractC02329z, null, new EW(0), j, -9223372036854775807L, 1, false, trackGroupArray, gs);
    }

    public C02139e(AbstractC02329z abstractC02329z, Object obj, EW ew, long j, long j2, int r8, boolean z, TrackGroupArray trackGroupArray, GS gs) {
        this.A03 = abstractC02329z;
        this.A07 = obj;
        this.A04 = ew;
        this.A02 = j;
        this.A01 = j2;
        this.A0A = j;
        this.A09 = j;
        this.A00 = r8;
        this.A08 = z;
        this.A05 = trackGroupArray;
        this.A06 = gs;
    }

    public static void A00(C02139e c02139e, C02139e c02139e2) {
        c02139e2.A0A = c02139e.A0A;
        c02139e2.A09 = c02139e.A09;
    }

    public final C02139e A01(int r14) {
        C02139e c02139e = new C02139e(this.A03, this.A07, this.A04.A00(r14), this.A02, this.A01, this.A00, this.A08, this.A05, this.A06);
        A00(this, c02139e);
        return c02139e;
    }

    public final C02139e A02(int r13) {
        C02139e playbackInfo = new C02139e(this.A03, this.A07, this.A04, this.A02, this.A01, r13, this.A08, this.A05, this.A06);
        A00(this, playbackInfo);
        return playbackInfo;
    }

    public final C02139e A03(AbstractC02329z abstractC02329z, Object obj) {
        C02139e playbackInfo = new C02139e(abstractC02329z, obj, this.A04, this.A02, this.A01, this.A00, this.A08, this.A05, this.A06);
        A00(this, playbackInfo);
        return playbackInfo;
    }

    public final C02139e A04(EW ew, long j, long j2) {
        long j3 = j2;
        AbstractC02329z abstractC02329z = this.A03;
        Object obj = this.A07;
        if (!ew.A01()) {
            j3 = -9223372036854775807L;
        }
        return new C02139e(abstractC02329z, obj, ew, j, j3, this.A00, this.A08, this.A05, this.A06);
    }

    public final C02139e A05(TrackGroupArray trackGroupArray, GS gs) {
        C02139e playbackInfo = new C02139e(this.A03, this.A07, this.A04, this.A02, this.A01, this.A00, this.A08, trackGroupArray, gs);
        A00(this, playbackInfo);
        return playbackInfo;
    }

    public final C02139e A06(boolean z) {
        C02139e playbackInfo = new C02139e(this.A03, this.A07, this.A04, this.A02, this.A01, this.A00, z, this.A05, this.A06);
        A00(this, playbackInfo);
        return playbackInfo;
    }
}
