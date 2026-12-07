package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class CM {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final long A04;
    public final long A05;
    public final long A06;
    public final Format A07;
    public final long[] A08;
    public final long[] A09;
    public final CN[] A0A;

    public CM(int r1, int r2, long j, long j2, long j3, Format format, int r10, CN[] cnArr, int r12, long[] jArr, long[] jArr2) {
        this.A00 = r1;
        this.A03 = r2;
        this.A06 = j;
        this.A05 = j2;
        this.A04 = j3;
        this.A07 = format;
        this.A02 = r10;
        this.A0A = cnArr;
        this.A01 = r12;
        this.A08 = jArr;
        this.A09 = jArr2;
    }

    public final CN A00(int r2) {
        CN[] cnArr = this.A0A;
        if (cnArr == null) {
            return null;
        }
        return cnArr[r2];
    }
}
