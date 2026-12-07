package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ol, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0568Ol extends InputStream {
    public int A00;
    public long A01;
    public InterfaceC0366Gc A02;
    public final Uri A03;
    public final Y9 A04;
    public final InterfaceC0365Gb A05;
    public final String A06;

    public C0568Ol(Y9 y9, Uri uri, InterfaceC0365Gb interfaceC0365Gb) throws IOException {
        this.A04 = y9;
        this.A05 = interfaceC0365Gb;
        this.A03 = uri;
        this.A06 = QN.A08(y9, uri);
        A00(0);
    }

    private void A00(int r9) throws IOException {
        InterfaceC0366Gc interfaceC0366Gc = this.A02;
        if (interfaceC0366Gc != null) {
            interfaceC0366Gc.close();
        }
        this.A02 = this.A05.A4U();
        this.A01 = (int) this.A02.ADb(new C0370Gg(this.A03, r9, -1L, this.A06));
    }

    @Override // java.io.InputStream
    public final int available() {
        return ((int) this.A01) - this.A00;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.A02.close();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        byte[] b = new byte[1];
        return read(b);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int r4, int r5) throws IOException {
        int r1 = this.A02.read(bArr, r4, r5);
        int read = this.A00;
        this.A00 = read + r1;
        return r1;
    }

    @Override // java.io.InputStream
    public final long skip(long j) throws IOException {
        long j2 = this.A01;
        int r5 = this.A00;
        long skipped = j2 - ((long) r5);
        if (skipped <= 0) {
            return 0L;
        }
        if (j > skipped) {
            j = skipped;
        }
        int r0 = (int) (((long) r5) + j);
        this.A00 = r0;
        A00(r0);
        return j;
    }
}
