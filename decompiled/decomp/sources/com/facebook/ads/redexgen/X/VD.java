package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class VD implements InterfaceC0366Gc {
    public static byte[] A05;
    public static String[] A06 = {"2AQ", "PKEE8tvP1F9G5CS2asOfHv5i9NmL9OD8", "nghUlW0EKiCso94RSH6SGDaiGhOOZ9vR", "y3nJ4vSOM9HwnTFSw", "dDA", "lgpDjnw", "z3SCjqWwobuDiPiZI", "K1NyJtZzbkl5fIhEU"};
    public long A00;
    public Uri A01;
    public RandomAccessFile A02;
    public boolean A03;
    public final InterfaceC0385Gy<? super VD> A04;

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 99);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        byte[] bArr = {-23};
        if (A06[3].length() == 0) {
            throw new RuntimeException();
        }
        String[] strArr = A06;
        strArr[2] = "0CNdTW9yzTlkWk7IYlaLkwwChYLMq6mo";
        strArr[1] = "0Hm8psTbLgTGmvvfzx0WFuRjr22Bb9pe";
        A05 = bArr;
    }

    static {
        A01();
    }

    public VD() {
        this(null);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gy != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.FileDataSource> */
    public VD(InterfaceC0385Gy<? super VD> interfaceC0385Gy) {
        this.A04 = interfaceC0385Gy;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0366Gc
    public final Uri A85() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0366Gc
    public final long ADb(C0370Gg c0370Gg) throws IOException {
        try {
            this.A01 = c0370Gg.A04;
            RandomAccessFile randomAccessFile = new RandomAccessFile(c0370Gg.A04.getPath(), A00(0, 1, 20));
            this.A02 = randomAccessFile;
            randomAccessFile.seek(c0370Gg.A03);
            long length = c0370Gg.A02 == -1 ? this.A02.length() - c0370Gg.A03 : c0370Gg.A02;
            this.A00 = length;
            if (length >= 0) {
                this.A03 = true;
                InterfaceC0385Gy<? super VD> interfaceC0385Gy = this.A04;
                if (interfaceC0385Gy != null) {
                    interfaceC0385Gy.ADF(this, c0370Gg);
                }
                return this.A00;
            }
            throw new EOFException();
        } catch (IOException e) {
            throw new C0371Gj(e);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0366Gc
    public final void close() throws C0371Gj {
        this.A01 = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.A02;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.A02 = null;
                if (this.A03) {
                    this.A03 = false;
                    InterfaceC0385Gy<? super VD> interfaceC0385Gy = this.A04;
                    if (interfaceC0385Gy != null) {
                        interfaceC0385Gy.ADE(this);
                    }
                }
            } catch (IOException e) {
                throw new C0371Gj(e);
            }
        } catch (Throwable th) {
            this.A02 = null;
            if (this.A03) {
                this.A03 = false;
                InterfaceC0385Gy<? super VD> interfaceC0385Gy2 = this.A04;
                if (interfaceC0385Gy2 != null) {
                    interfaceC0385Gy2.ADE(this);
                }
            }
            throw th;
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0366Gc
    public final int read(byte[] bArr, int r7, int r8) throws IOException {
        if (r8 == 0) {
            return 0;
        }
        long j = this.A00;
        if (j == 0) {
            return -1;
        }
        try {
            int r4 = this.A02.read(bArr, r7, (int) Math.min(j, r8));
            if (r4 > 0) {
                this.A00 -= (long) r4;
                InterfaceC0385Gy<? super VD> interfaceC0385Gy = this.A04;
                if (interfaceC0385Gy != null) {
                    interfaceC0385Gy.AAm(this, r4);
                }
            }
            return r4;
        } catch (IOException e) {
            throw new C0371Gj(e);
        }
    }
}
