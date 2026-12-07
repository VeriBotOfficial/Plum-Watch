package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class VM implements InterfaceC0366Gc {
    public static byte[] A06;
    public static String[] A07 = {"LZDHzUEPY8huLib8qPH1v7czaaxlCYVW", "Hfajs1uaSYD8XiY9EEWii1aSJKbCXH1k", "56ilEDtV1sbTjQDLh", "Yd2dmsZ5", "tr3yrs0rtPd5aa0L", "Zl3VJckSqinxve9JbD33GDfHo4YeuNba", "", ""};
    public long A00;
    public Uri A01;
    public InputStream A02;
    public boolean A03;
    public final AssetManager A04;
    public final InterfaceC0385Gy<? super VM> A05;

    public static String A00(int r4, int r5, int r6) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, r4, r4 + r5);
        int r7 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A07;
            if (strArr[6].length() != strArr[7].length()) {
                throw new RuntimeException();
            }
            A07[3] = "kcdTjQCUlglhSnU2yukjc";
            if (r7 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[r7] = (byte) ((bArrCopyOfRange[r7] - r6) - 41);
            r7++;
        }
    }

    public static void A01() {
        A06 = new byte[]{100, 107, -99, -86, -96, -82, -85, -91, -96, -101, -99, -81, -81, -95, -80, 107};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 12 out of bounds for length 10
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0366Gc
    public final long ADb(C0370Gg c0370Gg) throws GV {
        try {
            Uri uri = c0370Gg.A04;
            this.A01 = uri;
            String path = uri.getPath();
            if (path.startsWith(A00(1, 15, 19))) {
                path = path.substring(15);
            } else if (path.startsWith(A00(0, 1, 12))) {
                path = path.substring(1);
            }
            InputStream inputStreamOpen = this.A04.open(path, 1);
            this.A02 = inputStreamOpen;
            if (inputStreamOpen.skip(c0370Gg.A03) < c0370Gg.A03) {
                throw new EOFException();
            }
            if (c0370Gg.A02 != -1) {
                this.A00 = c0370Gg.A02;
            } else {
                long jAvailable = this.A02.available();
                this.A00 = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.A00 = -1L;
                }
            }
            this.A03 = true;
            InterfaceC0385Gy<? super VM> interfaceC0385Gy = this.A05;
            if (interfaceC0385Gy != null) {
                interfaceC0385Gy.ADF(this, c0370Gg);
            }
            return this.A00;
        } catch (IOException e) {
            throw new GV(e);
        }
    }

    static {
        A01();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gy != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.AssetDataSource> */
    public VM(Context context, InterfaceC0385Gy<? super VM> interfaceC0385Gy) {
        this.A04 = context.getAssets();
        this.A05 = interfaceC0385Gy;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0366Gc
    public final Uri A85() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0366Gc
    public final void close() throws GV {
        this.A01 = null;
        try {
            try {
                InputStream inputStream = this.A02;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.A02 = null;
                if (this.A03) {
                    this.A03 = false;
                    InterfaceC0385Gy<? super VM> interfaceC0385Gy = this.A05;
                    if (interfaceC0385Gy != null) {
                        interfaceC0385Gy.ADE(this);
                    }
                }
            } catch (IOException e) {
                throw new GV(e);
            }
        } catch (Throwable th) {
            this.A02 = null;
            if (this.A03) {
                this.A03 = false;
                InterfaceC0385Gy<? super VM> interfaceC0385Gy2 = this.A05;
                if (interfaceC0385Gy2 != null) {
                    interfaceC0385Gy2.ADE(this);
                }
            }
            throw th;
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0366Gc
    public final int read(byte[] bArr, int r12, int r13) throws IOException {
        if (r13 == 0) {
            return 0;
        }
        long j = this.A00;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                r13 = (int) Math.min(j, r13);
            } catch (IOException e) {
                throw new GV(e);
            }
        }
        int r7 = this.A02.read(bArr, r12, r13);
        if (r7 == -1) {
            if (this.A00 == -1) {
                return -1;
            }
            throw new GV(new EOFException());
        }
        long j2 = this.A00;
        if (j2 != -1) {
            long j3 = r7;
            if (A07[3].length() == 13) {
                throw new RuntimeException();
            }
            A07[4] = "Doxe12teItAf98KBLMhQOs4gzgBHzz";
            this.A00 = j2 - j3;
        }
        InterfaceC0385Gy<? super VM> interfaceC0385Gy = this.A05;
        if (interfaceC0385Gy != null) {
            interfaceC0385Gy.AAm(this, r7);
        }
        return r7;
    }
}
