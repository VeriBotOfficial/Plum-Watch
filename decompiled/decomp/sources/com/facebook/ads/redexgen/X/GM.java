package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class GM {

    @Deprecated
    public final int A00;
    public final int A01;
    public final TrackGroupArray A02;
    public final int[] A03;
    public final int[] A04;
    public final TrackGroupArray[] A05;
    public final int[][][] A06;

    public GM(int[] r2, TrackGroupArray[] trackGroupArrayArr, int[] r4, int[][][] r5, TrackGroupArray trackGroupArray) {
        this.A04 = r2;
        this.A05 = trackGroupArrayArr;
        this.A06 = r5;
        this.A03 = r4;
        this.A02 = trackGroupArray;
        int length = r2.length;
        this.A01 = length;
        this.A00 = length;
    }

    public final int A00() {
        return this.A01;
    }

    public final int A01(int r2) {
        return this.A04[r2];
    }

    public final TrackGroupArray A02(int r2) {
        return this.A05[r2];
    }
}
