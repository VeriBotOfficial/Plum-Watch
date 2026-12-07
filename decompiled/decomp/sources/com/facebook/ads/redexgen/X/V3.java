package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class V3 implements InterfaceC0366Gc {
    public static String[] A04 = {"X6WlBdbGeBIUy9RcgyD1kPyvMH5gl65h", "mWixtdhRvEEOtO49Z6LrUITCnd", "19dVuEeyHaOsnSLi", "Fh0FDziHvuuc46M8RjDn", "TMNOdV", "BntQd7XboiQ5Pp5LCDj1cbVKSXS32D1x", "NrlP0Z8V9f9J6rKzzcCufZh8yiDjfbRh", "BOidXQkRBMfwkg7VYmAkrOpgeHcKVKv0"};
    public long A00;
    public boolean A01;
    public final InterfaceC0364Ga A02;
    public final InterfaceC0366Gc A03;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 18 out of bounds for length 16
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0366Gc
    public final long ADb(C0370Gg c0370Gg) throws IOException {
        long jADb = this.A03.ADb(c0370Gg);
        this.A00 = jADb;
        if (jADb == 0) {
            return 0L;
        }
        if (c0370Gg.A02 == -1 && this.A00 != -1) {
            c0370Gg = new C0370Gg(c0370Gg.A04, c0370Gg.A01, c0370Gg.A03, this.A00, c0370Gg.A05, c0370Gg.A00);
        }
        this.A01 = true;
        this.A02.ADd(c0370Gg);
        return this.A00;
    }

    public V3(InterfaceC0366Gc interfaceC0366Gc, InterfaceC0364Ga interfaceC0364Ga) {
        this.A03 = (InterfaceC0366Gc) HI.A01(interfaceC0366Gc);
        this.A02 = (InterfaceC0364Ga) HI.A01(interfaceC0364Ga);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0366Gc
    public final Uri A85() {
        return this.A03.A85();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0366Gc
    public final void close() throws IOException {
        try {
            this.A03.close();
            if (this.A01) {
                this.A01 = false;
                this.A02.close();
            }
        } catch (Throwable th) {
            boolean z = this.A01;
            if (A04[5].charAt(29) != 'a') {
                A04[1] = "CXpRjqYaQVmivrsYVOmY1oz";
                if (z) {
                    this.A01 = false;
                    InterfaceC0364Ga interfaceC0364Ga = this.A02;
                    if (A04[1].length() != 2) {
                        A04[5] = "FmRI3fMemMJaQGBcEYhbAky7hUfnuUR1";
                        interfaceC0364Ga.close();
                    }
                }
                throw th;
            }
            throw new RuntimeException();
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0366Gc
    public final int read(byte[] bArr, int r8, int r9) throws IOException {
        if (this.A00 == 0) {
            return -1;
        }
        int r5 = this.A03.read(bArr, r8, r9);
        if (r5 > 0) {
            this.A02.write(bArr, r8, r5);
            long j = this.A00;
            if (j != -1) {
                this.A00 = j - ((long) r5);
            }
        }
        return r5;
    }
}
