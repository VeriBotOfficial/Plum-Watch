package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.76, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AnonymousClass76 extends C0596Po {
    public int A00;
    public boolean A01;
    public final AbstractC01858a<AnonymousClass75> A02;
    public final AbstractC01858a<AnonymousClass72> A03;
    public final AbstractC01858a<MJ> A04;
    public final AbstractC01858a<AnonymousClass71> A05;
    public final AbstractC01858a<M8> A06;
    public final AbstractC01858a<LT> A07;
    public final AbstractC01858a<LO> A08;
    public final AbstractC01858a<KJ> A09;
    public final AbstractC01858a<KG> A0A;
    public final RX A0B;
    public final MA A0C;
    public final KK A0D;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 20 out of bounds for length 20
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public AnonymousClass76(YA ya, InterfaceC0417If interfaceC0417If, RX rx, List<C2D> list, String str) {
        super(ya, interfaceC0417If, rx, list, str, !rx.A0h(), new C0595Pn(ya, rx));
        KK kk = new KK() { // from class: com.facebook.ads.redexgen.X.79
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.AbstractC01858a
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C0470Kl c0470Kl) {
                this.A00.A0Z();
            }
        };
        this.A0D = kk;
        RU ru = new RU(this);
        this.A07 = ru;
        RQ rq = new RQ(this);
        this.A03 = rq;
        C0612Qe c0612Qe = new C0612Qe(this);
        this.A04 = c0612Qe;
        Q0 q0 = new Q0(this);
        this.A05 = q0;
        C0607Pz c0607Pz = new C0607Pz(this);
        this.A02 = c0607Pz;
        C0605Px c0605Px = new C0605Px(this);
        this.A06 = c0605Px;
        C0600Ps c0600Ps = new C0600Ps(this);
        this.A09 = c0600Ps;
        C0599Pr c0599Pr = new C0599Pr(this);
        this.A0A = c0599Pr;
        RW rw = new RW(this);
        this.A08 = rw;
        MA ma = new MA() { // from class: com.facebook.ads.redexgen.X.7A
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.AbstractC01858a
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(MD md) {
                AnonymousClass76 anonymousClass76 = this.A00;
                anonymousClass76.A00 = anonymousClass76.A0B.getDuration();
            }
        };
        this.A0C = ma;
        this.A01 = false;
        this.A0B = rx;
        rx.getEventBus().A03(kk, q0, ru, c0612Qe, rq, c0607Pz, c0605Px, c0600Ps, c0599Pr, ma, rw);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 23 out of bounds for length 22
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public AnonymousClass76(YA ya, InterfaceC0417If interfaceC0417If, RX rx, List<C2D> list, String str, Bundle bundle, Map<String, String> map) {
        super(ya, interfaceC0417If, rx, list, str, !rx.A0h(), bundle, map, new C0595Pn(ya, rx));
        KK kk = new KK() { // from class: com.facebook.ads.redexgen.X.79
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.AbstractC01858a
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C0470Kl c0470Kl) {
                this.A00.A0Z();
            }
        };
        this.A0D = kk;
        RU ru = new RU(this);
        this.A07 = ru;
        RQ rq = new RQ(this);
        this.A03 = rq;
        C0612Qe c0612Qe = new C0612Qe(this);
        this.A04 = c0612Qe;
        Q0 q0 = new Q0(this);
        this.A05 = q0;
        C0607Pz c0607Pz = new C0607Pz(this);
        this.A02 = c0607Pz;
        C0605Px c0605Px = new C0605Px(this);
        this.A06 = c0605Px;
        C0600Ps c0600Ps = new C0600Ps(this);
        this.A09 = c0600Ps;
        C0599Pr c0599Pr = new C0599Pr(this);
        this.A0A = c0599Pr;
        RW rw = new RW(this);
        this.A08 = rw;
        this.A0C = new MA() { // from class: com.facebook.ads.redexgen.X.7A
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.AbstractC01858a
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(MD md) {
                AnonymousClass76 anonymousClass76 = this.A00;
                anonymousClass76.A00 = anonymousClass76.A0B.getDuration();
            }
        };
        this.A01 = false;
        this.A0B = rx;
        rx.getEventBus().A03(kk, q0, ru, c0612Qe, rq, c0607Pz, c0605Px, c0600Ps, c0599Pr, rw);
    }

    public AnonymousClass76(YA ya, InterfaceC0417If interfaceC0417If, RX rx, String str) {
        this(ya, interfaceC0417If, rx, new ArrayList(), str);
    }

    public AnonymousClass76(YA ya, InterfaceC0417If interfaceC0417If, RX rx, String str, Bundle bundle) {
        this(ya, interfaceC0417If, rx, new ArrayList(), str, bundle, null);
    }

    public AnonymousClass76(YA ya, InterfaceC0417If interfaceC0417If, RX rx, String str, Map<String, String> extraParams) {
        this(ya, interfaceC0417If, rx, new ArrayList(), str, null, extraParams);
    }

    public final void A0g() {
        RV rv = new RV(this);
        if (this.A0B.A0l()) {
            LP.A00(rv);
        } else {
            this.A0B.getStateHandler().post(rv);
        }
    }
}
