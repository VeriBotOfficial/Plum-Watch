package com.facebook.ads.redexgen.X;

import android.os.Looper;
import android.os.SystemClock;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class V6 implements InterfaceC0382Gv {
    public HandlerC0376Gp<? extends InterfaceC0377Gq> A00;
    public IOException A01;
    public final ExecutorService A02;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 14 out of bounds for length 14
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final <T extends InterfaceC0377Gq> long A04(T t, InterfaceC0375Go<T> interfaceC0375Go, int r13) {
        Looper looperMyLooper = Looper.myLooper();
        HI.A04(looperMyLooper != null);
        this.A01 = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new HandlerC0376Gp(this, looperMyLooper, t, interfaceC0375Go, r13, jElapsedRealtime).A06(0L);
        return jElapsedRealtime;
    }

    public V6(String str) {
        this.A02 = C0409Hx.A0T(str);
    }

    public final void A05() {
        this.A00.A07(false);
    }

    public final void A06(int r3) throws IOException {
        IOException iOException = this.A01;
        if (iOException == null) {
            HandlerC0376Gp<? extends InterfaceC0377Gq> handlerC0376Gp = this.A00;
            if (handlerC0376Gp != null) {
                if (r3 == Integer.MIN_VALUE) {
                    r3 = handlerC0376Gp.A03;
                }
                handlerC0376Gp.A05(r3);
                return;
            }
            return;
        }
        throw iOException;
    }

    public final void A07(InterfaceC0378Gr interfaceC0378Gr) {
        HandlerC0376Gp<? extends InterfaceC0377Gq> handlerC0376Gp = this.A00;
        if (handlerC0376Gp != null) {
            handlerC0376Gp.A07(true);
        }
        if (interfaceC0378Gr != null) {
            this.A02.execute(new RunnableC0379Gs(interfaceC0378Gr));
        }
        this.A02.shutdown();
    }

    public final boolean A08() {
        return this.A00 != null;
    }
}
