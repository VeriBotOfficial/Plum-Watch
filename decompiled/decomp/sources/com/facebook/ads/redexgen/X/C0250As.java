package com.facebook.ads.redexgen.X;

import android.media.MediaCodec;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.As, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0250As {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public byte[] A04;
    public byte[] A05;
    public int[] A06;
    public int[] A07;
    public final MediaCodec.CryptoInfo A08;
    public final C0249Ar A09;

    public C0250As() {
        MediaCodec.CryptoInfo cryptoInfoA00 = C0409Hx.A02 >= 16 ? A00() : null;
        this.A08 = cryptoInfoA00;
        this.A09 = C0409Hx.A02 >= 24 ? new C0249Ar(cryptoInfoA00) : null;
    }

    private MediaCodec.CryptoInfo A00() {
        return new MediaCodec.CryptoInfo();
    }

    private void A01() {
        this.A08.numSubSamples = this.A03;
        this.A08.numBytesOfClearData = this.A06;
        this.A08.numBytesOfEncryptedData = this.A07;
        this.A08.key = this.A05;
        this.A08.iv = this.A04;
        this.A08.mode = this.A02;
        if (C0409Hx.A02 >= 24) {
            this.A09.A00(this.A01, this.A00);
        }
    }

    public final MediaCodec.CryptoInfo A02() {
        return this.A08;
    }

    public final void A03(int r3, int[] r4, int[] r5, byte[] bArr, byte[] bArr2, int r8, int r9, int r10) {
        this.A03 = r3;
        this.A06 = r4;
        this.A07 = r5;
        this.A05 = bArr;
        this.A04 = bArr2;
        this.A02 = r8;
        this.A01 = r9;
        this.A00 = r10;
        if (C0409Hx.A02 >= 16) {
            A01();
        }
    }
}
